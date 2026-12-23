package ips.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import ips.model.Factura;
import ips.model.Factura.Concepto;
import ips.util.Database;
import ips.util.LoggerUtil;

public class GestionVentas {
	private static final String SQL_INSERT_FACTURAS = "INSERT INTO Facturas "
			+ "(importe, fecha_venta, concepto) VALUES (?, ?, ?)";
	private static final String SQL_FINDALL = "select * from facturas";
	private static final String SQL_FIND_BY_DATES = "SELECT * "
			+ " FROM facturas "
			+ " WHERE fecha_venta BETWEEN ? AND ?";
	private static final String SQL_FIND_MERCH_IDS = "Select merch_id, cantidad from VentasMerchandising"
			+ " where factura_id = ?";
	private static final String SQL_FIND_MERCH_BY_ID = "Select nombre, precio from Merchandising"
			+ " where id = ?";
	private static Database db = new Database();
	
	public int insertFactura(double precioTotal, String fechaFormateada, String concepto) {
		Connection con = null;
		PreparedStatement pstFactura = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pstFactura = con.prepareStatement(
            		SQL_INSERT_FACTURAS, PreparedStatement.RETURN_GENERATED_KEYS);			
			pstFactura.setDouble(1, precioTotal);
			pstFactura.setString(2, fechaFormateada);
			pstFactura.setString(3, concepto);
			pstFactura.executeUpdate(); 
			LoggerUtil.getInstance().logEscritura("Facturas", "Inserta nueva factura con concepto "+concepto);
	        ResultSet generatedKeys = pstFactura.getGeneratedKeys();
            if (generatedKeys.next()) {
                return generatedKeys.getInt(1);
            }
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pstFactura != null) {try{pstFactura.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
		return -1;
	}
	
	public List<Factura> getFacturas() {
		try (Connection con = DriverManager.getConnection(db.getUrl());
	            PreparedStatement pstmtFactura = con.prepareStatement(SQL_FINDALL);
	            ResultSet rs = pstmtFactura.executeQuery();){
			LoggerUtil.getInstance().logLectura("Facturas", "Recupera todas las facturas");
            List<Factura> facturas = new ArrayList<Factura>();
            while(rs.next()) {
            	int id = rs.getInt("id");
		        double importe = rs.getDouble("importe");                
		        Concepto concepto = Concepto.valueOf(rs.getString("concepto").toUpperCase());
		        facturas.add(new Factura(id, importe, convertirFecha(rs.getString("fecha_venta")), concepto));
            }
            return facturas;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	public List<Factura> getFacturas(String fechaIncio, String fechaFin) {
		Connection con = null;
		PreparedStatement pstFactura = null;
		ResultSet rs = null;
		try {
			con = DriverManager.getConnection(db.getUrl());
			pstFactura = con.prepareStatement(SQL_FIND_BY_DATES);
			pstFactura.setString(1, fechaIncio);
			pstFactura.setString(2, fechaFin);
	        List<Factura> facturas = new ArrayList<Factura>();
	        rs = pstFactura.executeQuery();
			LoggerUtil.getInstance().logLectura("Facturas", "Recupera todas las facturas entre "+fechaIncio+" y "+fechaFin);

	        while(rs.next()) {
            	int id = rs.getInt("id");
		        double importe = rs.getDouble("importe");
		        Concepto concepto = Concepto.valueOf(rs.getString("concepto").toUpperCase());
		        facturas.add(new Factura(id, importe, convertirFecha(rs.getString("fecha_venta")), concepto));
            }
            return facturas;
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pstFactura != null) {try{pstFactura.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
		
		return null;
	}

	public List<Object[]> getVentasMerch(int id) {
		Connection con = null;
		PreparedStatement pstFactura = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		List<Object[]> facturas = new ArrayList<Object[]>();
		try {
			con = DriverManager.getConnection(db.getUrl());
			pstFactura = con.prepareStatement(SQL_FIND_MERCH_IDS);
			pstFactura.setString(1, String.valueOf(id));
	        rs = pstFactura.executeQuery();
			LoggerUtil.getInstance().logLectura("VentasMerchandising", "Recupera todas las ventas de la factura con id "+id);

	        while(rs.next()) {
            	int merch_id = rs.getInt(1);
            	int unidades = rs.getInt(2);
            	String nombre = "";
            	Double precio = 0.0;
            	pst = con.prepareStatement(SQL_FIND_MERCH_BY_ID);
            	pst.setInt(1, merch_id);
                ResultSet rs2 = pst.executeQuery();
    			LoggerUtil.getInstance().logLectura("Merchandising", "Recupera merchandising con id "+merch_id);
                while(rs2.next()) {
                	nombre = rs2.getString(1);
                	precio = rs2.getDouble(2);
                }
                facturas.add(new Object[]{nombre, unidades, precio, precio*unidades});
            }
            return facturas;
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (rs != null) {try{rs.close(); }catch (Exception e) {}}
			if (pst != null) {try{pst.close(); }catch (Exception e) {}}
			if (pstFactura != null) {try{pstFactura.close(); }catch (Exception e) {}}
			if (con != null) {try{con.close(); }catch (Exception e) {}}
		}
		return null;		
	}
	
	private String convertirFecha(String fecha) {
		SimpleDateFormat isoFormat = new SimpleDateFormat("yyyy-MM-dd"); // Formato ISO sin hora
        SimpleDateFormat desiredFormat = new SimpleDateFormat("dd/MM/yyyy");
        String fechaFormateada = ""; 
        try {
			Date fechaDate = isoFormat.parse(fecha);
            fechaFormateada = desiredFormat.format(fechaDate); 
		} catch (ParseException e) {
			e.printStackTrace();
		} 
        return fechaFormateada;
	}
	

	
}
