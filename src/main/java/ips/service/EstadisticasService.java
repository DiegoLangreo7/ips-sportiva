package ips.service;

import java.util.List;

import ips.model.Jugador;

public class EstadisticasService {
	private Jugador selectedJugador;
	private List<Jugador> jugadores;

	public Jugador getSelectedJugador() {
		return this.selectedJugador;
	}

	public void setSelectedPlayer(String dni) {
		for (Jugador jugador : jugadores) {
			if (jugador.getDni().equals(dni)) {
				selectedJugador = jugador;
				break;
			}
		}
		
	}

	public int getGolesTotales() {
		return getSelectedJugador().getGoles();
	}

	public int getMinutosTotales() {
		return getSelectedJugador().getMinutos();
	}

	public int getFaltas() {
		return getSelectedJugador().getFaltasProvocadas();
	}

	public double getPromedioGoles() {
		return  getMinutosTotales() > 0
        ? (double)getGolesTotales() / (double)getMinutosTotales()
        : 0;
	}

	public void setJugadores(List<Jugador> jugadores) {
		this.jugadores = jugadores;
		
	}

	public List<Jugador> getJugadores() {
		return jugadores;
	}

	public int getAsistencias() {
		return getSelectedJugador().getAsistencias();
	}

	public int getAmarillas() {
		return getSelectedJugador().getAmarillas();
	}

	public int getRojas() {
		return getSelectedJugador().getRojas();
	}

	public int getFaltasRecibidas() {
		return getSelectedJugador().getFaltasRecibidas();
	}
}
