package ips.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import ips.model.Accionista;
import ips.util.Database;
import ips.util.LoggerUtil;

public class GestionAcciones {
	private static final String SQL_FIND_NUMBER_ACCIONES = "select id from acciones "
			+ " WHERE accionista_id = 1 LIMIT ?";	
	private static final String SQL_COUNT_ACCIONES = "Select count(*) from acciones where "
			+ " accionista_id = ?";
	private static final String SQL_UPDATE_ACCIONES_CAMPAÑA = "update acciones set "
			+ " campaña_id = ?, estado = 1 where id = ?";
	
	private static final String SQL_FIND_ACCIONES = "select id from acciones "
			+ " WHERE accionista_id = ?";
	
	private static final String SQL_UPDATE_VENTA_ACCIONES= "update acciones set "
			+ " estado = 1 where id = ?";
	
	private static final String SLQ_FIND_ACCIONES_VENTA = "select id from acciones "
			+ " where estado = 1 and accionista_id = ?";
	
	private static final String SQL_UPDATE_QUITAR_VENTA = "update acciones set "
			+ " estado = 0 where id = ?";
	
	private static final String SQL_FIND_ACCIONES_CAMPAÑA = "select id from acciones "
			+ " WHERE campaña_id = ? and accionista_id is NULL LIMIT ?";
	
	private static final String SQL_COMPRAR_ACCIONES= "update acciones set "
			+ " estado = 0, campaña_id = null, accionista_id = ? where id = ?";
	
	private static final String SQL_ACCIONES_A_COMPRAR = "select id from "
			+ " acciones where estado = 1 and campaña_id is null and accionista_id != ?";
	
	private static final String SQL_INSERT_ACCIONISTA = "insert into accionistas (id) "
			+ " values (?)";
	
	private static final String SQL_FIND_ACCIONISTA = "select Distinct accionista_id from acciones "
			+ " where id = ?";
	
	private static final String SQL_UPDATE_ESTADO = "update accionistas set "
			+ " estado = ? where id = ?";
	
	private static final String SQL_INSERT_ACCIONES = "insert into acciones (campaña_id) values (?)";
	
	private static final String SQL_FIND_ACCIONISTAS = "select distinct id from accionistas";
	
	private static final String SQL_FIND_ACCIONISTA_CAMPO = "select estado from accionistas where id = ?";

	
	 
	private static Database db = new Database();

	public List<Integer> findNumAcciones(int id, int acciones) {
		LoggerUtil.getInstance().logLectura("Acciones", "Id's de acciones a partir del id del accionista");
		
		List<Integer> ids = new ArrayList<>();
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_FIND_NUMBER_ACCIONES);			
			pst.setInt(1, acciones);
			rs = pst.executeQuery();
			while (rs.next()) {
				ids.add(rs.getInt("id"));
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

	public int getNumeroAcciones(int id) {	
		LoggerUtil.getInstance().logLectura("Acciones", "Número de acciones a partir del id del accionista");

		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_COUNT_ACCIONES);			
			pst.setInt(1, id);
			rs = pst.executeQuery();
            return rs.getInt(1);
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
		return 0;
	}

	public void linkCampaña(List<Integer> ids, int campaña_id) {
		LoggerUtil.getInstance().logEscritura("Acciones", "Actualiza la campaña");
		
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_UPDATE_ACCIONES_CAMPAÑA);			
			for (Integer id: ids) {
				pst.setInt(1, campaña_id);
				pst.setInt(2, id);
				pst.executeUpdate();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
	}

	public List<Integer> findAcciones(int id) {
		LoggerUtil.getInstance().logLectura("Acciones", "Id's de acciones a partir del id del accionista");
		
		List<Integer> ids = new ArrayList<>();
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_FIND_ACCIONES);			
			pst.setInt(1, id);
			rs = pst.executeQuery();
			while(rs.next()) {
				ids.add(rs.getInt("id"));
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

	public void ponerEnVenta(List<Integer> ids) {
		LoggerUtil.getInstance().logEscritura("Acciones", "Pone en venta las acciones con dichos id's");
		
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_UPDATE_VENTA_ACCIONES);	
			for (int id: ids) {
				pst.setInt(1, id);
				pst.executeUpdate();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
	}

	public List<Integer> getAccionesVenta(int id) {
		LoggerUtil.getInstance().logLectura("Acciones", "Id's de acciones en venta a partir del id del accionista");
		
		List<Integer> ids = new ArrayList<>();
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SLQ_FIND_ACCIONES_VENTA);	
			pst.setInt(1, id);
			rs = pst.executeQuery();
			while(rs.next()) {
				ids.add(rs.getInt("id"));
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

	public void quitarVenta(List<Integer> ids) {
		LoggerUtil.getInstance().logEscritura("Acciones", "Actualiza acciones. Quita de estar en venta");

		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_UPDATE_QUITAR_VENTA);	
			for (int id: ids) {
				pst.setInt(1, id);
				pst.executeUpdate();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
	}

	public List<Integer> getAccionesAComprarCampaña(int campañaId, int value) {
		LoggerUtil.getInstance().logLectura("Acciones", "Id's de acciones de una campaña a partir del id del accionista");
		
		List<Integer> ids = new ArrayList<>();
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_FIND_ACCIONES_CAMPAÑA);			
			pst.setInt(1, campañaId);
			pst.setInt(2, value);
			rs = pst.executeQuery();
			while (rs.next()) {
				ids.add(rs.getInt("id"));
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

	public void comprarAccionesCampaña(int accionistaId, List<Integer> ids) {
		LoggerUtil.getInstance().logEscritura("Acciones", "Actualiza acciones de campaña. Compra de acciones");
		
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_COMPRAR_ACCIONES);	
			for (int id: ids) {
				pst.setInt(1, accionistaId);
				pst.setInt(2, id);
				pst.executeUpdate();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
	}

	public List<Integer> getAccionesAComprar(int id) {
		LoggerUtil.getInstance().logLectura("Acciones", "Id's de acciones a comprar a partir del id del accionista");
		
		List<Integer> ids = new ArrayList<>();
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_ACCIONES_A_COMPRAR);			
			pst.setInt(1, id);
			rs = pst.executeQuery();
			while (rs.next()) {
				ids.add(rs.getInt("id"));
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

	public void comprarAcciones(List<Integer> ids, int accionistaId) {
		LoggerUtil.getInstance().logLectura("Acciones", "Actualiza al accionista con id "+accionistaId+" y le asocia las acciones que ha comprado");

		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_COMPRAR_ACCIONES);	
			for (int id: ids) {
				pst.setInt(1, accionistaId);
				pst.setInt(2, id);
				pst.executeUpdate();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
	}

	public int insertarAccionista(int id) {
		LoggerUtil.getInstance().logEscritura("Accionistas", "Inserta accionista con id "+ id);

		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_INSERT_ACCIONISTA,
					PreparedStatement.RETURN_GENERATED_KEYS);			
			pst.setInt(1, id);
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
	
	public List<Integer> findAccionistas(List<Integer> accionesId) {
		LoggerUtil.getInstance().logLectura("Accionistas", "Id's de accionistas asociados a dichas acciones");
		
		List<Integer> ids = new ArrayList<>();
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_FIND_ACCIONISTA);
			for (int id: accionesId) {
				pst.setInt(1, id);
				rs = pst.executeQuery();
				if (!ids.contains(rs.getInt(1))) {
					ids.add(rs.getInt(1));
				}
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

	public void actualizarEstadoAccionista(int id, int estado) {
		LoggerUtil.getInstance().logEscritura("Accionistas", "Actualiza el estado del accionista con id "+id);
		
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_UPDATE_ESTADO);
			pst.setInt(1, estado);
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

	public void crearAcciones(int id, int acciones) {
		LoggerUtil.getInstance().logEscritura("Accionistas", "Inserta "+acciones+" en la campaña con id "+id);

		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_INSERT_ACCIONES);
			for (int i = 0; i < acciones; i++){
				pst.setInt(1, id);
				pst.executeUpdate();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
	}

	public List<Integer> getAccionistas() {
		LoggerUtil.getInstance().logLectura("Accionistas", "Id's de todos los accionistas");
		
		List<Integer> ids = new ArrayList<>();
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_FIND_ACCIONISTAS);
			rs = pst.executeQuery();
			while(rs.next()) {
				ids.add(rs.getInt(1));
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

	public Accionista findAccionistas(int id) {
		LoggerUtil.getInstance().logLectura("Accionistas", "Búsqueda de accionista con id "+id);

		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_FIND_ACCIONISTA_CAMPO);
			pst.setInt(1, id);
			rs = pst.executeQuery();
			 
			return new Accionista(id, rs.getInt(1));
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
		return null;
	}
}
