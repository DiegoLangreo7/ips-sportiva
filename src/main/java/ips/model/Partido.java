package ips.model;

import java.time.LocalDate;

public class Partido {
	private int id;
	private Equipo equipoLocal;
	private Equipo equipoVisitante;
	private String resultado;
	private LocalDate fecha;
	private String hora;
	
	public Partido(int id, Equipo equipoLocal, Equipo equipoVisitante, LocalDate fecha, String hora) {
		this.id = id;
		this.equipoLocal = equipoLocal;
		this.equipoVisitante = equipoVisitante;
		this.fecha = fecha;
		this.hora = hora;
	}
	
	

	public int getId() {
		return id;
	}



	public LocalDate getFecha() {
		return fecha;
	}



	public String getHora() {
		return hora;
	}



	public String getResultado() {
		return resultado;
	}


	public void setResultado(String resultado) {
		this.resultado = resultado;
	}


	public Equipo getEquipoLocal() {
		return equipoLocal;
	}


	public Equipo getEquipoVisitante() {
		return equipoVisitante;
	}
	
	

}
