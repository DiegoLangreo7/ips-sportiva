package ips.service;

import ips.repository.GestionUsuarios;

public class UsuariosService {

private GestionUsuarios gestUser;
	
	public UsuariosService() {
		this.gestUser = new GestionUsuarios();
	}
	
	public int insertarUsuario(String...strings) {
		return gestUser.insertarUsuario(strings);
	}
	
	public boolean existeUsuario(String dni) {
		return gestUser.existeUsuario(dni);
	}
	
	
}
