package ips.service;

import java.util.ArrayList;
import java.util.List;

import ips.model.Campaña;
import ips.repository.GestionAcciones;
import ips.repository.GestionCampañas;

public class CampañaService {
	
	private Campaña campaña;
	private GestionCampañas gestCampañas;
	private GestionAcciones gestAcciones;
	
	public CampañaService() {
		this.gestCampañas = new GestionCampañas();
		this.gestAcciones = new GestionAcciones();
	}

	public void lanzarCampaña(int acciones) {
		int id = gestCampañas.insertCampaña(1, acciones);
		this.campaña = new Campaña(id, acciones, acciones, 1);
		gestAcciones.crearAcciones(id, acciones);
	}

	public int getFase() {
		if (campaña != null) {
			return campaña.getFase();
		}
		return 0;
	}

	public int getAccionesCamapaña() {
		return campaña.getAccionesTotales();
	}

	public void terminarCampaña() {
		gestCampañas.terminarCamapaña(campaña.getId());
		campaña =  null;
	}

	public void siguienteFase() {
		campaña.siguienteFase();
		gestCampañas.updateFase(campaña.getId(), campaña.getFase());
	}
	
	public int getCampañaId() {
		return this.campaña.getId();
	}
	
	public int getAccionesDisponibles() {
		return campaña.getAccionesDisponibles();
	}
	
	public int getAccionesTotales(int id) {
		return gestAcciones.getNumeroAcciones(id);
	}

	public boolean existeCampaña() {
	this.campaña = gestCampañas.existeCampaña();
	return campaña != null;
	}

	public void crearPrecampaña() {
		List<Integer> accionistas_id = gestAcciones.getAccionistas();
		List<Integer> total_acciones = new ArrayList<Integer>();
		for (int a: accionistas_id) {
			total_acciones.add(gestAcciones.getNumeroAcciones(a));
		}
		gestCampañas.crearPrecampaña(campaña.getId(), accionistas_id, total_acciones);
	}

	public int getAccionesRestantes(int accionistaId) {
		return gestCampañas.getPrecampañasAcciones(campaña.getId(), accionistaId);
	}

	public int findPrecampaña(int accionistaId) {
		return gestCampañas.findPrecampaña(campaña.getId(), accionistaId);
	}
	
	public boolean suficientesAcciones(int accionistaId, int total) {
		if (getFase() == 1) {
			if (getAccionesRestantes(accionistaId) >= total) {
				return true;
			}else {
				return false;
			}
		}
		return true;
	}
	
	public boolean suficientesAccionesDisponibles(int total) {
		return campaña.getAccionesDisponibles() >= total;
	}

	public void restarAcciones(int id, int total) {
		campaña.restarAcciones(total);
		if (campaña.getAccionesDisponibles() == 0) {
			gestCampañas.terminarCamapaña(campaña.getId());
		} else {
			gestCampañas.restarAcciones(campaña.getAccionesDisponibles(),
					campaña.getId());
		}
		gestCampañas.restarAccionesPrecampaña(findPrecampaña(id), total);
	}
	
}
