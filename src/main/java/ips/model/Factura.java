package ips.model;


public class Factura {
	private int id;
	private double importe;
	private String fecha;
	private Concepto concepto;
	
	public Factura(int id, double importe, String fecha, Concepto concepto) {
		this.id = id;
		this.importe = importe;
		this.fecha = fecha;
		this.concepto = concepto;
	}
	
	public int getId() {
		return id;
	}

	public double getImporte() {
		return importe;
	}

	public String getFecha() {
		return fecha;
	}

	public Concepto getConcepto() {
		return concepto;
	}

	public enum Concepto{
		MERCHANDISING, ENTRADA, INSTALACION, ACCIONES, TRASPASO, FICHAJE,ABONO,SUPLEMENTO
	}
}
