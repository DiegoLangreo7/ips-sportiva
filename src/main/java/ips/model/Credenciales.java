package ips.model;

public class Credenciales {

	private String usuario;
	private String contrasena;
	private String rol;
	private int usuario_id;
	
	public String getUsername() {
		return usuario;
	}

	public String getPassword() {
		return contrasena;
	}

	public String getRol() {
		return rol;
	}
	
	public int getUsuarioId() {
		return usuario_id;
	}
	
	public Credenciales(String usuario, String contrasena, String rol, int usuario_id) {
		super();
		this.usuario = usuario;
		this.contrasena = contrasena;
		this.rol = rol;
		this.usuario_id = usuario_id;
	}

	public Credenciales(String usuario, String contrasena, String rol) {
		this.usuario = usuario;
		this.contrasena = contrasena;
		this.rol = rol;
	}
	
}
