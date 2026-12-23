
package ips.model;

import ips.repository.GestionEntradas;

public class PedidoEntradas {
	
	private String tribuna;
	private String seccion;
	private int fila;
	private int asientos;
	private int asientoInicial;
	private int asientoFinal;
	private int precio;
	private int id_partido;
	
	
	public PedidoEntradas(String tribuna2, String seccion2,int fila,int asientos) {
		tribuna = tribuna2;
		seccion = seccion2;
		this.fila = fila;
	}




	public PedidoEntradas(String tribuna, String seccion, int fila,int asientos, int asientoInicial, int asientoFinal,int id_partido) {
		super();
		this.tribuna = tribuna;
		this.seccion = seccion;
		this.fila = fila;
		this.asientos = asientos;
		this.asientoInicial = asientoInicial;
		this.asientoFinal = asientoFinal;
		this.precio = asientos * GestionEntradas.PRECIO_UNIDAD;
		this.id_partido = id_partido;
	}




	public String getTribuna() {
		return tribuna;
	}




	public String getSeccion() {
		return seccion;
	}




	public int getFila() {
		return fila;
	}




	public int getAsientos() {
		return asientos;
	}




	public int getAsientoInicial() {
		return asientoInicial;
	}




	public int getAsientoFinal() {
		return asientoFinal;
	}




	public int getPrecio() {
		return precio;
	}




	public boolean isFull() {
		if(getTribuna().isEmpty() || getSeccion().isEmpty() || getAsientos() <= 0 || getAsientoInicial() <= 0 || getAsientoFinal() <= 0 || getAsientoInicial() > getAsientoFinal()) {
			return false;
		}
		return true;
		
	}




	public int getPartido() {
		return id_partido;
	}
}
