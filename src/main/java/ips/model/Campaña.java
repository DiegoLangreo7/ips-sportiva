package ips.model;

public class Campaña {
	private int id;
	private int fase = 0;
	private int accionesTotales;
	private int accionesDisponibles;
	
	public Campaña(int id, int accionesTotales, int accionesDisponibles, int fase) {
		this.id = id;
		this.accionesTotales = accionesTotales;
		this.accionesDisponibles = accionesDisponibles;
		this.fase = fase;
	}

	public int getId() {
		return id;
	}

	public int getFase() {
		return fase;
	}

	public int getAccionesTotales() {
		return accionesTotales;
	}

	public int getAccionesDisponibles() {
		return accionesDisponibles;
	}

	public void siguienteFase() {
		fase++;
	}

	public void restarAcciones(int total) {
		accionesDisponibles -= total;
	}
	
	
	

}
