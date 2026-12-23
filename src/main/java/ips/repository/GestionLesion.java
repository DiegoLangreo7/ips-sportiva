package ips.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ips.util.Database;
import ips.util.LoggerUtil;

public class GestionLesion {
	private static final String SQL_INSERT_LESION = 
			"insert into lesion (jugador_id, lugar, tipo, tiempo, fecha) "
			+ " values (?, ?, ?, ?, ?)";
	
	private static final String SQL_GET_LESIONADOS = 
			"select jugador_id from lesion";
	
	private static final String SQL_INSERT_EVOLUCION = 
			"insert into lesion_evolucion (lesion_id, estado, explicacion, fecha, tiempo) values (?, ?, ?, ?, ?)";
	
	private static Database db = new Database();

	
	public void insertLesion(int jugador_id, String lugar, String tipo, int tiempo) {

		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_INSERT_LESION);
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		    String formattedDate = formatter.format(java.sql.Date.valueOf(LocalDate.now()));
			pst.setInt(1,jugador_id);
			pst.setString(2, lugar);
			pst.setString(3, tipo);
			pst.setInt(4, tiempo);
			pst.setString(5, formattedDate);
			pst.executeUpdate();
			LoggerUtil.getInstance().logEscritura("Lesion", "Añade la lesion de tipo "+tipo+" al jugador con id "+jugador_id);
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
	}
	
	public List<Integer> getLesionados() {
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		List<Integer> ids = new ArrayList<Integer>();
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_GET_LESIONADOS);
			rs = pst.executeQuery();
			LoggerUtil.getInstance().logLectura("Lesion", "Buscar los lesionados");
			while(rs.next()) {
				ids.add(rs.getInt(1));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
		return ids;
	}

	public String[] getInfoLesionado(int jugador_id) {
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		String[] lesionado = new String[6];
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement("select id, fecha, lugar, tiempo, tipo from lesion where jugador_id = ?");
			pst.setInt(1,jugador_id);
			rs = pst.executeQuery();
			if (rs.next()) {
				lesionado[0] = String.valueOf(rs.getInt(1));
				lesionado[1] = rs.getString(2);
				lesionado[2] = rs.getString(3);
				lesionado[3] = "Inicial";
				lesionado[4] = String.valueOf(rs.getInt(4)) + " semanas";
				lesionado[5] = rs.getString(5);
			}
			LoggerUtil.getInstance().logLectura("Lesion", "Obtener la información de las lesiones del jugador: "+jugador_id);
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
		return lesionado;
	}

	public List<String[]> getEvolucion(int lesion_id) {
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		List<String[]> evolucion = new ArrayList<String[]>();
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement("select fecha, estado, tiempo, explicacion from lesion_evolucion where lesion_id = ? order by fecha ASC");
			pst.setInt(1,lesion_id);
			rs = pst.executeQuery();
			while (rs.next()) {
				String[] lesionado = new String[4];
				lesionado[0] = rs.getString(1);
				lesionado[1] = rs.getString(2);
				lesionado[2] = String.valueOf(rs.getInt(3)  + " semanas");
				lesionado[3] = rs.getString(4);
				evolucion.add(lesionado);
			}
			LoggerUtil.getInstance().logLectura("Lesion", "Obtener la información de la evolución de una lesión: "+lesion_id);
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
		return evolucion;
	}

	public void insertarEvolucion(int jugador_id, int tiempo, String fecha, String explicacion, String tipo) {
		Connection con = null;
		PreparedStatement pst = null;
		PreparedStatement pst2 = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement("select id from lesion where jugador_id = ?");
			pst.setInt(1,jugador_id);
			rs = pst.executeQuery();
			if (rs.next()) {
				int lesion_id = rs.getInt(1);
				pst2 = con.prepareStatement(SQL_INSERT_EVOLUCION);
				pst2.setInt(1, lesion_id);
				pst2.setString(2, tipo);
				pst2.setString(3, explicacion);
				pst2.setString(4, fecha);
				pst2.setInt(5, tiempo);
				pst2.executeUpdate();
			}
			LoggerUtil.getInstance().logEscritura("Lesion", "Insertar la evolución de una lesión del jugador: "+jugador_id);
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (pst2 != null) {try{pst2.close(); }catch (Exception e) {}}
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
	}

	public void removeLesion(int jugador_id) {
		Connection con = null;
		PreparedStatement pst = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement("delete from lesion where jugador_id = ?");
			pst.setInt(1,jugador_id);
			pst.executeUpdate();
			LoggerUtil.getInstance().logEscritura("Lesion", "Insertar la evolución de una lesión del jugador: "+jugador_id);
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
	}
}
