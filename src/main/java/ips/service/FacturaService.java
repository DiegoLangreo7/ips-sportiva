package ips.service;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;

import ips.model.Factura;
import ips.repository.GestionVentas;

public class FacturaService {
	private GestionVentas gestVentas;
	private List<Factura> facturas;
	
	public FacturaService() {
		this.gestVentas = new GestionVentas();
		
	}

	public int finalizarCompra(double precio) {
		LocalDate fechaHoy = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String fechaFormateada = fechaHoy.format(formatter);
        return gestVentas.insertFactura(precio, fechaFormateada, "MERCHANDISING");
        
	}
	
	public int finalizarReserva(double precio) {
		LocalDate fechaHoy = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String fechaFormateada = fechaHoy.format(formatter);
        return gestVentas.insertFactura(precio, fechaFormateada, "INSTALACION");
        
	}
	
	public void finalizarVentaJugador(double precio) {
		LocalDate fechaHoy = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String fechaFormateada = fechaHoy.format(formatter);
        gestVentas.insertFactura(precio, fechaFormateada, "TRASPASO");
		
	}
	
	public void finalizarCompraJugador(double importe) {
		LocalDate fechaHoy = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String fechaFormateada = fechaHoy.format(formatter);
        gestVentas.insertFactura(-importe, fechaFormateada, "FICHAJE");
		
	}
	
	public int finalizarCompraEntradas(int precio) {
		LocalDate fechaHoy = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String fechaFormateada = fechaHoy.format(formatter);
        return gestVentas.insertFactura(precio, fechaFormateada, "ENTRADA");
	}
	
	public int finalizarCompraAcciones(double precio) {
		LocalDate fechaHoy = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String fechaFormateada = fechaHoy.format(formatter);
        return gestVentas.insertFactura(precio, fechaFormateada, "ACCIONES");
	}
	
	public int finalizarCompraAbonos(double precio) {
		LocalDate fechaHoy = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String fechaFormateada = fechaHoy.format(formatter);
        return gestVentas.insertFactura(precio, fechaFormateada, "ABONO");
	}
	public int finalizarCompraSuplemento(double precio) {
		LocalDate fechaHoy = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String fechaFormateada = fechaHoy.format(formatter);
        return gestVentas.insertFactura(precio, fechaFormateada, "SUPLEMENTO");
	}

	public List<Factura> getFacturas() {
		facturas = gestVentas.getFacturas();
		return facturas;
	}

	public List<Factura> getFacturas(Date inicio, Date fin) {
		
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String fechaIncio = dateFormat.format(inicio);
        String fechaFin = dateFormat.format(fin);
        facturas = gestVentas.getFacturas(fechaIncio, fechaFin);
        return facturas;
	}
	
	
	public List<Object[]> getVentasMerch(int row) {
		List<Object[]> lista = gestVentas.getVentasMerch(
				facturas.get(row).getId());
		for (Object[] o: lista) {
			o[2] = String.format("%.2f",o[2]);
			o[3] = String.format("%.2f",o[3]);
		}
		return lista;
	}

	

}
