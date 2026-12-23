package ips.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import ips.util.Database;
import ips.util.LoggerUtil;

public class GestionEntrenamientos {

	private static Database db = new Database();
	
	private static final String SQL_GET_ENTRENAMIENTO = 
			"select *"
			+ " from Asignacion_entrenamiento a"
			+ " where a.horario_id in (select id from horarios h where h.fecha <= ?1)";
	
	private static final String SQL_GET_HORARIO = 
			"select fecha, h_inicio, h_fin"
			+ " from horarios"
			+ " where id = ?";
	
	private static final String SQL_GET_INSTALACION = 
			"select nombre_instalacion"
			+ " from instalaciones a"
			+ " where id = ?";
			

	/**
	 * Dado una fecha, hora de inicio y hora de fin. Busca las instalaciones que no
	 * tengan compromiso en esa instancia de tiempo con la finalidad de mostrar al
	 * gerente únicamente las instalaciones disponibles para asignar un
	 * entrenamiento.
	 * 
	 * @param datosDelDia La fecha en formato "YYYY-MM-DD".
	 * @param horaIni     La hora de inicio en formato 24h.
	 * @param minIni      Los minutos de inicio.
	 * @param horaFin     La hora de fin en formato 24h.
	 * @param minFin      Los minutos de fin.
	 * @return Una lista de instalaciones disponibles.
	 */
	public List<String[]> getInstalacionesParaHorario(String fecha, int horaIni, int minIni, int horaFin, int minFin) {
		List<String[]> result = new ArrayList<>();

		String horaInicio = String.format("%02d:%02d", horaIni, minIni);
		String horaFinal = String.format("%02d:%02d", horaFin, minFin);

		String query = "SELECT id, nombre_instalacion FROM Instalaciones WHERE id NOT IN "
				+ "(SELECT ai.instalacion_id FROM Horarios h "
				+ "JOIN Asignacion_Instalacion ai ON h.id = ai.horario_id "
				+ "WHERE h.fecha = ? AND (h.h_inicio < ? AND h.h_fin > ?) " + "UNION ALL "
				+ "SELECT ar.instalacion_id FROM Horarios h "
				+ "JOIN Asignacion_reserva_instalacion ar ON h.id = ar.horario_id "
				+ "WHERE h.fecha = ? AND (h.h_inicio < ? AND h.h_fin > ?))";

		try (Connection conn = db.getConnection(); PreparedStatement stmt = conn.prepareStatement(query)) {
			stmt.setString(1, fecha);
			stmt.setString(2, horaFinal);

			stmt.setString(3, horaInicio);

			stmt.setString(4, fecha);

			stmt.setString(5, horaFinal);

			stmt.setString(6, horaInicio);

			ResultSet rs = stmt.executeQuery();
			
       		LoggerUtil.getInstance().logLectura("Instalaciones", "Recupera instalaciones para un horario en concreto");

			while (rs.next()) {
				String[] item = new String[2];
				item[0] = String.valueOf(rs.getInt("id"));
				item[1] = rs.getString("nombre_instalacion");
				result.add(item);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return result;
	}

	/**
	 * Registra en la base de datos el nuevo entrenamiento creado.
	 * 
	 * @param id_equipo
	 * @param id_instalacion
	 * @param fecha_entrenamiento
	 * @param horaInicio
	 * @param horaFinal
	 */
	public boolean registrarEntrenamiento(int id_equipo, int id_instalacion, String fecha_entrenamiento,
			String horaInicio, String horaFinal) {
		String asignaInstalacion = "INSERT INTO Asignacion_Instalacion (instalacion_id, horario_id, equipo_id) VALUES (?, ?, ?)";
		String asignaHorario = "INSERT INTO Horarios (h_inicio, h_fin, fecha) VALUES (?, ?, ?)";
		String deleteFranjas = "DELETE FROM Entrevistas "
                + "WHERE empleado_id IN (SELECT ej.id_jugador FROM Es_Jugador ej WHERE ej.id_equipo = ?) "
                + "AND horario_id IN (SELECT h.id FROM Horarios h WHERE h.fecha = ? "
                + "AND ((h.h_inicio < ? AND h.h_fin > ?) OR (h.h_inicio >= ? AND h.h_inicio < ?)))";


		try (Connection con = db.getConnection()) {
			con.setAutoCommit(false);

			try (PreparedStatement pstDelete = con.prepareStatement(deleteFranjas)) {
				pstDelete.setInt(1, id_equipo);
				pstDelete.setString(2, fecha_entrenamiento);
				pstDelete.setString(3, horaFinal); 
													
				pstDelete.setString(4, horaInicio); 
				pstDelete.setString(5, horaInicio); 
				pstDelete.setString(6, horaFinal);

				pstDelete.executeUpdate();
	       		LoggerUtil.getInstance().logEscritura("Entrevistas", "Elimina las entrevistas que coinciden con entrenamiento");

			}

			int horarioId;
			try (PreparedStatement pstHorarios = con.prepareStatement(asignaHorario, Statement.RETURN_GENERATED_KEYS)) {
				pstHorarios.setString(1, horaInicio);
				pstHorarios.setString(2, horaFinal);
				pstHorarios.setString(3, fecha_entrenamiento);

				int filasAfectadasHorario = pstHorarios.executeUpdate();
				if (filasAfectadasHorario > 0) {
					try (ResultSet rs = pstHorarios.getGeneratedKeys()) {
						if (rs.next()) {
				       		LoggerUtil.getInstance().logEscritura("Horarios", "Añade nuevo horario a la tabla con hora de inicio "+horaInicio+", hora de fin "+horaFinal+" y fecha "+fecha_entrenamiento);
							horarioId = rs.getInt(1);
						} else {
							throw new SQLException("No se pudo obtener el horario_id generado.");
						}
					}
				} else {
					throw new SQLException("No se pudo insertar el horario.");
				}
			}

			try (PreparedStatement pst = con.prepareStatement(asignaInstalacion)) {
				pst.setInt(1, id_instalacion);
				pst.setInt(2, horarioId);
				pst.setInt(3, id_equipo);
				
				int filasAfectadasReserva = pst.executeUpdate();
				if (filasAfectadasReserva > 0) {
		       		LoggerUtil.getInstance().logEscritura("Asignacion_Instalaciones", "Asigna instalacion con id "+id_instalacion+" al equipo con id "+id_equipo+" en el horario con id "+horarioId);
					con.commit();
					return true;
				} else {
					throw new SQLException("No se pudo insertar la asignación de instalación al equipo.");
				}
			}
		} catch (SQLException e) {
			System.out.println("ERROR al insertar los datos");
			e.printStackTrace();
			return false;
		}
	}

	public List<String[]> getEntrenamientos() {
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		List<String[]> ids = new ArrayList<String[]>();
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_GET_ENTRENAMIENTO);	
			DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd");
			String fecha = LocalDate.now().format(dateFormat);
			pst.setString(1, fecha);
			rs = pst.executeQuery();
       		LoggerUtil.getInstance().logLectura("Asignacion_Entrenamientos", "Recupera todos los entrenamientos anteriores a "+fecha);

			while(rs.next()) {
				String[] array = new String[3];
				array[0] = String.valueOf(rs.getInt(1));
				array[1] = String.valueOf(rs.getInt(2));
				array[2] = String.valueOf(rs.getInt(3));
				ids.add(array);
			}
			return ids;
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
		return ids;
	}

	public List<String> getHorario(String id) {
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		List<String> fechaYhora = new ArrayList<String>();
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_GET_HORARIO);	
			pst.setString(1, id);
			rs = pst.executeQuery();
			if (rs.next()) {
				fechaYhora.add(rs.getString(1));
				String cadena = rs.getString(2) + " - " + rs.getString(3);
				fechaYhora.add(cadena);
			}
       		LoggerUtil.getInstance().logLectura("Horarios", "Recupera horario con id "+id);
			return fechaYhora;
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
		return fechaYhora;
	}

	public String getInstalacion(String id) {
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_GET_INSTALACION);	
			pst.setString(1, id);
			rs = pst.executeQuery();
       		LoggerUtil.getInstance().logLectura("Instalaciones", "Recupera instalación con id "+id);
			if (rs.next()) {
				return rs.getString(1);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
		return "";
	}

}
