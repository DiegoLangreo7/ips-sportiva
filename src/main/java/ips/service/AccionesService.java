package ips.service;

import java.util.List;

import ips.model.Accionista;
import ips.repository.GestionAcciones;

public class AccionesService {
	private Accionista accionista;
	
	private GestionAcciones gestAcciones;
	
	public AccionesService() {
		gestAcciones = new GestionAcciones();
	}

	public List<Integer> getAcciones() {
		List<Integer> ids = gestAcciones.findAcciones(accionista.getId());
		accionista.setAccionesTotales(ids.size());
		return ids;
	}

	public int getTotal() {
		List<Integer> ids = gestAcciones.findAcciones(accionista.getId());
		accionista.setAccionesTotales(ids.size());
		return accionista.getAccionesTotales();
	}

	public void ponerEnVenta(List<Integer> ids) {
		gestAcciones.ponerEnVenta(ids);
	}

	public List<Integer> getAccionesVenta() {
		return gestAcciones.getAccionesVenta(accionista.getId());
	}

	public void quitarVenta(List<Integer> ids) {
		gestAcciones.quitarVenta(ids);
	}

	public void comprarAccionesCampaña(int campañaId, int value) {
		List<Integer> ids = gestAcciones.getAccionesAComprarCampaña(campañaId, value);
		gestAcciones.comprarAccionesCampaña(accionista.getId(), ids);
		accionista.cambiarEstado(0);
		gestAcciones.actualizarEstadoAccionista(accionista.getId(), 0);
	}

	public void setAccionista(int id) {
		this.accionista = gestAcciones.findAccionistas(id);
		this.accionista.setAccionesTotales(gestAcciones.getNumeroAcciones(id));
	}

	public List<Integer> getAccionesAComprar() {
		return gestAcciones.getAccionesAComprar(accionista.getId());
	}

	
	public int getEstado() {
		return accionista.getEstado();
	}
	public void comprarAcciones(List<Integer> ids) {
		List<Integer> accionistas = gestAcciones.findAccionistas(ids);
		gestAcciones.comprarAcciones(ids, accionista.getId());
		for (int id: accionistas) {
			int total = gestAcciones.getNumeroAcciones(id);
			if (total == 0) {
				accionista.cambiarEstado(1);
				gestAcciones.actualizarEstadoAccionista(id, 1);
			}
		}
	}

	public void registrarAccionista(int id) {
		gestAcciones.insertarAccionista(id);
		setAccionista(id);
	}

	public int getTotalAcciones() {
		return gestAcciones.getNumeroAcciones(getAccionistaId());
	}
	
	public int getAccionistaId() {
		return accionista.getId();
	}

}
