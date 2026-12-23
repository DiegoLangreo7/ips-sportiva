package ips.model;

import ips.util.Util;

public class Noticia {
	
	public static final String NOT_IMAGE = "Not Image";
	private int id;
	private String titulo;
	private String contenido;
	private String imagen;
	
	public Noticia(int id, String titulo, String contenido, String imagen) {
		if(Util.vacioOBlanco(titulo) || Util.vacioOBlanco(contenido) || id < 0)
			throw new IllegalArgumentException();
		this.id = id;
		this.titulo = titulo;
		this.contenido = contenido;
		this.imagen = imagen == null ? Noticia.NOT_IMAGE : imagen;
	}
	
	public Noticia(int id, String titulo, String contenido) {
		this(id,titulo,contenido,NOT_IMAGE);
	}
	
	public Noticia(String titulo, String contenido, String imagen) {
		this(0, titulo, contenido, imagen);
	}

	public int getId() {
		return id;
	}

	public String getTitulo() {
		return titulo;
	}

	public String getContenido() {
		return contenido;
	}

	public String getImagen() {
		return imagen;
	}

	public boolean tieneImagen() {
		return imagen.equals("Not image");
	}
	
	
	
	public void setId(int id) {
		this.id = id;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public void setContenido(String contenido) {
		this.contenido = contenido;
	}

	public void setImagen(String imagen) {
		this.imagen = imagen;
	}

	@Override
	public String toString() {
		return getId()+";"+getTitulo()+";"+getContenido()+";"+getImagen();
	}
	
	
}
