package ips.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import ips.model.Campaña;
import ips.util.Database;
import ips.util.LoggerUtil;

public class GestionCampañas {
	private static final String SQL_INSERT_CAMPAÑAS = "INSERT INTO Campañas "
			+ "(acciones_totales, acciones_disponibles, fase_actual, estado) VALUES (?, ?, ?, ?)";
	
	private static final String SQL_TERMINAR_CAMPAÑA = "update campañas set "
			+ " estado = 0 where id = ?";
	
	private static final String SQL_EXISTE_CAMPAÑA = "select * from campañas "
			+ " where estado = 1";
	
	private static final String SQL_FIND_PRECAMPAÑAS = "select id from precampañas"
			+ " where campaña_id = ? and accionista_id = ?";
	
	private static final String SQL_RESTAR_ACCIONES = "update campañas set "
			+ "acciones_disponibles = ? where id = ?";
	
	private static final String SQL_RESTAR_ACCIONES_PRECAMPAÑA = "update precampañas set "
			+ "acciones_restantes = acciones_restantes - ? where id = ?";
	
	private static final String SQL_UPDATE_FASE = "update campañas set "
			+ " fase_actual = ? where id = ?";
	
	private static final String SQL_INSERT_PRECAMPAÑAS = "insert into precampañas "
			+ "(campaña_id, accionista_id, acciones_restantes) values (?, ?, ?) ";
	
	private static final String SQL_GET_PRECAMPAÑA_ACCIONES = "select acciones_restantes"
			+ " from precampañas where campaña_id = ? and accionista_id = ?";
	
	private static Database db = new Database();
	
	public int insertCampaña(int fase, int acciones) {
		LoggerUtil.getInstance().logEscritura("Campañas", "Inserta nueva campaña con fase "+fase+" y "+acciones+" acciones");
		
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_INSERT_CAMPAÑAS, 
					PreparedStatement.RETURN_GENERATED_KEYS);			
			pst.setInt(1, acciones);
			pst.setInt(2, acciones);
			pst.setInt(3, fase);
			pst.setInt(4, 1);
			pst.executeUpdate();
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

	public void terminarCamapaña(int id) {
		LoggerUtil.getInstance().logEscritura("Campañas", "Termina campaña con id "+id);
		
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_TERMINAR_CAMPAÑA);			
			pst.setInt(1, id);
			pst.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
	}

	public Campaña existeCampaña() {
		LoggerUtil.getInstance().logLectura("Campañas", "Comprueba si existe campaña con estado 1");
		
		Connection con = null;
		Statement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.createStatement();
			rs = pst.executeQuery(SQL_EXISTE_CAMPAÑA);
			if (rs.next()) {
				return new Campaña(rs.getInt("id"), rs.getInt("acciones_totales"), 
						rs.getInt("acciones_disponibles"), rs.getInt("fase_actual"));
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

	public int findPrecampaña(int campañaId, int accionistaId) {
		LoggerUtil.getInstance().logEscritura("Precampañas", "Precampaña con id "+campañaId+" y con accionista_id "+accionistaId);
		
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_FIND_PRECAMPAÑAS);			
			pst.setInt(1, campañaId);
			pst.setInt(2, accionistaId);
			rs = pst.executeQuery();
			if (rs.next()) {
                return rs.getInt(1);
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

	public void restarAcciones(int accionesDisponibles, int id) {
		LoggerUtil.getInstance().logEscritura("Campañas", "Actualiza acciones de la campaña con id "+id+"a "+accionesDisponibles+" acciones disponibles");
		
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_RESTAR_ACCIONES);			
			pst.setInt(1, accionesDisponibles);
			pst.setInt(2, id);
			pst.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
	}

	public void restarAccionesPrecampaña(int id, int total) {
		LoggerUtil.getInstance().logEscritura("Precampañas", "Actualiza acciones de la precampaña con id "+id+"a restándole "+total+" acciones a las acciones restantes");
		
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_RESTAR_ACCIONES_PRECAMPAÑA);			
			pst.setInt(1, total);
			pst.setInt(2, id);
			pst.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
	}

	public void updateFase(int id, int fase) {
		LoggerUtil.getInstance().logEscritura("Campañas", "Actualiza la fase de la campaña con id "+id+" a la fase "+fase);

		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_UPDATE_FASE);			
			pst.setInt(1, fase);
			pst.setInt(2, id);
			pst.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
	}

	public int existePreCampaña(int campañaId, int accionistaId) {
		LoggerUtil.getInstance().logLectura("Precampañas", "Comprueba si existe la campaña con id "+campañaId+" y con accionistaId "+accionistaId);
		
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_FIND_PRECAMPAÑAS);			
			pst.setInt(1, accionistaId);
			rs = pst.executeQuery();
			if (rs.next()) {
                return rs.getInt(1);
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

	public void crearPrecampaña(int campaña_id, List<Integer> accionistas_id, List<Integer> total_acciones) {
		
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_INSERT_PRECAMPAÑAS);	
			for (int i = 0; i < accionistas_id.size(); i++) {
				pst.setInt(1, campaña_id);
				pst.setInt(2, accionistas_id.get(i));
				pst.setInt(1, total_acciones.get(i));
				pst.executeUpdate();
				LoggerUtil.getInstance().logEscritura("Precampaña", "Crea precampaña con campaña_id "+campaña_id+", accionista_id "+accionistas_id.get(i)+" y total_acciones "+total_acciones.get(i));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
		 
	}

	public int getPrecampañasAcciones(int campaña_id, int accionistaId) {
		LoggerUtil.getInstance().logLectura("Precampañas", "Precampaña con campaña_id "+campaña_id+" y accionistaId "+ accionistaId);
		
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_GET_PRECAMPAÑA_ACCIONES);			
			pst.setInt(1, campaña_id);
			pst.setInt(2, accionistaId);
			rs = pst.executeQuery();
			if (rs.next()) {
                return rs.getInt(1);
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

}
