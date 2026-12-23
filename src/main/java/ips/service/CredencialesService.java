package ips.service;

import ips.model.Credenciales;
import ips.repository.GestionCredenciales;

public class CredencialesService {

	private GestionCredenciales gestCred;
	private Credenciales usuarioActual;
	
	public CredencialesService() {
		usuarioActual = null;
		gestCred = new GestionCredenciales();
	}

	public boolean registro(int id, String usuario, String contrasena, String rol) {
		return gestCred.aniadirCredenciales(id, usuario, contrasena, rol);
	}

	public Credenciales inicioSesion(String usuario, String contrasena) {
		Credenciales c = gestCred.findCredenciales(usuario, contrasena);
		if (c != null) {
			this.usuarioActual = c;
		}
		return c;
	}

	public boolean verificar(String usuario) {
	    return gestCred.existeUsuario(usuario);
	}

	public Credenciales getUsuarioActual() {
		return usuarioActual;
	}

	public void reset() {
		this.usuarioActual = null;
	}

}
