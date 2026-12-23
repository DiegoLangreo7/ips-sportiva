package ips.model;

public class Merchandising {
	private int id;
	private String nombre;
	private TipoProducto tipo;
	private double precio;
	private int unidades;
	
	public Merchandising(int id, String nombre, TipoProducto tipo, double precio) {
		this(id, nombre, tipo, precio, 0);
	}
	
	public Merchandising(int id, String nombre, TipoProducto tipo, double precio, int unidades) {
		this.id = id;
		this.nombre = nombre;
		this.tipo = tipo;
		this.precio = precio;
		this.unidades=unidades;
	}

	
	public int getId() {
		return id;
	}


	public String getNombre() {
		return nombre;
	}




	public double getPrecio() {
		return precio;
	}


	public TipoProducto getTipo() {
		return tipo;
	}

	public int getUnidades() {
		return unidades;
	}


	public enum TipoProducto {
	    CAMISETAS, PANTALONES, MEDIAS, MOCHILAS, BUFANDAS
	}


}
