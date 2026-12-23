package ips.model;

public class Accionista {
	
	private int id = -1;
	private int acciones_totales;
	private int estado = 0;
	
	public Accionista(int id) {
		super();
		this.id = id;
	}
	

	public Accionista(int id, int estado) {
		this.id = id;
		this.estado = estado;
	}


	public void cambiarEstado(int estado) {
		this.estado = estado;
	}

	public void setAccionesTotales(int acciones) {
		this.acciones_totales = acciones;
	}

	public int getId() {
		return id;
	}

	public int getAccionesTotales() {
		return acciones_totales;
	}
	
	public int getEstado() {
		return estado;
	}
}
