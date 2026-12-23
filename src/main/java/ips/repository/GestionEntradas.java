
package ips.repository;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.Period;
import java.util.HashMap;
import java.util.Map;

import ips.model.PedidoEntradas;
import ips.service.FacturaService;
import ips.util.Database;
import ips.util.LoggerUtil;
import ips.util.Util;

public class GestionEntradas {
	private static Database db = new Database();

	private final String[] tribunas = new String[] {"A","B","C","D"};
	private final String[] secciones = new String[] {"A","B","C","D","E","F"};
	private final int maxFilas = 10;
	private final int maxAsientosFila = 15;
	SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");

	public static final int PRECIO_UNIDAD = 30; 
	private static final float DESCUENTO_EDAD = 0.33f;
	
	public static final String ASIENTO_ENTRADA = "E";
	public static final String ASIENTO_ABONO = "A";
	public static final String ASIENTO_VACIO = "V";
	


	private static final String ASIENTOS_LIBRES_EN_FILA = "Select sum(asientos) from entradas where tribuna = ? and seccion = ? and fila = ? and id_partido = ?";
	
	private static final String ASIENTOS_LIBRES_EN_FILA_ABONOS = "Select count(*) from abonos where tribuna = ? and seccion = ? and fila = ? and asientonumero <= ?";
	
	private static final String ASIENTOS_ABONADOS_EN_FILA = "Select asientoNumero from abonos where tribuna = ? and seccion = ? and fila = ? ";

	private static final String GUARDAR_ASIENTOS = "INSERT INTO Entradas (tribuna,seccion,fila,asientos,asientoInicial,asientoFinal,precio,id_partido) values (?,?,?,?,?,?,?,?)";

	private static final String TABLA_MOSTRAR = "Select * from facturas";

	private static final String TABLA_MOSTRAR2 = "Select * from abonos";
	
	private static final String INSERT_USUARIO = "INSERT INTO Usuarios (dni, nombre, apellido, telefono, direccion, fecha_nacimiento) VALUES (?, ?, ?, ?, ?, ?)";
	private static final String INSERT_ABONO = "INSERT INTO Abonos (id_usuario, tribuna, seccion, fila, asientoNumero, precio) VALUES (?, ?, ?, ?, ?, ?)";


	private String currentErrorAbono = "Error";


	public String[] getTribunas() {
		return tribunas;
	}

	public String[] getSecciones() {
		return secciones;
	}

	public int getMaxFilas() {
		return maxFilas;
	}

	public int getMaxAsientosFila() {
		return maxAsientosFila;
	}

	public boolean compra(String tribuna, String seccion, int asientos, int id_partido) {
		PedidoEntradas pedido = getFila(tribuna,seccion,asientos,id_partido);
		if(pedido == null) {
			return false;
		}
		guardarPedido(pedido);
		guardarFactura(pedido);
		//mostrarTabla();
		return true;

	}

	private void guardarPedido(PedidoEntradas pedido) {
		if (pedido.isFull()) {
			try(Connection con = db.getConnection();
					PreparedStatement pst = con.prepareStatement(GUARDAR_ASIENTOS);){ //INSERT INTO Entradas (tribuna,seccion,fila,asientos,asientoInicial,asientoFinal,precio,id_partido) values (?,?,?,?,?,?,?,?)

				pst.setString(1, pedido.getTribuna());
				pst.setString(2, pedido.getSeccion());
				pst.setInt(3, pedido.getFila());
				pst.setInt(4, pedido.getAsientos());
				pst.setInt(5, pedido.getAsientoInicial());
				pst.setInt(6, pedido.getAsientoFinal());
				pst.setInt(7, pedido.getPrecio());
				pst.setInt(8, pedido.getPartido());

				pst.execute();
		        LoggerUtil.getInstance().logEscritura("Entradas", "Inserta pedido de compra de entradas");
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

	}

	private void guardarFactura(PedidoEntradas pedido) {
		if (pedido.isFull()) {
			FacturaService fs = new FacturaService();
			fs.finalizarCompraEntradas(pedido.getPrecio());
		}
	}





	private PedidoEntradas getFila(String tribuna, String seccion, int asientos, int id_partido) {
		int fila = -1;
		int asientoInicial = -1;
		int asientoFinal = -1;
		try (Connection con = db.getConnection()) {
			for (int i = 1; i <= maxFilas; i++) {
				PreparedStatement pst = con.prepareStatement(ASIENTOS_LIBRES_EN_FILA);
				pst.setString(1, tribuna);
				pst.setString(2, seccion);
				pst.setInt(3, i); // fila
				pst.setInt(4, id_partido);
		        LoggerUtil.getInstance().logLectura("Entradas", "Recupera asientos libres de la fila nº"+i);

				ResultSet rs = pst.executeQuery();
				
				int asientosOcupados = 0;
				if (rs.next()) {
					asientosOcupados = rs.getInt(1); // Obtener la suma de asientos ocupados por entradas
				}
				rs.close();
				pst.close();

				PreparedStatement pstAbonos = con.prepareStatement(ASIENTOS_LIBRES_EN_FILA_ABONOS);
				pstAbonos.setString(1, tribuna);
				pstAbonos.setString(2, seccion);
				pstAbonos.setInt(3, i - 1); // fila
				pstAbonos.setInt(4, asientosOcupados); // fila
				ResultSet rsAbonos = pstAbonos.executeQuery();
		        LoggerUtil.getInstance().logLectura("Abonos", "Recupera asientos libres de la fila nº"+i);

				if (rsAbonos.next()) {
					asientosOcupados += rsAbonos.getInt(1); // Sumar asientos ocupados por abonados
				}
				rsAbonos.close();
				pstAbonos.close();

				int asientosDisponibles = maxAsientosFila - asientosOcupados;

				if (asientosDisponibles >= asientos && !superponeAbonado(tribuna,seccion,fila,asientosOcupados,asientos)) {
					fila = i;
					asientoInicial = asientosOcupados + 1;
					asientoFinal = asientoInicial + asientos - 1;
					return new PedidoEntradas(tribuna, seccion, fila, asientos, asientoInicial, asientoFinal, id_partido);
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return null;
	}


	private boolean superponeAbonado(String tribuna, String seccion, int fila, int asientosOcupados, int asientosReserva) {
		//System.out.println("SuperPone?");
		try (Connection con = db.getConnection()) {
			PreparedStatement pst = con.prepareStatement(ASIENTOS_ABONADOS_EN_FILA);
			pst.setString(1, tribuna);
			pst.setString(2, seccion);
			pst.setInt(3, fila - 1); // fila
	        LoggerUtil.getInstance().logLectura("Abonos", "Recupera número de asiento de un asiento de un abonado");
			ResultSet rs = pst.executeQuery();
			
			while (rs.next()) {
				int asiento = rs.getInt("asientoNumero");
				if(asiento > asientosOcupados && asiento <= asientosReserva + asientosOcupados) {
					return true;
				}
			}
			rs.close();
			pst.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	

	public void mostrarTabla() {
		try(Connection con = db.getConnection()){
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery(TABLA_MOSTRAR);
	        LoggerUtil.getInstance().logLectura("Usuarios", "Recupera todos los usuarios");
			Util.printResultSet(rs);


		} catch (SQLException e) {
			e.printStackTrace();
		}

		try(Connection con = db.getConnection()){
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery(TABLA_MOSTRAR2);
	        LoggerUtil.getInstance().logLectura("Abonos", "Recupera todos los abonos");
			Util.printResultSet(rs);


		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public String[][] generarMatrizAsientosSeccion(String tribuna,String seccion,int id_partido){
		String[][] res = new String[maxFilas][maxAsientosFila]; //False = libre true = ocupado
		try (Connection con = db.getConnection()) {
			String query = "select * from entradas where tribuna = ? and seccion = ? and id_partido = ?";
			String queryAbonados = "select * from abonos where tribuna = ? and seccion = ?";
			PreparedStatement pst = con.prepareStatement(query);
			pst.setString(1, tribuna);
			pst.setString(2, seccion);
			pst.setInt(3, id_partido);
	        LoggerUtil.getInstance().logLectura("Entradas", "Recupera todas las entradas del partido con id "+id_partido+" con tribuna "+tribuna+" y seccion "+seccion);
			ResultSet rs = pst.executeQuery();
			while (rs.next()) {
				int fila = rs.getInt("fila") - 1;
				int asientoI = rs.getInt("asientoInicial") - 1;
				int asientoF = rs.getInt("asientoFinal") - 1;
				
				for(int i = asientoI;i <=asientoF;i++) {
					res[fila][i] = ASIENTO_ENTRADA;
				}
			}
			
			PreparedStatement pst2 = con.prepareStatement(queryAbonados);
			pst2.setString(1, tribuna);
			pst2.setString(2, seccion);
	        LoggerUtil.getInstance().logLectura("Abonos", "Recupera todas las abonos con tribuna "+tribuna+" y seccion "+seccion);
			ResultSet rs2 = pst2.executeQuery();
			while (rs2.next()) {
				int fila = rs2.getInt("fila");
				int asiento = rs2.getInt("asientoNumero");
				//mostrarTabla();
				res[fila][asiento] = ASIENTO_ABONO;
				
			}
			for(int i = 0;i<res.length;i++) {
				for(int j = 0;j<res[0].length;j++) {
					if(res[i][j] == null) {
						res[i][j] = ASIENTO_VACIO;
					}
				}
			}
						
			
			rs.close();
			pst.close();
			
			rs2.close();
			pst2.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return res;
	}

	//--------------------------ABONOS-------------------------------------

	public float getPrecioAbono(Date date, String tribuna) {
		float precio = 0;
		switch(tribuna) {
		case "A":

		case "D":
			precio = 300;
			break;
		case "B":
			precio = 400;
			break;
		case "C":
			precio = 500;
			break;
		}
		float descuento = calcularDescuentoPorEdad(date);

		return precio - precio*descuento;
	}

	public float calcularDescuentoPorEdad(Date fechaNacimiento) {
        if (fechaNacimiento == null) return 0;

        LocalDate birthDate = fechaNacimiento.toLocalDate();
        LocalDate currentDate = LocalDate.now();
        int edad = Period.between(birthDate, currentDate).getYears();

		return (edad < 18 || edad >= 65) ? DESCUENTO_EDAD : 0;
	}
	
	public boolean comprarNuevoAbono(String selectedDni, String nombre, String apellidos, String telefono,
			String direccion, Date fechaNacimiento, String tribuna, String seccion, double precio, int fila, int asiento) {
		if(checkData(selectedDni,nombre,apellidos,telefono,direccion,fechaNacimiento,tribuna,seccion,precio,fila,asiento)) {
			creaUsuario(selectedDni,nombre,apellidos,telefono,direccion,fechaNacimiento);
			compraAbono(selectedDni,tribuna,seccion,precio,fila,asiento);
			facturaAbono(precio);
			return true;
		}
		return false;
		
	}

	private void creaUsuario(String dni, String nombre, String apellidos, String telefono, String direccion,
			Date fechaNacimiento) {
		try (Connection con = db.getConnection();
			 PreparedStatement pst = con.prepareStatement(INSERT_USUARIO)) {
			pst.setString(1, dni);
			pst.setString(2, nombre);
			pst.setString(3, apellidos);
			pst.setString(4, telefono);
			pst.setString(5, direccion);
			pst.setDate(6, new java.sql.Date(fechaNacimiento.getTime()));
			pst.executeUpdate();
			LoggerUtil.getInstance().logEscritura("Usuarios", "Inserta un usuario con dni "+dni+" y nombre "+nombre);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	private void compraAbono(String dni, String tribuna, String seccion, double precio, int fila, int asiento) {
		int id = getUsuarioIdPorDni(dni);
		try (Connection con = db.getConnection();
			 PreparedStatement pst = con.prepareStatement(INSERT_ABONO)) {
			pst.setInt(1, id);
			pst.setString(2, tribuna);
			pst.setString(3, seccion);
			pst.setInt(4,fila); 
			pst.setInt(5, asiento); 
			pst.setDouble(6, precio);
			pst.executeUpdate();
			LoggerUtil.getInstance().logEscritura("Abonos", "Inserta un abono para el usuario con dni "+dni+" en la tribuna "+tribuna+", seccion "+seccion+", fila "+fila+" y asiento "+asiento);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	private Integer getUsuarioIdPorDni(String dni) {
		try (Connection con = db.getConnection();
			PreparedStatement pst = con.prepareStatement("SELECT id FROM Usuarios WHERE dni = ?")) {
			pst.setString(1, dni);
			ResultSet rs = pst.executeQuery();
			LoggerUtil.getInstance().logLectura("Usuarios", "Recupera usuario con dni "+dni);
			if (rs.next()) {
				return rs.getInt("id");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return -1; 
	}
	
	

	private void facturaAbono(double precio) {
		FacturaService fs = new FacturaService();
		fs.finalizarCompraAbonos(precio);
	}
		
	
		

	private boolean checkData(String dni,String nombre, String apellidos, String telefono, String direccion, Date fechaNacimiento,
			String tribuna, String seccion, double precio, int fila, int asiento) {
		if (Util.vacioOBlanco(nombre) || Util.vacioOBlanco(dni) || Util.vacioOBlanco(apellidos) || Util.vacioOBlanco(telefono) ||
				Util.vacioOBlanco(direccion) || Util.vacioOBlanco(tribuna) || Util.vacioOBlanco(seccion)) {
			currentErrorAbono = "Datos introducidos erroneos";
			return false;
		}

		if (fechaNacimiento == null) {
			currentErrorAbono = "Fecha invalida";
			return false;
		}

		if (precio <= 0) {
			return false;
		}
		
		if(!asientoLibre(tribuna,seccion,fila,asiento)) {
			currentErrorAbono = "El asiento esta ocupado";
			return false;
		}
		
		return true;
	}
		private boolean asientoLibre(String tribuna, String seccion, int fila, int asiento) {
			try (Connection con = db.getConnection()) {
				String queryAsientoOcupado = "select * from abonos where tribuna = ? and seccion = ? and fila = ? and asientoNumero = ?";
				PreparedStatement pst = con.prepareStatement(queryAsientoOcupado );
				pst.setString(1, tribuna);
				pst.setString(2, seccion);
				pst.setInt(3, fila);
				pst.setInt(4, asiento);
				ResultSet rs = pst.executeQuery();
		        LoggerUtil.getInstance().logLectura("Abonos", "Recupera abono libre con tribuna "+tribuna+", seccion "+seccion+", fila "+fila+" y asiento "+asiento);

				if(rs.next()) {
					return false;
				}
				return true;
			} catch (SQLException e) {
				e.printStackTrace();
			}
			return false;
	}

		public Map<String, Integer> getPartidos() {
			Map<String, Integer> partidosMap = new HashMap<>();
			String partidos = "SELECT p.id, eLocal.nombre AS nombre_equipo_local, "
					+ "p.nombre_equipo_visitante, h.fecha, h.h_inicio, h.h_fin FROM Partidos p JOIN Equipos eLocal ON p.id_equipo_local = eLocal.id_equipo "
					+ "JOIN Horarios h ON p.id_horario = h.id";
			try (Connection con = db.getConnection();
					Statement st = con.createStatement();
					ResultSet rs = st.executeQuery(partidos)) {
		       		LoggerUtil.getInstance().logLectura("Partidos", "Recupera todos los Partidos");
				while (rs.next()) {
					int idPartido = rs.getInt("id");
					String nombreEquipoLocal = rs.getString("nombre_equipo_local");
					String nombreEquipoVisitante = rs.getString("nombre_equipo_visitante");
					String fecha = rs.getString("fecha");
					String horaInicio = rs.getString("h_inicio");
					String horaFin = rs.getString("h_fin");

					String clave = String.format("%s - %s - %s %s-%s", 
							nombreEquipoLocal, nombreEquipoVisitante, 
							fecha, horaInicio, horaFin);
					partidosMap.put(clave, idPartido);
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}

			return partidosMap;
		}
		
		public String getSiguientePartido() {
	        String siguientePartido = null;
	        String consulta = "SELECT p.id, eLocal.nombre AS nombre_equipo_local, "
	                + "p.nombre_equipo_visitante, h.fecha, h.h_inicio, h.h_fin "
	                + "FROM Partidos p "
	                + "JOIN Equipos eLocal ON p.id_equipo_local = eLocal.id_equipo "
	                + "JOIN Horarios h ON p.id_horario = h.id "
	                + "WHERE h.fecha >= ? "
	                + "ORDER BY h.fecha, h.h_inicio "
	                + "LIMIT 1";

	        try (Connection con = db.getConnection();
	             PreparedStatement pst = con.prepareStatement(consulta)) {

	            LocalDate fechaActual = LocalDate.now();
	            pst.setDate(1, Date.valueOf(fechaActual));

	            ResultSet rs = pst.executeQuery();
	       		LoggerUtil.getInstance().logLectura("Partidos", "Recupera siguiente partido a la fecha "+fechaActual);
	            if (rs.next()) {
	                String nombreEquipoLocal = rs.getString("nombre_equipo_local");
	                String nombreEquipoVisitante = rs.getString("nombre_equipo_visitante");
	                String fecha = rs.getString("fecha");
	                String horaInicio = rs.getString("h_inicio");
	                String horaFin = rs.getString("h_fin");

	                siguientePartido = String.format("%s - %s - %s %s-%s",
	                        nombreEquipoLocal, nombreEquipoVisitante,
	                        fecha, horaInicio, horaFin);
	            }

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }

	        return siguientePartido;
	       }

		public String getErrorAbono() {
			return currentErrorAbono ;
		}

		public boolean iniciaSesion(String selectedDni) {
			int id = getUsuarioIdPorDni(selectedDni);
			if(id == -1)return false;
			try (Connection con = db.getConnection()) {
				String queryAsientoOcupado = "select * from abonos where id_usuario = ?";
				PreparedStatement pst = con.prepareStatement(queryAsientoOcupado );
				pst.setInt(1, id);
				ResultSet rs = pst.executeQuery();
	       		LoggerUtil.getInstance().logLectura("Abonos", "Recupera todos los abonos de usuario con id "+id);
				if(rs.next()) {
					return true;
				}
				return false;
			} catch (SQLException e) {
				e.printStackTrace();
			}
			return false;
		}

		public int getSiguientePartidoId() {
		    int siguientePartidoId = -1;
		    String consulta = "SELECT p.id "
		            + "FROM Partidos p "
		            + "JOIN Horarios h ON p.id_horario = h.id "
		            + "WHERE h.fecha >= ? "
		            + "ORDER BY h.fecha, h.h_inicio "
		            + "LIMIT 1";

		    try (Connection con = db.getConnection();
		         PreparedStatement pst = con.prepareStatement(consulta)) {

		        LocalDate fechaActual = LocalDate.now();
		        pst.setDate(1, Date.valueOf(fechaActual));

		        ResultSet rs = pst.executeQuery();
	       		LoggerUtil.getInstance().logLectura("Partidos", "Recupera la id del siguiente partido desde la fecha "+fechaActual);

		        if (rs.next()) {
		            siguientePartidoId = rs.getInt("id");
		        }

		    } catch (SQLException e) {
		        e.printStackTrace();
		    }

		    return siguientePartidoId;
		}

		public String getTribuna(String selectedDni) {
		    String tribuna = null;
		    String consulta = "SELECT tribuna FROM Abonos a JOIN Usuarios u ON a.id_usuario = u.id WHERE u.dni = ?";

		    try (Connection con = db.getConnection();
		         PreparedStatement pst = con.prepareStatement(consulta)) {

		        pst.setString(1, selectedDni);
		        ResultSet rs = pst.executeQuery();
	       		LoggerUtil.getInstance().logLectura("Abonos", "Recupera tribuna del abono del usuario con dni "+selectedDni);

		        if (rs.next()) {
		            tribuna = rs.getString("tribuna");
		        }

		    } catch (SQLException e) {
		        e.printStackTrace();
		    }

		    return tribuna;
		}

		public String getSeccion(String selectedDni) {
		    String seccion = null;
		    String consulta = "SELECT seccion FROM Abonos a JOIN Usuarios u ON a.id_usuario = u.id WHERE u.dni = ?";

		    try (Connection con = db.getConnection();
		         PreparedStatement pst = con.prepareStatement(consulta)) {

		        pst.setString(1, selectedDni);
		        ResultSet rs = pst.executeQuery();
	       		LoggerUtil.getInstance().logLectura("Abonos", "Recupera seccion del abono del usuario con dni "+selectedDni);

		        if (rs.next()) {
		            seccion = rs.getString("seccion");
		        }

		    } catch (SQLException e) {
		        e.printStackTrace();
		    }

		    return seccion;
		}

		public Integer getFila(String selectedDni) {
		    Integer fila = null;
		    String consulta = "SELECT fila FROM Abonos a JOIN Usuarios u ON a.id_usuario = u.id WHERE u.dni = ?";

		    try (Connection con = db.getConnection();
		         PreparedStatement pst = con.prepareStatement(consulta)) {

		        pst.setString(1, selectedDni);
		        ResultSet rs = pst.executeQuery();
	       		LoggerUtil.getInstance().logLectura("Abonos", "Recupera fila del abono del usuario con dni "+selectedDni);

		        if (rs.next()) {
		            fila = rs.getInt("fila");
		        }

		    } catch (SQLException e) {
		        e.printStackTrace();
		    }

		    return fila;
		}

		public Integer getAsiento(String selectedDni) {
		    Integer columna = null;
		    String consulta = "SELECT asientoNumero FROM Abonos a JOIN Usuarios u ON a.id_usuario = u.id WHERE u.dni = ?";

		    try (Connection con = db.getConnection();
		         PreparedStatement pst = con.prepareStatement(consulta)) {

		        pst.setString(1, selectedDni);
		        ResultSet rs = pst.executeQuery();
	       		LoggerUtil.getInstance().logLectura("Abonos", "Recupera asiento del abono del usuario con dni "+selectedDni);

		        if (rs.next()) {
		            columna = rs.getInt("asientoNumero");
		        }

		    } catch (SQLException e) {
		        e.printStackTrace();
		    }

		    return columna;
		}

		public boolean esSiguientePartidoEspecial() {
			int partidoId = getSiguientePartidoId();
			String consulta = "SELECT es_importante FROM Partidos WHERE id = ?";
			try (Connection con = db.getConnection();
			       PreparedStatement pst = con.prepareStatement(consulta)) {

			        pst.setInt(1, partidoId);
			        ResultSet rs = pst.executeQuery();
		       		LoggerUtil.getInstance().logLectura("Partidos", "Recupera si el partido con id "+partidoId+" es especial o no");

			        if (rs.next()) {
			            if(rs.getInt("es_importante") == 1) {
			            	return true;
			            }
			        }

			    } catch (SQLException e) {
			        e.printStackTrace();
			    }
			return false;
		}

		public float generatePrecioSuplemento() {
			return (getSiguientePartidoId() * 5);
			
		}

		public void pagarSuplemento(String selectedDni) {
			float precio = generatePrecioSuplemento(); // A cambiar si se obtiene forma de calcular el suplemento
			int id = getUsuarioIdPorDni(selectedDni);
			
			String update = "UPDATE Abonos SET precio = precio + ? WHERE id = ?";
			try (Connection con = db.getConnection();
			       PreparedStatement pst = con.prepareStatement(update)) {

			        pst.setFloat(1, precio);
			        pst.setInt(2, id);
			        pst.executeUpdate();
		       		LoggerUtil.getInstance().logEscritura("Partidos", "Paga el suplemento del abonado con dni "+selectedDni);

			       

			    } catch (SQLException e) {
			        e.printStackTrace();
			    }
			guardarSuplemento(precio);
			
		}

		private void guardarSuplemento(float precio) {
			FacturaService fs = new FacturaService();
			fs.finalizarCompraSuplemento(precio);		
		}
			
		

}




