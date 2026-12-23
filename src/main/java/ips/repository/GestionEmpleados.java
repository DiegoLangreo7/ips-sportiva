
package ips.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import ips.model.Credenciales;
import ips.model.Empleado;
import ips.model.Jugador;
import ips.service.CredencialesService;
import ips.util.Database;
import ips.util.LoggerUtil;
import ips.util.Util;

public class GestionEmpleados {

	private static Database db = new Database();
	private static final String[] puestosDeportivos = { "Jugador", "Entrenador" };
	private static final String[] puestosNoDeportivos = { "Gerente", "Vendedor de entradas/abonos",
			"Encargados de tienda", "Gestor de instalaciones", "Empleados de tienda", "Jardinería", "Medico",
			"Director de comunicaciones", "Administrador", "Director deportivo" };

	private static final String UPDATE_HORARIO = "UPDATE Horarios SET h_inicio = ?, h_fin = ? WHERE id = ?";
	
	private static final String INSERT_ASIGNACION_EMPLEADOS = "INSERT INTO Asignacion_Empleados (empleado_id, horario_id, tipo_reserva, tipo_horario) VALUES (?, ?, ?, ?)";
	
	private static final String INSERT_HORARIO = "INSERT INTO Horarios (h_inicio, h_fin, fecha) VALUES (?, ?, ?)";
	
	private static final String SELECT_HORARIO_SEMANAL = "SELECT h.h_inicio, h.h_fin, h.id, h.fecha"
			+ " FROM Empleados e" + " JOIN Asignacion_Empleados ae ON e.id = ae.empleado_id"
			+ " JOIN Horarios h ON ae.horario_id = h.id" + " WHERE e.id = ?" + "  AND ae.tipo_reserva = 'TRABAJO'"
			+ "  AND ae.tipo_horario = 'SEMANAL'";
	private static final String SELECT_DNI = "SELECT nombre FROM Usuarios WHERE dni = ?";

	private static final String SELECT_EMPLEADOS = "SELECT * FROM Usuarios u JOIN Empleados e ON u.id = e.id";

	private static final String SELECT_HORARIO_DIARIO = "SELECT h.h_inicio, h.h_fin, h.fecha, h.id"
			+ " FROM Usuarios e" + " JOIN Asignacion_Empleados ae ON e.id = ae.empleado_id"
			+ " JOIN Horarios h ON ae.horario_id = h.id" + " WHERE e.id = ?" + "  AND ae.tipo_reserva = 'TRABAJO'"
			+ " AND ae.tipo_horario = 'DIARIO'";
	private static final String SELECT_HORARIO_DIARIO_ANADIR = "SELECT h.h_inicio, h.h_fin, h.fecha, h.id"
			+ " FROM Empleados e" + " JOIN Asignacion_Empleados ae ON e.id = ae.empleado_id"
			+ " JOIN Horarios h ON ae.horario_id = h.id" + " WHERE e.id = ?" + "  AND ae.tipo_reserva = 'TRABAJO'"
			+ "  AND ae.tipo_horario = 'DIARIO' AND h.fecha = ?";
	private static final String DELETE_HORARIO = "DELETE FROM Asignacion_Empleados WHERE empleado_id = ? AND horario_id = ?";

	private static final String FIND_ALL_BY_POSICION = "SELECT * FROM Empleados e JOIN Usuarios u ON e.id = u.id WHERE posicion = ?";

	private static final String FIND_HORARIO_DIARIO = "SELECT h.id, h.h_inicio, h.h_fin, h.fecha" + " FROM Empleados e"
			+ " JOIN Asignacion_Empleados ae ON e.id = ae.empleado_id" + " JOIN Horarios h ON ae.horario_id = h.id"
			+ " WHERE e.id = ?" + "  AND ae.tipo_reserva = 'TRABAJO'"
			+ "  AND ae.tipo_horario = 'DIARIO' AND h.fecha = ?";

	private static final String FIND_HORARIO_SEMANAL = "SELECT h.id, h.h_inicio, h.h_fin, h.fecha" + " FROM Empleados e"
			+ " JOIN Asignacion_Empleados ae ON e.id = ae.empleado_id" + " JOIN Horarios h ON ae.horario_id = h.id"
			+ " WHERE e.id = ?" + "  AND ae.tipo_reserva = 'TRABAJO'"
			+ "  AND ae.tipo_horario = 'SEMANAL' AND h.fecha = ?";

	private static final String FIND_INSTALACIONES_LIBRES = "SELECT i.id, i.nombre_instalacion "
	+ "	   FROM Instalaciones i WHERE i.id NOT IN "
	+ "	   (SELECT ae.instalacion_id "
	+ "    FROM Asignacion_entrenamiento ae JOIN Horarios h ON ae.horario_id = h.id "
	+ "		WHERE (h.h_inicio <= ? AND h.h_fin >= ?)"
	+ "		OR (h.h_inicio <= ? AND h.h_fin >= ?)"
	+ "		OR (? <= h.h_inicio AND ? >= h.h_fin))"
	+ "	   AND i.id NOT IN "
	+ "    (SELECT aj.instalacion_id FROM Asignacion_Jardineros aj "
	+ "		WHERE (aj.h_inicio <= ? AND aj.h_fin >= ?)"
	+ "		OR (aj.h_inicio <= ? AND aj.h_fin >= ?)"
	+ "		OR (? <= aj.h_inicio AND ? >= aj.h_fin)"
	+ "		AND aj.empleado_id = ?)";
	
	private static final String INSERT_ASIGNACION_JARDINEROS = "INSERT INTO Asignacion_Jardineros (empleado_id, h_inicio, h_fin, instalacion_id) "
			+ "VALUES (?, ?, ?, ?)";

	private static final String DELETE_HORARIO_FECHA = "DELETE FROM Asignacion_Empleados " + "WHERE horario_id IN ("
			+ "    SELECT h.id FROM Horarios h WHERE h.fecha = ?" + ") AND empleado_id = ?";
	
	private static final String FIND_TAREAS_BY_JARDINERO_ID = "SELECT u.dni, u.nombre, i.nombre_instalacion, a.h_inicio, a.h_fin "
			+ "FROM Asignacion_Jardineros a " + "JOIN Empleados e ON e.id = a.empleado_id JOIN Usuarios u ON u.id = e.id "
			+ "JOIN Instalaciones i ON i.id = a.instalacion_id " + "WHERE a.empleado_id = ?";
	
	private static final String SELECT_EMPLEADO = "SELECT u.nombre, u.apellido, u.telefono, u.fecha_nacimiento, e.salario FROM Usuarios u JOIN Empleados e ON e.id=u.id WHERE e.id = ?";
	
	private static final String DELETE_EMPLEADOS = "DELETE FROM Empleados WHERE id = ?";
	
	private static final String DELETE_USUARIO = "DELETE FROM Usuarios WHERE id = ?";
	
	private static final String UPDATE_EMPLEADO = "UPDATE Empleados SET salario = ? WHERE id = ?";
	
	private static final String UPDATE_USUARIO = "UPDATE Usuarios SET dni = ?, nombre = ?, apellido = ?, telefono = ?, "
			+ "fecha_nacimiento = ? WHERE id = ?";
	
	private static final String INSERT_USUARIO = "INSERT INTO Usuarios (dni, nombre, apellido, telefono, fecha_nacimiento) VALUES (?,?,?,?,?)";
	
	private static final String INSERT_CREDENCIALES = "INSERT INTO Credenciales (id, usuario, contrasena, rol) VALUES (?,?,?,?)";
	
	private static final String INSERT_EMPLEADO = "INSERT INTO Empleados (id, posicion, salario, es_deportivo) "
			+ "VALUES (?, ?, ?, ?)";
	
	private static final String TABLA_MOSTRAR = "SELECT * FROM jugador_evento";

	private static final String TABLA_MOSTRAR2 = "SELECT * FROM jugador_estadisticas_partido";

	
	/**
	 * Añade empleados a la base de datos
	 * 
	 * @param service  Servicio de credenciales
	 * @param empleado Empleado a añadir
	 * @return true si se añadió correctamente o false en caso contrario
	 */
	public boolean aniadirEmpleados(CredencialesService service, Credenciales c, Empleado empleado) {
		try (Connection con = db.getConnection();
				PreparedStatement pst1 = con.prepareStatement(INSERT_USUARIO); 
				PreparedStatement pst2 = con.prepareStatement(INSERT_EMPLEADO);
				PreparedStatement pst3 = con.prepareStatement(INSERT_CREDENCIALES)) {

			pst1.setString(1, empleado.getDni());
			pst1.setString(2, empleado.getNombre());
			pst1.setString(3, empleado.getApellido());
			pst1.setString(4, empleado.getTelefono());
			pst1.setString(5, empleado.getFechaNacimiento());
			
			int affectedRows = pst1.executeUpdate();
			
			if (affectedRows == 0) {
				throw new SQLException("Fallo en la inserción del usuario.");
			}
            LoggerUtil.getInstance().logEscritura("Usuarios", "Inserta nuevo usuario");
			try (ResultSet generatedKeys = pst1.getGeneratedKeys()) {
				if (generatedKeys.next()) {
					int id = generatedKeys.getInt(1);

					pst2.setInt(1, id);
					pst2.setString(2, empleado.getPosicion());
					pst2.setInt(3, empleado.getSalario());
					pst2.setBoolean(4, empleado.isDeportivo());
					
					affectedRows = pst2.executeUpdate();
					
					if (affectedRows == 0) {
						throw new SQLException("Fallo en la inserción de empleado.");
					}
		            LoggerUtil.getInstance().logEscritura("Empleados", "Inserta nuevo empleado");

					if (!service.registro(id, c.getUsername(), c.getPassword(), c.getRol())) {
						throw new SQLException("Fallo en la inserción de las credenciales");
					}
				} else {
					throw new SQLException("Fallo en la insercion.");
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
		return true;
	}

	
	/**
	 * Devuelve una lista con los puestos disponibles según si es deportivo o no
	 * 
	 * @param esDeportivo true si es deportivo y false si no
	 * @return lista de puestos disponibles
	 */
	public String[] puestosDisponibles(boolean esDeportivo) {
		if (esDeportivo) {
			return puestosDeportivos;
		} else {
			return puestosNoDeportivos;
		}
	}

	/**
	 * Devuelve los empleados en forma de lista de String
	 * 
	 * @return
	 */
	public List<String[]> getEmpleadosListaString() {
		try (Connection con = db.getConnection(); Statement st = con.createStatement();) {
			ResultSet rs = st.executeQuery(SELECT_EMPLEADOS);
            LoggerUtil.getInstance().logLectura("Empleados", "Recupera todos los empleados");
			return toListEmpleados(rs);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public List<Empleado> getEmpleadosLista() {
		try (Connection con = db.getConnection(); Statement st = con.createStatement();) {
			ResultSet rs = st.executeQuery(SELECT_EMPLEADOS);
            LoggerUtil.getInstance().logLectura("Empleados", "Recupera todos los empleados");
			return toListEmpleadosObj(rs);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	private List<String[]> toListEmpleados(ResultSet rs) throws SQLException {
		List<String[]> result = new ArrayList<>();
		while (rs.next()) {
			String id = rs.getString("id");
			String dni = rs.getString("dni");
			String nombre = rs.getString("nombre");
			String apellido = rs.getString("apellido");
			String telefono = rs.getString("telefono");
			String fecha_nacimiento = (rs.getString("fecha_nacimiento"));
			String posicion = rs.getString("posicion");
			int salario = rs.getInt("salario");
			boolean esDeportivo = rs.getBoolean("es_deportivo");
			result.add(
					new Empleado(id, dni, nombre, apellido, telefono, fecha_nacimiento, posicion, salario, esDeportivo)
							.formateaEmpleado());
		}
		return result;
	}
	
	private List<Empleado> toListEmpleadosObj(ResultSet rs) throws SQLException {
		
		List<Empleado> result = new ArrayList<>();
		while (rs.next()) {
			String id = rs.getString("id");
			String dni = rs.getString("dni");
			String nombre = rs.getString("nombre");
			String apellido = rs.getString("apellido");
			String telefono = rs.getString("telefono");
			String fecha_nacimiento = (rs.getString("fecha_nacimiento"));
			String posicion = rs.getString("posicion");
			int salario = rs.getInt("salario");
			boolean esDeportivo = rs.getBoolean("es_deportivo");
			result.add(new Empleado(id, dni, nombre, apellido, telefono, fecha_nacimiento, posicion, salario, esDeportivo));
		}
		return result;
	}

	/**
	 * Retorna los datos basicos de un empleado en un array de String
	 * 
	 * @param id DNI del empleado
	 * @return En un array, el nombre, apellido, telefono, fecha de nacimiento y
	 *         salario.
	 */
	public String[] obtenerDatosEmpleado(int id) {
		String[] result = new String[7];
		try (Connection con = db.getConnection(); PreparedStatement pst = con.prepareStatement(SELECT_EMPLEADO);) {
			pst.setInt(1, id);
			ResultSet rs = pst.executeQuery();
			result[0] = rs.getString("nombre");
			result[1] = rs.getString("apellido");
			result[2] = rs.getString("telefono");
			result[3] = rs.getString("fecha_nacimiento");
			result[4] = rs.getInt("salario") + "";
            LoggerUtil.getInstance().logLectura("Empleados", "Recupera empleado con id "+id);
			return result;
		} catch (SQLException e) {
			System.out.println("ERROR al acceder a la base de datos");
			e.printStackTrace();
		}
		return null;
	}

	/**
	 * Actualiza el empleado con los datos pasados como parametro
	 * 
	 * @param datosEmpleado DNI, nombre, apellido, telefono, fecha, salario
	 * @param dni_empleado  DNI del empleado (para buscarlo)
	 */
	public void actualizarEmpleado(String[] datosEmpleado, int id) {

		try (Connection con = db.getConnection();
				PreparedStatement pst1 = con.prepareStatement(UPDATE_EMPLEADO);
				PreparedStatement pst2 = con.prepareStatement(UPDATE_USUARIO);) {
			pst2.setString(1, datosEmpleado[0]);
			pst2.setString(2, datosEmpleado[1]);
			pst2.setString(3, datosEmpleado[2]);
			pst2.setString(4, datosEmpleado[3]);
			pst2.setString(5, datosEmpleado[4]);
			pst2.setInt(6, id);

			pst1.setDouble(1, Double.parseDouble(datosEmpleado[5]));
			pst1.setInt(2, id);

			pst1.executeUpdate();
            LoggerUtil.getInstance().logEscritura("Empleados", "Actualiza empleado con id "+id);

			pst2.executeUpdate();
            LoggerUtil.getInstance().logEscritura("Empleados", "Actualiza usuario con id "+id);

		} catch (SQLException e) {
			e.printStackTrace();
		} catch (NumberFormatException e) {
			System.out.println("Error al convertir el salario a un número.");
		}
	}

	public boolean eliminarEmpleado(int id) {
		if (id < 0) {
			throw new IllegalArgumentException("El ID no puede ser < 0");
		}
		try (Connection con = db.getConnection();
				PreparedStatement pst1 = con.prepareStatement(DELETE_EMPLEADOS);
				PreparedStatement pst2 = con.prepareStatement(DELETE_USUARIO)) {
			pst1.setInt(1, id);
			pst2.setInt(1, id);
			int filasEliminadas = pst1.executeUpdate();
			pst2.executeUpdate();
			if (filasEliminadas > 0) {
	            LoggerUtil.getInstance().logEscritura("Empleados", "Elimina empleado con id "+id);
				return true;
			} else {
				return false;
			}
		} catch (SQLException e) {
			return false;
		}
	}

	/**
	 * Comprueba que el DNI no este asociado a ningun empleado más (es clave
	 * primaria)
	 * 
	 * @param dni
	 * @return true si no existe el DNI en la base de datos o false en caso
	 *         contrario
	 */
	public boolean compruebaDni(String dni) {
		try (Connection con = db.getConnection(); PreparedStatement pst = con.prepareStatement(SELECT_DNI);) {
			pst.setString(1, dni);
			ResultSet rs = pst.executeQuery();
            LoggerUtil.getInstance().logEscritura("Empleados", "Comprueba que existe empleado con dni "+dni);
			return !rs.next();
		} catch (SQLException e) {
			return false;
		}
	}

	public List<List<String>> getHorarioSemanal(int id) {
		List<List<String>> result = new ArrayList<>();

		for (int i = 0; i < 7; i++) {
			result.add(new ArrayList<>(List.of("", "", ""))); // h_inicio, h_fin por defecto
		}

		try (Connection con = db.getConnection();
				PreparedStatement pst = con.prepareStatement(SELECT_HORARIO_SEMANAL);) {
			pst.setInt(1, id);
			ResultSet rs = pst.executeQuery();
            LoggerUtil.getInstance().logLectura("Horarios", "Obtiene horario semanal de empleado con id "+id);

			while (rs.next()) {
				String hInicio = rs.getString("h_inicio");
				String hFin = rs.getString("h_fin");
				String dia = rs.getString("fecha");

				switch (dia.toLowerCase()) {
				case "lunes":
					result.set(0, new ArrayList<>(List.of(hInicio, hFin, dia)));
					break;
				case "martes":
					result.set(1, new ArrayList<>(List.of(hInicio, hFin, dia)));
					break;
				case "miercoles":
					result.set(2, new ArrayList<>(List.of(hInicio, hFin, dia)));
					break;
				case "jueves":
					result.set(3, new ArrayList<>(List.of(hInicio, hFin, dia)));
					break;
				case "viernes":
					result.set(4, new ArrayList<>(List.of(hInicio, hFin, dia)));
					break;
				case "sabado":
					result.set(5, new ArrayList<>(List.of(hInicio, hFin, dia)));
					break;
				case "domingo":
					result.set(6, new ArrayList<>(List.of(hInicio, hFin, dia)));
					break;
				default:
					break;
				}
			}
			return result;
		} catch (SQLException e) {
			return result;
		}
	}

	public List<List<String>> getHorarioDiario(int id) {
		List<List<String>> result = new ArrayList<>();
		try (Connection con = db.getConnection();
				PreparedStatement pst = con.prepareStatement(SELECT_HORARIO_DIARIO);) {
			pst.setInt(1, id);
			ResultSet rs = pst.executeQuery();
            LoggerUtil.getInstance().logLectura("Horarios", "Obtiene horario diario de empleado con id "+id);

			while (rs.next()) {
				List<String> horario = new ArrayList<>();
				horario.add(rs.getString(1));
				horario.add(rs.getString(2));
				horario.add(rs.getString(3));
				horario.add(rs.getString(4));
				result.add(horario);
			}
			return result;
		} catch (SQLException e) {
			e.printStackTrace();
			return result;
		}
	}

	public boolean eliminarHorario(int id_horario, int id_empleado) {
		try (Connection con = db.getConnection(); PreparedStatement pst = con.prepareStatement(DELETE_HORARIO);) {
			pst.setInt(1, id_horario);
			pst.setInt(2, id_empleado);

			int filasAfectadas = pst.executeUpdate();

			if (filasAfectadas > 0) {
	            LoggerUtil.getInstance().logEscritura("Horarios", "Elimina horario con id "+id_horario+" de empleado con id "+id_empleado);
				return true;
			} else {
				return false;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	/**
	 * Añade un horario diario a la BD
	 * 
	 * @param h_inicio       Hora de inicio
	 * @param h_fin          Hora de fin
	 * @param deFechaAString Fecha del dia en concreto
	 */
	public boolean aniadirHorarioDiario(int id_empleado, String h_inicio, String h_fin, String fecha) {
		PreparedStatement psHorario = null;
		PreparedStatement psAsignacion = null;
		PreparedStatement psSelect = null;
		PreparedStatement psUpdate = null;
		ResultSet rs = null;
		ResultSet generatedKeys = null;

		try (Connection con = db.getConnection();) {
			con.setAutoCommit(false);

			psSelect = con.prepareStatement(SELECT_HORARIO_DIARIO_ANADIR);
			psSelect.setInt(1, (id_empleado));
			psSelect.setString(2, fecha);
			rs = psSelect.executeQuery();

			if (rs.next()) {
	            LoggerUtil.getInstance().logEscritura("Horarios", "Añade horario diario a empleado con id"+id_empleado);
				int horarioId = rs.getInt("id");
				psUpdate = con.prepareStatement(UPDATE_HORARIO);
				psUpdate.setString(1, h_inicio);
				psUpdate.setString(2, h_fin);
				psUpdate.setInt(3, horarioId);
				psUpdate.executeUpdate();
			} else {
				psHorario = con.prepareStatement(INSERT_HORARIO, Statement.RETURN_GENERATED_KEYS);
				psHorario.setString(1, h_inicio);
				psHorario.setString(2, h_fin);
				psHorario.setString(3, fecha);
				psHorario.executeUpdate();

				generatedKeys = psHorario.getGeneratedKeys();
				int horarioId = 0;
				if (generatedKeys.next()) {
					horarioId = generatedKeys.getInt(1);
				}

				psAsignacion = con.prepareStatement(INSERT_ASIGNACION_EMPLEADOS);
				psAsignacion.setInt(1, (id_empleado));
				psAsignacion.setInt(2, horarioId);
				psAsignacion.setString(3, "TRABAJO");
				psAsignacion.setString(4, "DIARIO");
				psAsignacion.executeUpdate();

				generatedKeys.close();
				psHorario.close();
				psAsignacion.close();
			}
			con.commit();
			con.close();
			return true;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean aniadirHorarioSemanal(int id_empleado, String h_inicio, String h_fin, String diaSemana) {
        LoggerUtil.getInstance().logEscritura("Horarios", "Añade horario semanal a empleado con id"+id_empleado);
		PreparedStatement psHorario = null;
		PreparedStatement psAsignacion = null;
		PreparedStatement psSelect = null;
		PreparedStatement psUpdate = null;
		ResultSet rs = null;
		ResultSet generatedKeys = null;

		try (Connection con = db.getConnection();) {
			psSelect = con.prepareStatement(SELECT_HORARIO_SEMANAL);
			psSelect.setInt(1, (id_empleado));
			rs = psSelect.executeQuery();

			if (rs.next()) {
				int horarioId = -1;
				while (rs.next()) {
					if ((rs.getString("fecha")).compareToIgnoreCase(diaSemana) == 0) {
						horarioId = rs.getInt("id");
						break;
					}
				}
				if (horarioId != -1) {
					psUpdate = con.prepareStatement(UPDATE_HORARIO);
					psUpdate.setString(1, h_inicio);
					psUpdate.setString(2, h_fin);
					psUpdate.setInt(3, horarioId);
					psUpdate.executeUpdate();
					rs.close();
					psUpdate.close();
					psSelect.close();
					con.close();
					return true;
				}
			}
			psHorario = con.prepareStatement(INSERT_HORARIO, Statement.RETURN_GENERATED_KEYS);
			psHorario.setString(1, h_inicio);
			psHorario.setString(2, h_fin);
			psHorario.setString(3, diaSemana);
			psHorario.executeUpdate();

			generatedKeys = psHorario.getGeneratedKeys();
			int horarioId = 0;
			if (generatedKeys.next()) {
				horarioId = generatedKeys.getInt(1);
			}

			psAsignacion = con.prepareStatement(INSERT_ASIGNACION_EMPLEADOS);
			psAsignacion.setInt(1, (id_empleado));
			psAsignacion.setInt(2, horarioId);
			psAsignacion.setString(3, "TRABAJO");
			psAsignacion.setString(4, "SEMANAL");
			psAsignacion.executeUpdate();

			generatedKeys.close();
			psHorario.close();
			psAsignacion.close();
			con.close();
			return true;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public List<String[]> findAllByPosicion(String posicion) {
		Connection con = null;
		PreparedStatement pst = null;
		try {
			con = db.getConnection();
			pst = con.prepareStatement(FIND_ALL_BY_POSICION);
			pst.setString(1, posicion);
			ResultSet rs = pst.executeQuery();
	        LoggerUtil.getInstance().logLectura("Empleados", "Recupera empleados con posicion de "+posicion);
			return toListEmpleados(rs);
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		} finally {
			try {
				if (pst != null) {
					pst.close();
				}
				if (con != null) {
					con.close();
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	public String findHorarioDiario(int id, String fecha) {
		Connection con = null;
		PreparedStatement pst = null;
		try {
			con = db.getConnection();
			pst = con.prepareStatement(FIND_HORARIO_DIARIO);
			pst.setInt(1, id);
			pst.setString(2, fecha);
			ResultSet rs = pst.executeQuery();
	        LoggerUtil.getInstance().logLectura("Horarios", "Recupera horario diario con id "+id);
			return toHorario(rs);
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		} finally {
			try {
				if (pst != null) {
					pst.close();
				}
				if (con != null) {
					con.close();
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	public String findHorarioSemanal(int id, String dia) {
		Connection con = null;
		PreparedStatement pst = null;
		try {
			con = db.getConnection();
			pst = con.prepareStatement(FIND_HORARIO_SEMANAL);
			pst.setInt(1, id);
			pst.setString(2, dia);
			ResultSet rs = pst.executeQuery();
	        LoggerUtil.getInstance().logLectura("Horarios", "Recupera horario semanal con id "+id);
			return toHorario(rs);
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		} finally {
			try {
				if (pst != null) {
					pst.close();
				}
				if (con != null) {
					con.close();
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	private String toHorario(ResultSet rs) throws SQLException {
		if (!rs.next()) {
			return null;
		}
		StringBuilder horario = new StringBuilder();
		horario.append(rs.getString("id"));
		horario.append(";");
		horario.append(rs.getString("h_inicio"));
		horario.append(";");
		horario.append(rs.getString("h_fin"));
		return horario.toString();
	}

	public List<String[]> findInstalacionesDisponiblesJardineros(int jardinero_id, String horaIni, String horaFin) {
		Connection con = null;
		PreparedStatement pst = null;
		try {
			con = db.getConnection();
			pst = con.prepareStatement(FIND_INSTALACIONES_LIBRES);
			
			pst.setString(1, horaIni);
			pst.setString(2, horaFin);
			pst.setString(3, horaIni);
			pst.setString(4, horaFin);
			pst.setString(5, horaIni);
			pst.setString(6, horaFin);
			pst.setString(7, horaIni);
			pst.setString(8, horaFin);
			pst.setInt(9, jardinero_id);
			ResultSet rs = pst.executeQuery();
	        LoggerUtil.getInstance().logLectura("Asignacion_Jardineros", "Recupera instalaciones libres para jardinero con id "+jardinero_id);
			return toInstalacionesList(rs);
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		} finally {
			try {
				if (pst != null) {
					pst.close();
				}
				if (con != null) {
					con.close();
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	private List<String[]> toInstalacionesList(ResultSet rs) throws SQLException {
		List<String[]> inst = new ArrayList<String[]>();
		if (!rs.next()) {
			return inst;
		}
		do {
			String[] instalacion = new String[2];
			instalacion[0] = rs.getInt(1) + "";
			instalacion[1] = rs.getString(2);
			inst.add(instalacion);
		} while (rs.next());
		return inst;
	}

	public boolean addAsignacionJardinero(int jardinero_id, String h_inicio, String h_fin, int instalacion_id) {
		Connection con = null;
		PreparedStatement pst = null;
		try {
			con = db.getConnection();
			pst = con.prepareStatement(INSERT_ASIGNACION_JARDINEROS);
			pst.setInt(1, jardinero_id);
			pst.setString(2, h_inicio);
			pst.setString(3, h_fin);
			pst.setInt(4, instalacion_id);
			pst.executeUpdate();
	        LoggerUtil.getInstance().logEscritura("Asignacion_Jardineros", "Asigna tarea a jardinero con id "+jardinero_id+" en instalación con id "+instalacion_id);
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		} finally {
			try {
				if (pst != null) {
					pst.close();
				}
				if (con != null) {
					con.close();
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return true;

	}

	public void removeHorario(String fecha, int id_empleado) {
		Connection con = null;
		PreparedStatement pst = null;
		try {
			con = db.getConnection();
			pst = con.prepareStatement(DELETE_HORARIO_FECHA);
			pst.setString(1, fecha);
			pst.setInt(2, id_empleado);
			pst.executeUpdate();
	        LoggerUtil.getInstance().logEscritura("Asignacion_Jardineros", "Elimina tarea para jardinero con id "+id_empleado+" en la fecha "+fecha);
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			try {
				if (pst != null) {
					pst.close();
				}
				if (con != null) {
					con.close();
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	public List<String[]> findTareasByJardineroId(int jardinero_id) {
		Connection con = null;
		PreparedStatement pst = null;
		try {
			con = db.getConnection();
			pst = con.prepareStatement(FIND_TAREAS_BY_JARDINERO_ID);
			pst.setInt(1, jardinero_id);
			ResultSet rs = pst.executeQuery();
	        LoggerUtil.getInstance().logLectura("Asignacion_Jardineros", "Recupera tareas para jardinero con id "+jardinero_id);
			return toTareasList(rs);
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		} finally {
			try {
				if (pst != null) {
					pst.close();
				}
				if (con != null) {
					con.close();
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	private List<String[]> toTareasList(ResultSet rs) throws SQLException {
		List<String[]> tareas = new ArrayList<>();
		if (!rs.next()) {
			return tareas;
		}
		do {
			String[] tarea = new String[5];
			tarea[0] = rs.getString(1);
			tarea[1] = rs.getString(2);
			tarea[2] = rs.getString(3);
			tarea[3] = rs.getString(4);
			tarea[4] = rs.getString(5);
			tareas.add(tarea);
		} while (rs.next());
		return tareas;
	}
	
	public List<String[]> getDatosLesionados(List<Integer> ids){
		List<String[]> jugadores = new ArrayList<>();
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement("select dni, nombre, apellido from usuarios where id = ?");
			for (int id: ids) {
				pst.setInt(1, id);
				rs = pst.executeQuery();
				if (rs.next()) {
					String[] jugador = new String[3];
					jugador[0] = rs.getString(1);
					jugador[1] = rs.getString(2);
					jugador[2] = rs.getString(3);
					jugadores.add(jugador);
				}
			}
			LoggerUtil.getInstance().logEscritura("Lesion", "Buscar los datos de los jugadores lesionados");
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
		return jugadores;
	}


	public List<Jugador> getAllPlayers() {
		System.out.println("Mostrar");
	    mostrarTabla();
	    String sentencia = "SELECT u.id, u.dni, u.nombre, u.apellido, u.telefono "
	                       + "FROM Usuarios u "
	                       + "INNER JOIN Empleados e ON e.id = u.id "
	                       + "WHERE e.posicion = 'Jugador';";
	    try (Connection con = db.getConnection(); PreparedStatement pst = con.prepareStatement(sentencia);) {
	        ResultSet rs = pst.executeQuery();
	        List<Jugador> jugadores = new ArrayList<>();
	        while (rs.next()) {
	            int id = rs.getInt(1);
	            String dni = rs.getString(2);
	            String nombre = rs.getString(3);
	            String apellido = rs.getString(4);
	            String telefono = rs.getString(5);

	            Jugador jugador = new Jugador(id, dni, nombre, apellido, telefono);

	            obtenerEstadisticasJugador(jugador, con);

	            jugadores.add(jugador);
	        }
	        LoggerUtil.getInstance().logLectura("Usuarios", "Recupera todos los jugadores con estadísticas.");
	        return jugadores;
	    } catch (SQLException e) {
	        System.out.println("ERROR al acceder a la base de datos");
	        e.printStackTrace();
	    }
	    
	    return null;
	}

	private void obtenerEstadisticasJugador(Jugador jugador, Connection con) throws SQLException {
	    String sentenciaEstadisticas = "SELECT j.minutos, SUM(je.evento = 'Gol') AS goles, "
	                                  + "SUM(je.evento = 'Asistencia') AS asistencias, "
	                                  + "SUM(je.evento = 'Amarilla') AS amarillas, "
	                                  + "SUM(je.evento = 'Roja') AS rojas, "
	                                  + "SUM(je.evento = 'Falta Recibida') AS faltasRecibidas, "
	                                  + "SUM(je.evento = 'Falta Provocada') AS faltasProvocadas "
	                                  + "FROM jugador_estadisticas_partido j "
	                                  + "LEFT JOIN jugador_evento je ON j.id = je.id "
	                                  + "WHERE j.jugador_id = ? "
	                                  + "GROUP BY j.jugador_id;";
	    try (PreparedStatement pstEstadisticas = con.prepareStatement(sentenciaEstadisticas)) {
	        pstEstadisticas.setInt(1, jugador.getId());
	        ResultSet rsEstadisticas = pstEstadisticas.executeQuery();

	        if (rsEstadisticas.next()) {
	            jugador.setMinutos(rsEstadisticas.getInt("minutos"));
	            jugador.setGoles(rsEstadisticas.getInt("goles"));
	            jugador.setAsistencias(rsEstadisticas.getInt("asistencias"));
	            jugador.setAmarillas(rsEstadisticas.getInt("amarillas"));
	            jugador.setRojas(rsEstadisticas.getInt("rojas"));
	            jugador.setFaltasRecibidas(rsEstadisticas.getInt("faltasRecibidas"));
	            jugador.setFaltasProvocadas(rsEstadisticas.getInt("faltasProvocadas"));
	        }
	    }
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

}
