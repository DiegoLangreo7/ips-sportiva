package ips.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import ips.model.Merchandising;
import ips.model.Merchandising.TipoProducto;
import ips.util.Database;
import ips.util.LoggerUtil;

public class GestionMerchandising {
	private static Database db = new Database();
	private static final String SQL_SELECT = "Select * from Merchandising";
	private static final String SQL_INSERT_VENTAS_MERCH = "INSERT INTO "
			+ "VentasMerchandising (factura_id, merch_id, cantidad) VALUES (?, ?, ?)";
	private static final String SQL_FIND_BY_TIPO = "Select * from merchandising"
			+ " where tipo == ?";
	
	public List<Merchandising> getMerchandising() {
		List<Merchandising> productos = new ArrayList<>();
		try(Connection con = DriverManager.getConnection(db.getUrl());
				Statement st = con.createStatement();
				ResultSet rs = st.executeQuery(SQL_SELECT);){
			LoggerUtil.getInstance().logLectura("Merchandising", "Recupera todo el merchandising");
			while(rs.next()) {
				 int id = rs.getInt("id");
		         String nombre = rs.getString("nombre");
		         double precio = rs.getDouble("precio");
		         TipoProducto tipo = TipoProducto.valueOf(rs.getString("tipo").toUpperCase());
		         productos.add(new Merchandising(id, nombre, tipo, precio));    
			}
			return productos;
		} catch (SQLException e) {
			e.printStackTrace();
		} 
		return productos;
	}

	

	public void insertVentasMerch(Map<Integer, Integer> ventas, int id_factura) {
		try (Connection con = DriverManager.getConnection(db.getUrl());
				PreparedStatement pst = con.prepareStatement(SQL_INSERT_VENTAS_MERCH);){
            
            for(int id_merch: ventas.keySet()) {
            	pst.setInt(1, id_factura);
            	pst.setInt(2, id_merch);
            	pst.setInt(3, ventas.get(id_merch));
            	pst.executeUpdate();
    			LoggerUtil.getInstance().logEscritura("Merchandising", "Inserta "+ventas.size()+" ventas a la factura con id "+id_factura);

            }
          
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}



	public List<Merchandising> getMerchandisingFiltro(TipoProducto filtro) {
		Connection con = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
        List<Merchandising> productos = new ArrayList<Merchandising>();
		try {
			con = DriverManager.getConnection(db.getUrl());
			pst = con.prepareStatement(SQL_FIND_BY_TIPO);
			pst.setString(1, filtro.toString());
	        rs = pst.executeQuery();
			LoggerUtil.getInstance().logLectura("Merchandising", "Recupera todo el merchandising de tipo "+filtro.name());
	        while(rs.next()) {
	        	int id = rs.getInt("id");
		         String nombre = rs.getString("nombre");
		         double precio = rs.getDouble("precio");
		         TipoProducto tipo = TipoProducto.valueOf(rs.getString("tipo").toUpperCase());
		         productos.add(new Merchandising(id, nombre, tipo, precio));  
            }
            return productos;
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
