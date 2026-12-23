
package ips.model;

public class InstalacionDeportiva {
	
	private int id_instalacion;
	private String nombre_instalacion;
	
	public InstalacionDeportiva(int id, String nombre) {
		this.id_instalacion = id;
		this.nombre_instalacion = nombre;
	}

	public int getId_instalacion() {
		return id_instalacion;
	}

	public String getNombre_instalacion() {
		return nombre_instalacion;
	}

	@Override
	public String toString() {
		return "[" + id_instalacion + "], "+ nombre_instalacion;
	}
	
}
