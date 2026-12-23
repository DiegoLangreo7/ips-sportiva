package ips.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import ips.util.Database;
import ips.util.LoggerUtil;

public class GestionUsuarios {
	
	private static final String SQL_INSERT_USER = "insert into usuarios (dni, nombre, apellido) "
			+ " values (?, ?, ?)";
	private static final String SQL_FIND_USER = " select * from usuarios where dni = ?";
	
	private static Database db = new Database();
	
	public int insertarUsuario(String...strings ) {
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_INSERT_USER, 
					PreparedStatement.RETURN_GENERATED_KEYS);
			pst.setString(1, strings[0]);
			pst.setString(2, strings[1]);
			pst.setString(3, strings[2]);
			pst.executeUpdate();
			LoggerUtil.getInstance().logEscritura("Usuarios", "Añade nuevo usuario con dni "+strings[0]);
			ResultSet generatedKeys = pst.getGeneratedKeys();
			if (generatedKeys.next()) {
                return generatedKeys.getInt(1);
            }
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
		return -1;
	}

	public boolean existeUsuario(String dni) {
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_FIND_USER);
			pst.setString(1, dni);
			rs = pst.executeQuery();
			LoggerUtil.getInstance().logLectura("Usuarios", "Recupera usuario con dni "+dni);
			if (rs.next()) {
				return true;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
		return false;
	}

}
