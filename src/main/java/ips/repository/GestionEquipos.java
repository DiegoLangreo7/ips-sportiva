
package ips.repository;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import ips.model.Equipo;
import ips.model.Jugador;
import ips.util.Database;
import ips.util.LoggerUtil;

public class GestionEquipos {

	private static Database db = new Database();
	private static final String SQL_GET_EQUIPOLOCAL_BY_PARTIDO = 
			"select e.*"
			+ " from partidos p"
			+ " join equipos e on p.id_equipo_local = e.id_equipo"
			+ " where p.id = ?";
	private static final String SQL_GET_EQUIPOVISITANTE_BY_PARTIDO = 
			"select nombre_equipo_visitante"
			+ " from partidos p"
			+ " where p.id = ?";
	
	private static final String SQL_GET_JUGADORES_BY_EQUIPO = 
			"select u.*"
			+ " from es_jugador e"
			+ " join usuarios u on e.id_jugador =  u.id"
			+ " where e.id_equipo = ? and e.id_jugador not in (select jugador_id from lesion)";
	
	/**
	 * Solicita la lista de empleados que sean entrenadores, como forma de
	 * ofrecerlos como opcion a ser el primer o segundo entrenador del equipo.
	 * 
	 * @return
	 */
	public List<String[]> getEntrenadores() {
		String sentencia = "SELECT u.dni, u.nombre, u.apellido, e.salario FROM Usuarios u "
				+ "INNER JOIN Empleados e ON e.id = u.id " + "WHERE e.posicion = 'Entrenador';";
		try (Connection con = db.getConnection(); Statement st = con.createStatement()) {
			List<String[]> result = new ArrayList<>();
			ResultSet rs = st.executeQuery(sentencia);
			while (rs.next()) {
				String dni = rs.getString(1);
				String nombre = rs.getString(2);
				String apellido = rs.getString(3);
				int salario = rs.getInt(4);
				// ---------------------------------------
				String[] item = new String[4];
				item[0] = dni;
				item[1] = nombre;
				item[2] = apellido;
				item[3] = String.valueOf(salario) + "€";
				result.add(item);
			}
			rs.close();
       		LoggerUtil.getInstance().logLectura("Usuarios", "Recupera la lista de empleados que sean entrenadores");
			return result;
		} catch (SQLException e) {
			System.out.println("ERROR al acceder a la base de datos");
			e.printStackTrace();
			return new ArrayList<>();
		}
	}

	/**
	 * Devuelve los jugadores de la edad requerida en forma de lista de String, para
	 * poder usarlo en la tabla de jugadores en la opcion de añadir equipos.
	 * 
	 * @return
	 */
	public List<String[]> getJugadores(int edadMin, int edadMax) {
		String sentencia = "SELECT u.dni, u.nombre, u.apellido, u.fecha_nacimiento, e.salario " + "FROM Usuarios u "
				+ "INNER JOIN Empleados e ON e.id = u.id " + "WHERE e.posicion = 'Jugador' "
				+ "AND DATE(u.fecha_nacimiento) BETWEEN DATE('now', '-' || ? || ' years') "
				+ "AND DATE('now', '-' || ? || ' years');";
		try (Connection con = db.getConnection(); PreparedStatement pst = con.prepareStatement(sentencia);) {
			pst.setInt(1, edadMax);
			pst.setInt(2, edadMin);
			ResultSet rs = pst.executeQuery();
			List<String[]> result = new ArrayList<>();
			while (rs.next()) {
				String dni = rs.getString(1);
				String nombre = rs.getString(2);
				String apellido = rs.getString(3);
				String fecha_nacimiento = rs.getString(4);
				int salario = rs.getInt(5);
				// ---------------------------------------
				String[] item = new String[5];
				item[0] = dni;
				item[1] = nombre;
				item[2] = apellido;
				item[3] = fecha_nacimiento;
				item[4] = salario + "€";
				result.add(item);
			}
       		LoggerUtil.getInstance().logLectura("Usuarios", "Recupera los jugadores de edad entre "+edadMin+" y "+edadMax+" años");
			return result;
		} catch (SQLException e) {
			System.out.println("ERROR al acceder a la base de datos");
			e.printStackTrace();
		}
		return null;
	}

	/**
	 * Registra el equipo y añade a los jugadores a la base de datos.
	 * 
	 * @param id
	 * @param nombre
	 * @param profesional
	 * @param categoria
	 * @param primer
	 * @param segundo
	 * @param idJugadores
	 * @return true si el registro fue exitoso, false en caso contrario
	 */
	public boolean registrarEquipoYJugadores(String nombre, boolean profesional, String categoria, String primer,
			String segundo, List<String> idJugadores) {
		Connection con = null;
		boolean exito = false;
		String sentenciaEquipo = "INSERT INTO Equipos (nombre, es_profesional, es_primer_equipo, categoria, id_primer_entrenador, id_segundo_entrenador) VALUES (?, ?, ?, ?, ?, ?)";
		String sentenciaJugadores = "INSERT INTO Es_Jugador (id_jugador, id_equipo) VALUES (?, ?)";

		try {
			con = db.getConnection();
			con.setAutoCommit(false);
			// REGISTRAR EQUIPO
			try (PreparedStatement pstEquipo = con.prepareStatement(sentenciaEquipo)) {
				// METEMOS LOS DATOS
				pstEquipo.setString(1, nombre);
				pstEquipo.setBoolean(2, profesional);

				if (profesional) {
					pstEquipo.setBoolean(3, "Primer Equipo".equals(categoria));
					pstEquipo.setString(4, null);
				} else {
					pstEquipo.setBoolean(3, false);
					pstEquipo.setString(4, categoria);
				}

				String idPrimerEntrenador = primer.split("-")[0];
				String idSegundoEntrenador = segundo.split("-")[0];
				pstEquipo.setString(5, idPrimerEntrenador);
				pstEquipo.setString(6, idSegundoEntrenador);

				// EJECUTAMOS Y COMPROBAMOS, SI VA PROSEGUIMOS CON LA SIGUIENTE TRANSACCION
				int filasAfectadasEquipo = pstEquipo.executeUpdate();
				ResultSet generatedKeys = pstEquipo.getGeneratedKeys();
				LoggerUtil.getInstance().logEscritura("Equipos", "Inserta nuevo equipo de nombre "+nombre);
				if (filasAfectadasEquipo > 0) {
					// REGISTRAMOS AHORA LOS JUGADORES
					try (PreparedStatement pstJugadores = con.prepareStatement(sentenciaJugadores)) {
						pstJugadores.setInt(2, generatedKeys.getInt(1));
						int total = idJugadores.size();
						int anadidos = 0;
						for (String idJugador : idJugadores) {
							pstJugadores.setString(1, idJugador);
							int filasAfectadasJugador = pstJugadores.executeUpdate();
							if (filasAfectadasJugador > 0) {
								LoggerUtil.getInstance().logEscritura("Equipos", "Inserta nuevo jugador con id "+idJugador+" al equipo con nombre "+nombre);
								anadidos++;
							}
						}
						// SI ESTO ES TRUE, FUNCIONO
						if (total == anadidos) {
							exito = true;
						}
					}
				}
			}

			if (exito) {
				con.commit();
			} else {
				con.rollback();
			}
		} catch (SQLException e) {
			System.out.println("ERROR al acceder a la base de datos");
			e.printStackTrace();
			try {
				if (con != null) {
					con.rollback();
				}
			} catch (SQLException rollbackEx) {
				rollbackEx.printStackTrace();
			}
		} finally {
			if (con != null) {
				try {
					con.close();
				} catch (SQLException closeEx) {
					closeEx.printStackTrace();
				}
			}
		}
		return exito;
	}

	/**
	 * Devuelve todos los equipos locales para poder ser seleccionados a la hora de
	 * asignar entrenamientos.
	 * 
	 * @return
	 */
	public List<String[]> getEquipos() {
		String sentencia = "SELECT * FROM Equipos";
		List<String[]> result = new ArrayList<>();
		try (Connection con = db.getConnection(); PreparedStatement pst = con.prepareStatement(sentencia);) {
			ResultSet rs = pst.executeQuery();
			while (rs.next()) {
				Integer idNum = rs.getInt("id_equipo");
				String idEquipo = idNum.toString();
				String nombre = rs.getString("nombre");
				int esProfesional = rs.getInt("es_profesional");
				Integer esPrimerEquipo = rs.getObject("es_primer_equipo") != null ? rs.getInt("es_primer_equipo")
						: null;
				String categoria = rs.getString("categoria");
				// ---------------------------------------
				String[] item = new String[5];
				item[0] = idEquipo;
				item[1] = nombre;
				if (esProfesional == 1) {
					if (esPrimerEquipo == 1) {
						item[2] = "Primer Equipo";
					} else {
						item[2] = "Equipo Filial";
					}
				} else {
					item[2] = categoria;
				}

				result.add(item);
			}
			LoggerUtil.getInstance().logLectura("Equipos", "Recupera todos los equipos locales");
			return result;
		} catch (SQLException e) {
			System.out.println("ERROR al acceder a la base de datos");
			e.printStackTrace();
		}
		return result;
	}

	/**
	 * Devuelve todos los jugadores de un equipo identificado por su id.
	 * 
	 * @param id_equipo
	 * @return
	 */
	public List<String[]> getJugadores(String id_equipo) {
		String sentencia = "SELECT u.id, u.dni, u.nombre, u.apellido, u.telefono, e.salario " + "FROM Usuarios u "
				+ "JOIN Empleados e ON u.id = e.id " + "JOIN Es_Jugador j ON u.id = j.id_jugador "
				+ "WHERE j.id_equipo = ?";

		List<String[]> result = new ArrayList<>();
		try (Connection con = db.getConnection(); PreparedStatement pst = con.prepareStatement(sentencia);) {
			pst.setInt(1, Integer.parseInt(id_equipo));
			ResultSet rs = pst.executeQuery();
			while (rs.next()) {
				int id = rs.getInt("id");
				String dni = rs.getString("dni");
				String nombre = rs.getString("nombre");
				String apellido = rs.getString("apellido");
				int telefono = rs.getInt("telefono");
				double sueldo = rs.getDouble("salario");
				// ---------------------------------------
				String[] item = new String[6];
				item[0] = id + "";
				item[1] = dni;
				item[2] = nombre;
				item[3] = apellido;
				item[4] = telefono + "";
				item[5] = sueldo + "";

				result.add(item);
			}
			LoggerUtil.getInstance().logLectura("Usuarios", "Recupera todos los jugadores del equipo con id "+id_equipo);
			return result;
		} catch (SQLException e) {
			System.out.println("ERROR al acceder a la base de datos");
			e.printStackTrace();
		}
		return result;
	}

	/**
	 * Elimina al jugador de toda la base de datos, pues estaría vendido.
	 * 
	 * @param id_jugador
	 * @return true si se eliminó con éxito, false si falló.
	 */
	public boolean venderJugador(String id_jugador) {
		boolean exito = false;
		String deleteEsJugador = "DELETE FROM Es_Jugador WHERE id_jugador = ?";
		String deleteUsuario = "DELETE FROM Usuarios WHERE id = ?";
		String deleteEmpleado = "DELETE FROM Empleados WHERE id = ?";
		String deleteCredenciales = "DELETE FROM Credenciales WHERE id = ?";

		int jugadorId;
		try {
			jugadorId = Integer.parseInt(id_jugador);
		} catch (NumberFormatException e) {
			System.out.println("ID de jugador no válido: " + id_jugador);
			return false;
		}

		try (Connection con = db.getConnection()) {
			con.setAutoCommit(false);

			try (PreparedStatement pstUsuario = con.prepareStatement(deleteUsuario);
					PreparedStatement pstJugadores = con.prepareStatement(deleteEsJugador);
					PreparedStatement pstEmpleado = con.prepareStatement(deleteEmpleado);
					PreparedStatement pstCredenciales = con.prepareStatement(deleteCredenciales)) {
				pstUsuario.setInt(1, jugadorId);
				int filasAfectadas = pstUsuario.executeUpdate();

				if (filasAfectadas > 0) {
					LoggerUtil.getInstance().logEscritura("Usuarios", "Elimina usuario con id "+jugadorId);
					pstJugadores.setInt(1, jugadorId);
					filasAfectadas = pstJugadores.executeUpdate();

					if (filasAfectadas > 0) {
						LoggerUtil.getInstance().logEscritura("Es_jugador", "Elimina jugador con id "+jugadorId);
						pstEmpleado.setInt(1, jugadorId);
						filasAfectadas = pstEmpleado.executeUpdate();

						if (filasAfectadas > 0) {
							LoggerUtil.getInstance().logEscritura("Empleados", "Elimina empleado con id "+jugadorId);
							pstCredenciales.setInt(1, jugadorId);
							pstCredenciales.executeUpdate();
							LoggerUtil.getInstance().logEscritura("Credenciales", "Elimina credenciales de usuario con id "+jugadorId);
							exito = true;
						}
					}
				}

				if (exito) {
					con.commit();
				} else {
					con.rollback();
				}
			} catch (SQLException e) {
				con.rollback();
				System.out.println("Error al eliminar el jugador de la base de datos.");
				e.printStackTrace();
			}
		} catch (SQLException e) {
			System.out.println("ERROR al conectar con la base de datos.");
			e.printStackTrace();
		}
		return exito;
	}
	
	public Optional<Equipo> findEquipoById(int id) {
		String query = "SELECT * FROM Equipos WHERE id_equipo = ?";
		Connection con = null;
		PreparedStatement pst = null;
		try {
			con = db.getConnection();
			pst = con.prepareStatement(query);
			pst.setInt(1, (id));
			LoggerUtil.getInstance().logLectura("Equipos", "Recupera equipo con id "+id);
			return toEquipo(pst.executeQuery());
		} catch (NumberFormatException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		finally {
			try {
				if(pst!=null) pst.close();
				if(con!=null) con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return Optional.empty();
	}

	private Optional<Equipo> toEquipo(ResultSet rs) throws SQLException {
		if(!rs.next()) {
			return Optional.empty();
		}
        int idEquipo = rs.getInt("id_equipo");
        String nombre = rs.getString("nombre");
        boolean esProfesional = rs.getInt("es_profesional") == 1;
        
        Boolean esPrimerEquipo = rs.getObject("es_primer_equipo") != null 
                                 ? rs.getInt("es_primer_equipo") == 1 
                                 : null;
        
        String categoria = rs.getString("categoria");
        int idPrimerEntrenador = rs.getInt("id_primer_entrenador");
        int idSegundoEntrenador = rs.getInt("id_segundo_entrenador");

        Equipo eq =new Equipo(idEquipo, nombre, esProfesional, esPrimerEquipo, categoria, idPrimerEntrenador, idSegundoEntrenador);
        return Optional.of(eq);
	}

	public Equipo getEquipoLocalByPartidoId(int id) {
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_GET_EQUIPOLOCAL_BY_PARTIDO);	
			pst.setInt(1, id);
			rs = pst.executeQuery();
			if (rs.next()) {
				LoggerUtil.getInstance().logLectura("Equipos", "Recupera equipo local a partir de un partido con id "+id);
				boolean esPro = rs.getInt("es_profesional") == 1;
				boolean primerEquipo = rs.getInt("es_primer_equipo") == 1;
				return new Equipo(rs.getInt("id_equipo"), rs.getString("nombre"), esPro, primerEquipo,
						rs.getString("categoria"), rs.getInt("id_primer_entrenador"), rs.getInt("id_segundo_entrenador"));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
		return null;
	}

	public Equipo getEquipoVisitanteByPartiodId(Integer id) {
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_GET_EQUIPOVISITANTE_BY_PARTIDO);	
			pst.setInt(1, id);
			rs = pst.executeQuery();
			LoggerUtil.getInstance().logLectura("Equipos", "Recupera equipo visitante a partir de un partido con id "+id);
			if (rs.next()) {
				return new Equipo(rs.getString(1));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
		return null;
	}

	public List<Jugador> getJugadoresByEquipoId(int idEquipo) {
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		List<Jugador> jugadores = new ArrayList<Jugador>();
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_GET_JUGADORES_BY_EQUIPO);	
			pst.setInt(1, idEquipo);
			rs = pst.executeQuery();
			LoggerUtil.getInstance().logLectura("Es_jugador", "Recupera jugadores a partir de su equipo con la id "+idEquipo);
			while(rs.next()) {
				String date = rs.getString("fecha_nacimiento");
				jugadores.add(new Jugador(rs.getInt(1), rs.getString(2), rs.getString(3),
						rs.getString(4), rs.getString(5),
						LocalDate.parse(date)));
			}
			return jugadores;
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
		return jugadores;
	}
	
	/**
	 * Devuelve todos los jugadores disponibles para la venta
	 * @return
	 */
	public List<String[]> getJugadoresEnVenta() {
	    String sentencia = "SELECT * FROM Jugador_En_Venta";

	    List<String[]> result = new ArrayList<>();
	    try (Connection con = db.getConnection(); PreparedStatement pst = con.prepareStatement(sentencia)) {
	        ResultSet rs = pst.executeQuery();
			LoggerUtil.getInstance().logLectura("Jugador_En_Venta", "Recupera todos los jugadores en venta disponibles");
	        while (rs.next()) {
	            String dni = rs.getString("dni");
	            String nombre = rs.getString("nombre");
	            String apellido = rs.getString("apellido");

	            String fechaStr = rs.getString("fecha_nacimiento");
	            Date fecha = null;
	            if (fechaStr != null) {
	                try {
	                    fecha = Date.valueOf(fechaStr); 
	                } catch (IllegalArgumentException e) {
	                    // Manejo de errores si la conversión falla
	                    System.out.println("Formato de fecha inválido: " + fechaStr);
	                }
	            }

	            String telefono = rs.getString("telefono"); 
	            double sueldo = rs.getDouble("salario");
	            double precio = rs.getDouble("precio");
	            String equipo = rs.getString("Equipo");

	            String[] item = new String[8];
	            item[0] = dni;
	            item[1] = nombre;
	            item[2] = apellido;
	            item[3] = (fecha != null) ? fecha.toString() : ""; 
	            item[4] = telefono;
	            item[5] = String.valueOf(sueldo);
	            item[6] = String.valueOf(precio);
	            item[7] = equipo;

	            result.add(item);
	        }
	        return result;
	    } catch (SQLException e) {
	        System.out.println("ERROR al acceder a la base de datos");
	        e.printStackTrace();
	    }
	    return result;
	}

	
	/**
	 * Elimina un jugador en venta en caso de ser comprado
	 * @param dni
	 * @return
	 */
	public boolean eliminarJugadorPorDni(String dni) {
	    String sentencia = "DELETE FROM Jugador_En_Venta WHERE dni = ?";

	    try (Connection con = db.getConnection(); PreparedStatement pst = con.prepareStatement(sentencia)) {
	        pst.setString(1, dni);

	        int filasAfectadas = pst.executeUpdate();

	        if (filasAfectadas > 0) {
				LoggerUtil.getInstance().logLectura("Jugador_En_Venta", "Elimina el jugador en venta con dni "+dni);
	            return true;
	        } else {
	            return false;
	        }
	    } catch (SQLException e) {
	        System.out.println("ERROR al eliminar el jugador");
	        e.printStackTrace();
	        return false;
	    }
	}

	/**
	 * Método para fichar un jugador en el sistema.
	 * Este método realiza los siguientes pasos:
	 * 1. Inserta un nuevo registro en la tabla `Usuarios`.
	 * 2. Inserta un nuevo registro en la tabla `Empleados` como "Jugador".
	 * 3. Asocia al jugador con un equipo en la tabla `Es_Jugador`.
	 * 4. Elimina al jugador de la tabla `Jugador_En_Venta` si su DNI coincide con el valor de `nif`.
	 * 
	 * El proceso se realiza dentro de una transacción. Si alguna operación falla, se revierte la transacción.
	 *
	 * @param nif             DNI del jugador.
	 * @param nombre          Nombre del jugador.
	 * @param apellido        Apellido del jugador.
	 * @param fecha_nacimiento Fecha de nacimiento del jugador.
	 * @param telefono        Teléfono del jugador.
	 * @param precio          Precio del jugador.
	 * @param id_equipo       ID del equipo al que se asocia el jugador.
	 * @param salario         Salario del jugador.
	 * @return true si la operación fue exitosa, false en caso contrario.
	 */
	public boolean ficharJugador(String nif, String nombre, String apellido, String fecha_nacimiento, String telefono,
	                             double precio, int id_equipo, double salario) {
	    boolean exito = false;
	    String insertEsJugador = "INSERT INTO Es_Jugador (id_jugador, id_equipo) VALUES (?, ?)";
	    String insertUsuario = "INSERT INTO Usuarios (dni, nombre, apellido, telefono, direccion, fecha_nacimiento) VALUES (?, ?, ?, ?, ?, ?)";
	    String insertEmpleado = "INSERT INTO Empleados (id, posicion, salario, es_deportivo) VALUES (?, ?, ?, ?)";
	    String deleteJugadorEnVenta = "DELETE FROM Jugador_En_Venta WHERE dni = ?";

	    try (Connection con = db.getConnection()) {
	        con.setAutoCommit(false); 

	        try (PreparedStatement pstUsuario = con.prepareStatement(insertUsuario, Statement.RETURN_GENERATED_KEYS);
	             PreparedStatement pstEmpleado = con.prepareStatement(insertEmpleado);
	             PreparedStatement pstJugadores = con.prepareStatement(insertEsJugador);
	             PreparedStatement pstEliminarVenta = con.prepareStatement(deleteJugadorEnVenta)) {

	            pstUsuario.setString(1, nif);
	            pstUsuario.setString(2, nombre);
	            pstUsuario.setString(3, apellido);
	            pstUsuario.setString(4, telefono);
	            pstUsuario.setString(5, null); 
	            pstUsuario.setString(6, fecha_nacimiento);
	            int filasAfectadas = pstUsuario.executeUpdate();

	            if (filasAfectadas > 0) {
					LoggerUtil.getInstance().logEscritura("Usuarios", "Inserta usuario con nif"+nif);
	                ResultSet rs = pstUsuario.getGeneratedKeys();
	                if (rs.next()) {
	                    int id = rs.getInt(1);
	                    pstEmpleado.setInt(1, id);
	                    pstEmpleado.setString(2, "Jugador"); 
	                    pstEmpleado.setDouble(3, salario);
	                    pstEmpleado.setInt(4, 1);
	                    filasAfectadas = pstEmpleado.executeUpdate();

	                    if (filasAfectadas > 0) {
	    					LoggerUtil.getInstance().logEscritura("Empleados", "Inserta empleado con id"+id);
	                        pstJugadores.setInt(1, id);
	                        pstJugadores.setInt(2, id_equipo);
	                        filasAfectadas = pstJugadores.executeUpdate();

	                        if (filasAfectadas > 0) {
		    					LoggerUtil.getInstance().logEscritura("Es_Jugador", "Inserta jugador con id"+id);
	                            pstEliminarVenta.setString(1, nif);
	                            pstEliminarVenta.executeUpdate();
		    					LoggerUtil.getInstance().logEscritura("Jugador_En_Venta", "Elimina jugador con nif"+nif);
	                            exito = true;
	                        }
	                    }
	                }
	            }
	         
	            if (exito) {
	                con.commit(); 
	            } else {
	                con.rollback(); 
	            }

	        } catch (SQLException e) {
	            con.rollback(); 
	            System.out.println("Error al añadir al jugador a la base de datos.");
	            e.printStackTrace();
	        }
	    } catch (SQLException e) {
	        System.out.println("ERROR al conectar con la base de datos.");
	        e.printStackTrace();
	    }

	    return exito;
	}
}
