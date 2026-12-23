package ips.model;

import java.time.LocalDate;

public class Jugador extends Usuario {
	private int minutos;
	private int goles;
	private int asistencias;
	private int amarillas;
	private int rojas;
	private int faltasRecibidas;
	private int faltasProvocadas;

	public Jugador(int id, String dni, String nombre, String apellido, String telefono, LocalDate fechaNacimiento) {
		super(id, dni, nombre, apellido, telefono, fechaNacimiento);
	}
	
	public Jugador(int id, String dni, String nombre, String apellido, String telefono) {
		this(id, dni, nombre, apellido, telefono, null);
	}

	public int getMinutos() {
		return minutos;
	}

	public void setMinutos(int minutos) {
		this.minutos = minutos;
	}

	public int getGoles() {
		return goles;
	}

	public void setGoles(int goles) {
		this.goles = goles;
	}

	public int getAmarillas() {
		return amarillas;
	}

	public void setAmarillas(int amarillas) {
		this.amarillas = amarillas;
	}

	public int getRojas() {
		return rojas;
	}

	public void setRojas(int rojas) {
		this.rojas = rojas;
	}

	public int getFaltasRecibidas() {
		return faltasRecibidas;
	}

	public void setFaltasRecibidas(int faltasRecibidas) {
		this.faltasRecibidas = faltasRecibidas;
	}

	public int getFaltasProvocadas() {
		return faltasProvocadas;
	}

	public void setFaltasProvocadas(int faltasProvocadas) {
		this.faltasProvocadas = faltasProvocadas;
	}

	public int getAsistencias() {
		return asistencias;
	}

	public void setAsistencias(int asistencias) {
		this.asistencias = asistencias;
	}

	

}
