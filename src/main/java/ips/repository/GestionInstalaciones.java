package ips.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import ips.model.InstalacionDeportiva;
import ips.util.Database;
import ips.util.LoggerUtil;

public class GestionInstalaciones {

	private static Database db = new Database();

	/**
	 * Solicita todos los horarios registrados a cada instalación con la finalidad
	 * de mostrarlos al gestor.
	 * 
	 * @return
	 */
	public List<String[]> getHorarios() {
	    List<String[]> result = new ArrayList<>();
	    LocalDate fechaHoy = LocalDate.now();
	    LocalTime horaActual = LocalTime.now();
	    DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
	    String fechaFormateada = fechaHoy.format(dateFormatter);
	    String horaFormateada = horaActual.format(DateTimeFormatter.ofPattern("HH:mm"));

	    String query = "SELECT i.nombre_instalacion, h.h_inicio, h.h_fin, h.fecha, e.nombre "
	            + "FROM Asignacion_Instalacion ai "
	            + "INNER JOIN Instalaciones i ON i.id = ai.instalacion_id "
	            + "INNER JOIN Horarios h ON ai.horario_id = h.id "
	            + "INNER JOIN Equipos e ON ai.equipo_id = e.id_equipo "
	            + "WHERE h.fecha > ? OR (h.fecha = ? AND h.h_inicio >= ?);";

	    try (Connection con = db.getConnection(); 
	         PreparedStatement pst = con.prepareStatement(query)) {
	        
	        // Establecer los parámetros de la consulta
	        pst.setString(1, fechaFormateada);
	        pst.setString(2, fechaFormateada);
	        pst.setString(3, horaFormateada);

	        ResultSet rs = pst.executeQuery();
	        LoggerUtil.getInstance().logLectura("Asignacion_Instalacion", "Solicita todos los horarios registrados a cada instalación");
	        while (rs.next()) {
	            String nombreInstalacion = rs.getString("nombre_instalacion");
	            String hInicio = rs.getString("h_inicio");
	            String hFin = rs.getString("h_fin");
	            String fecha = rs.getString("fecha");
	            String nombreUsuario = rs.getString("nombre");

	            String[] item = new String[5];
	            LocalTime hFinalReserva = LocalTime.parse(hFin, DateTimeFormatter.ofPattern("HH:mm"));
	            LocalTime hFinalReservaMasBloqueo = hFinalReserva.plusHours(1).plusMinutes(30);
	            hFin = hFinalReservaMasBloqueo.format(DateTimeFormatter.ofPattern("HH:mm"));

	            item[0] = hInicio;
	            item[1] = hFin;
	            item[2] = fecha;
	            item[3] = nombreUsuario;
	            item[4] = nombreInstalacion;
	            result.add(item);
	        }
	    } catch (SQLException e) {
	        System.out.println("ERROR al acceder a la base de datos");
	        e.printStackTrace();
	    }
	    
	    return result;
	}


	/**
	 * Solicita los horarios para el día electo, tanto como de la instalación como
	 * forma de facilitar la elección
	 * 
	 * @param date
	 * @param datosInstalaciones
	 * @return
	 */
	public List<String[]> getHorariosSeleccionMixta(String date, String datosInstalaciones) {
		try (Connection con = db.getConnection()) {
			List<String[]> result = new ArrayList<>();
			LocalDate today = LocalDate.now();
			LocalTime now = LocalTime.now();

			String query = "SELECT i.id AS instalacion_id, i.nombre_instalacion, ai.horario_id, "
					+ "h.id AS horario_id, h.h_inicio, h.h_fin, h.fecha, e.nombre " + "FROM Instalaciones i "
					+ "INNER JOIN Asignacion_Instalacion ai ON i.id = ai.instalacion_id "
					+ "INNER JOIN Horarios h ON ai.horario_id = h.id "
					+ "INNER JOIN Equipos e ON ai.equipo_id = e.id_equipo "
					+ "WHERE h.fecha = ? AND i.id = ? AND (h.fecha > ? OR (h.fecha = ? AND h.h_inicio >= ?)) "
					+ "UNION ALL " + "SELECT i.id AS instalacion_id, i.nombre_instalacion, ar.horario_id, "
					+ "h.id AS horario_id, h.h_inicio, h.h_fin, h.fecha, ar.nombre_usuario " + "FROM Instalaciones i "
					+ "INNER JOIN Asignacion_reserva_instalacion ar ON i.id = ar.instalacion_id "
					+ "INNER JOIN Horarios h ON ar.horario_id = h.id "
					+ "WHERE h.fecha = ? AND i.id = ? AND (h.fecha > ? OR (h.fecha = ? AND h.h_inicio >= ?))";

			try (PreparedStatement pst = con.prepareStatement(query)) {
				pst.setString(1, date);
				pst.setString(2, datosInstalaciones);
				pst.setDate(3, java.sql.Date.valueOf(today));
				pst.setString(4, date);
				pst.setString(5, now.format(DateTimeFormatter.ofPattern("HH:mm")));
				pst.setString(6, date);
				pst.setString(7, datosInstalaciones);
				pst.setDate(8, java.sql.Date.valueOf(today));
				pst.setString(9, date);
				pst.setString(10, now.format(DateTimeFormatter.ofPattern("HH:mm")));

				ResultSet rs = pst.executeQuery();
		        LoggerUtil.getInstance().logLectura("Asignacion_Instalacion", "Solicita los horarios para el día "+date);
				while (rs.next()) {
					String nombreInstalacion = rs.getString("nombre_instalacion");
					String hInicio = rs.getString("h_inicio");
					String hFin = rs.getString("h_fin");
					String fecha = rs.getString("fecha");
					String nombreUsuario = rs.getString("nombre");
					String horarioId = rs.getString("horario_id");

					String[] item = new String[6];
					LocalTime hFinalReserva = LocalTime.parse(hFin, DateTimeFormatter.ofPattern("HH:mm"));
					LocalTime hFinalReservaMasBloqueo = hFinalReserva.plusHours(1).plusMinutes(30);
					hFin = hFinalReservaMasBloqueo.format(DateTimeFormatter.ofPattern("HH:mm"));

					item[0] = hInicio;
					item[1] = hFin;
					item[2] = fecha;
					item[3] = nombreUsuario;
					item[4] = nombreInstalacion;
					item[5] = horarioId;
					result.add(item);
				}
			}
			return result;
		} catch (SQLException e) {
			System.out.println("ERROR al acceder a la base de datos");
			e.printStackTrace();
			return new ArrayList<>();
		}
	}

	/**
	 * Solicita los horarios para el día electo como forma de facilitar la elección
	 * 
	 * @param datosInstalaciones
	 * 
	 * @return
	 */
	public List<String[]> getHorariosSeleccionFecha(String date) {
		try (Connection con = db.getConnection()) {
			List<String[]> result = new ArrayList<>();
			LocalDate today = LocalDate.now();
			LocalTime now = LocalTime.now();

			// Consulta SQL que excluye horarios anteriores al día actual o a horas pasadas
			String query = "SELECT i.id AS instalacion_id, i.nombre_instalacion, ai.horario_id, "
					+ "h.id AS horario_id, h.h_inicio, h.h_fin, h.fecha, e.nombre " + "FROM Instalaciones i "
					+ "INNER JOIN Asignacion_Instalacion ai ON i.id = ai.instalacion_id "
					+ "INNER JOIN Horarios h ON ai.horario_id = h.id "
					+ "INNER JOIN Equipos e ON ai.equipo_id = e.id_equipo "
					+ "WHERE h.fecha = ? AND (h.fecha > ? OR (h.fecha = ? AND h.h_inicio >= ?)) " + "UNION ALL "
					+ "SELECT i.id AS instalacion_id, i.nombre_instalacion, ar.horario_id, "
					+ "h.id AS horario_id, h.h_inicio, h.h_fin, h.fecha, ar.nombre_usuario " + "FROM Instalaciones i "
					+ "INNER JOIN Asignacion_reserva_instalacion ar ON i.id = ar.instalacion_id "
					+ "INNER JOIN Horarios h ON ar.horario_id = h.id "
					+ "WHERE h.fecha = ? AND (h.fecha > ? OR (h.fecha = ? AND h.h_inicio >= ?))";

			try (PreparedStatement pst = con.prepareStatement(query)) {
				pst.setString(1, date);
				pst.setDate(2, java.sql.Date.valueOf(today));
				pst.setString(3, date);
				pst.setString(4, now.format(DateTimeFormatter.ofPattern("HH:mm")));
				pst.setString(5, date);
				pst.setDate(6, java.sql.Date.valueOf(today));
				pst.setString(7, date);
				pst.setString(8, now.format(DateTimeFormatter.ofPattern("HH:mm")));

				ResultSet rs = pst.executeQuery();
		        LoggerUtil.getInstance().logLectura("Asignacion_Instalacion", "Solicita todos los horarios registrados a cada instalación  el dia "+date);

				while (rs.next()) {
					String nombreInstalacion = rs.getString("nombre_instalacion");
					String hInicio = rs.getString("h_inicio");
					String hFin = rs.getString("h_fin");
					String fecha = rs.getString("fecha");
					String nombreUsuario = rs.getString("nombre");
					String horarioId = rs.getString("horario_id");

					String[] item = new String[6];
					LocalTime hFinalReserva = LocalTime.parse(hFin, DateTimeFormatter.ofPattern("HH:mm"));
					LocalTime hFinalReservaMasBloqueo = hFinalReserva.plusHours(1).plusMinutes(30);
					hFin = hFinalReservaMasBloqueo.format(DateTimeFormatter.ofPattern("HH:mm"));

					item[0] = hInicio;
					item[1] = hFin;
					item[2] = fecha;
					item[3] = nombreUsuario;
					item[4] = nombreInstalacion;
					item[5] = horarioId;
					result.add(item);
				}
			}
			return result;
		} catch (SQLException e) {
			System.out.println("ERROR al acceder a la base de datos");
			e.printStackTrace();
			return new ArrayList<>();
		}
	}

	/**
	 * Solicita los horarios para la instalación electa como forma de facilitar la
	 * elección
	 * 
	 * @param datosInstalaciones
	 * @return
	 */
	public List<String[]> getHorariosSeleccionCampo(String datosInstalaciones) {
		try (Connection con = db.getConnection()) {
			List<String[]> result = new ArrayList<>();
			LocalDate today = LocalDate.now();
			LocalTime now = LocalTime.now();

			// Consulta SQL que excluye horarios anteriores al día actual o a horas pasadas
			String query = "SELECT i.id AS instalacion_id, i.nombre_instalacion, ai.horario_id, "
					+ "h.id AS horario_id, h.h_inicio, h.h_fin, h.fecha, e.nombre " + "FROM Instalaciones i "
					+ "INNER JOIN Asignacion_Instalacion ai ON i.id = ai.instalacion_id "
					+ "INNER JOIN Horarios h ON ai.horario_id = h.id "
					+ "INNER JOIN Equipos e ON ai.equipo_id = e.id_equipo "
					+ "WHERE i.id = ? AND (h.fecha > ? OR (h.fecha = ? AND h.h_inicio >= ?)) " + "UNION ALL "
					+ "SELECT i.id AS instalacion_id, i.nombre_instalacion, ar.horario_id, "
					+ "h.id AS horario_id, h.h_inicio, h.h_fin, h.fecha, ar.nombre_usuario " + "FROM Instalaciones i "
					+ "INNER JOIN Asignacion_reserva_instalacion ar ON i.id = ar.instalacion_id "
					+ "INNER JOIN Horarios h ON ar.horario_id = h.id "
					+ "WHERE i.id = ? AND (h.fecha > ? OR (h.fecha = ? AND h.h_inicio >= ?))";

			try (PreparedStatement pst = con.prepareStatement(query)) {
				pst.setString(1, datosInstalaciones);
				pst.setDate(2, java.sql.Date.valueOf(today));
				pst.setString(3, today.toString());
				pst.setString(4, now.format(DateTimeFormatter.ofPattern("HH:mm")));
				pst.setString(5, datosInstalaciones);
				pst.setDate(6, java.sql.Date.valueOf(today));
				pst.setString(7, today.toString());
				pst.setString(8, now.format(DateTimeFormatter.ofPattern("HH:mm")));

				ResultSet rs = pst.executeQuery();
		        LoggerUtil.getInstance().logLectura("Asignacion_Instalacion", "Solicita todos los horarios registrados de una instalación en concreto");
				while (rs.next()) {
					String nombreInstalacion = rs.getString("nombre_instalacion");
					String hInicio = rs.getString("h_inicio");
					String hFin = rs.getString("h_fin");
					String fecha = rs.getString("fecha");
					String nombreUsuario = rs.getString("nombre");
					String horarioId = rs.getString("horario_id");

					String[] item = new String[6];
					LocalTime hFinalReserva = LocalTime.parse(hFin, DateTimeFormatter.ofPattern("HH:mm"));
					LocalTime hFinalReservaMasBloqueo = hFinalReserva.plusHours(1).plusMinutes(30);
					hFin = hFinalReservaMasBloqueo.format(DateTimeFormatter.ofPattern("HH:mm"));

					item[0] = hInicio;
					item[1] = hFin;
					item[2] = fecha;
					item[3] = nombreUsuario;
					item[4] = nombreInstalacion;
					item[5] = horarioId;
					result.add(item);
				}
			}
			return result;
		} catch (SQLException e) {
			System.out.println("ERROR al acceder a la base de datos");
			e.printStackTrace();
			return new ArrayList<>();
		}
	}

	/**
	 * Obtiene una lista de las instalaciones desde la base de datos.
	 * 
	 * @return List<String> con la representación en cadena de cada objeto
	 *         Instalacion.
	 */
	public List<String> getInstalaciones() {
		List<String> result = new ArrayList<>();

		try (Connection con = db.getConnection(); Statement st = con.createStatement()) {
			ResultSet rs = st.executeQuery("SELECT i.id AS instalacion_id, i.nombre_instalacion FROM Instalaciones i;");
	        LoggerUtil.getInstance().logLectura("Asignacion_Instalacion", "Recupera todas las instalaciones");
			while (rs.next()) {
				int instalacionId = rs.getInt(1);
				String nombreInstalacion = rs.getString(2);

				InstalacionDeportiva instalacion = new InstalacionDeportiva(instalacionId, nombreInstalacion);
				result.add(instalacion.toString());
			}
			rs.close();
		} catch (SQLException e) {
			System.out.println("ERROR al acceder a la base de datos");
			e.printStackTrace();
		}

		return result;
	}

	/**
	 * Obtiene una lista de las instalaciones desde la base de datos.
	 * 
	 * @return List<String> con la representación en cadena de cada objeto
	 *         Instalacion.
	 */
	public List<String[]> getInstalacionesArray() {
		List<String[]> result = new ArrayList<>();

		try (Connection con = db.getConnection(); Statement st = con.createStatement()) {
			ResultSet rs = st.executeQuery("SELECT i.id AS instalacion_id, i.nombre_instalacion FROM Instalaciones i;");
	        LoggerUtil.getInstance().logLectura("Asignacion_Instalacion", "Recupera todas las instalaciones");

			while (rs.next()) {
				int instalacionId = rs.getInt(1);
				String nombreInstalacion = rs.getString(2);

				InstalacionDeportiva instalacion = new InstalacionDeportiva(instalacionId, nombreInstalacion);
				String[] item = new String[2];
				item[0] = instalacion.getId_instalacion() + "";
				item[1] = instalacion.getNombre_instalacion();
				result.add(item);
			}
			rs.close();
		} catch (SQLException e) {
			System.out.println("ERROR al acceder a la base de datos");
			e.printStackTrace();
		}

		return result;
	}

	/**
	 * Registra la reserva en la tabla de reservas y introduce los datos en el
	 * horario
	 * 
	 * @param instalacionId
	 * @param nombreUsuario
	 * @param tarjeta
	 * @param hInicio
	 * @param hFin
	 * @param fecha
	 * @return
	 */
	public boolean insertReservaYHorario(int instalacionId, String nombreUsuario, int tarjeta, String hInicio,
			String hFin, String fecha) {
		String insertReservaSql = "INSERT INTO Asignacion_reserva_instalacion (instalacion_id, horario_id, nombre_usuario, tarjeta) VALUES (?, ?, ?, ?)";
		String insertHorarioSql = "INSERT INTO Horarios (h_inicio, h_fin, fecha)  VALUES (?, ?, ?)";

		try (Connection con = db.getConnection()) {
			con.setAutoCommit(false);

			int horarioId;
			try (PreparedStatement pstmt = con.prepareStatement(insertHorarioSql, Statement.RETURN_GENERATED_KEYS)) {
				pstmt.setString(1, hInicio);
				pstmt.setString(2, hFin);
				pstmt.setString(3, fecha);

				int filasAfectadasHorario = pstmt.executeUpdate();
				LoggerUtil.getInstance().logEscritura("Horarios", "Inserta horario con hora de inicio "+hInicio+", hora de fin "+hFin+" y fecha "+fecha);
				if (filasAfectadasHorario > 0) {
					try (ResultSet rs = pstmt.getGeneratedKeys()) {
						if (rs.next()) {
							horarioId = rs.getInt(1);
						} else {
							throw new SQLException("No se pudo obtener el horario_id generado.");
						}
					}
				} else {
					throw new SQLException("No se pudo insertar el horario.");
				}
			}

			try (PreparedStatement pst = con.prepareStatement(insertReservaSql)) {
				pst.setInt(1, instalacionId);
				pst.setInt(2, horarioId);
				pst.setString(3, nombreUsuario);
				pst.setInt(4, tarjeta);

				int filasAfectadasReserva = pst.executeUpdate();
				LoggerUtil.getInstance().logEscritura("Asignacion_reserva_instalacion","Registra el horario con id "+horarioId+" a la instalacion con id "+instalacionId+" y al usuario "+nombreUsuario);
				if (filasAfectadasReserva > 0) {
					con.commit();
					return true;
				} else {
					throw new SQLException("No se pudo insertar la reserva.");
				}
			}
		} catch (SQLException e) {
			System.out.println("ERROR al insertar los datos");
			e.printStackTrace();
			return false;
		}
	}

	/**
	 * Comprueba que la fecha de reserva este libre
	 * 
	 * @param date
	 * @param horaIni
	 * @param minIni
	 * @param horaFin
	 * @param minFin
	 * @param id_instalacion
	 * @return
	 */
	public boolean comprobarFecha(String date, int horaIni, int minIni, int horaFin, int minFin,
			String id_instalacion) {
		String horaInicio = String.format("%02d:%02d", horaIni, minIni);
		String horaFinal = String.format("%02d:%02d", horaFin, minFin);

		int totalMinutosIni = horaIni * 60 + minIni - 90;
		int nuevaHoraIni = totalMinutosIni / 60;
		int nuevaMinsIni = totalMinutosIni % 60;

		if (nuevaHoraIni < 8) {
			nuevaHoraIni = 8;
			nuevaMinsIni = 0;
		}

		String horaLimite = String.format("%02d:%02d", nuevaHoraIni, nuevaMinsIni);

		String query = "SELECT COUNT(*) FROM Horarios h " + "JOIN Asignacion_Instalacion ai ON h.id = ai.horario_id "
				+ "WHERE h.fecha = ? AND ai.instalacion_id = ? AND " + "(h.h_inicio < ? AND h.h_fin > ?) "
				+ "UNION ALL " + "SELECT COUNT(*) FROM Horarios h "
				+ "JOIN Asignacion_reserva_instalacion ar ON h.id = ar.horario_id "
				+ "WHERE h.fecha = ? AND ar.instalacion_id = ? AND " + "(h.h_inicio < ? AND h.h_fin > ?)";

		try (Connection conn = db.getConnection(); PreparedStatement stmt = conn.prepareStatement(query)) {

			stmt.setString(1, date);
			stmt.setString(2, id_instalacion);
			stmt.setString(3, horaFinal);
			stmt.setString(4, horaLimite);
			stmt.setString(5, date);
			stmt.setString(6, id_instalacion);
			stmt.setString(7, horaFinal);
			stmt.setString(8, horaInicio);

			ResultSet rs = stmt.executeQuery();
			LoggerUtil.getInstance().logEscritura("Horarios", "Recupera los horarios disponibles para la reserva "+id_instalacion);
			int totalConflictos = 0;

			while (rs.next()) {
				totalConflictos += rs.getInt(1); // Sumar el conteo de ambas consultas
			}

			return totalConflictos == 0;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

}
