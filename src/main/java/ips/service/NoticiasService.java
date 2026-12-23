package ips.service;

import java.util.ArrayList;
import java.util.List;

import ips.model.Noticia;
import ips.repository.GestionNoticias;

public class NoticiasService {
	
	private GestionNoticias gest = new GestionNoticias();
	
	public List<String[]> getNoticias(){
		List<String[]> result = new ArrayList<>();
		List<Noticia> noticias = gest.getNoticias();
		for(Noticia n : noticias) {
			result.add(n.toString().split(";"));
		}
		return result;
	}

	public void updateNoticia(Noticia n) {
		gest.update(n);
		
	}

	public Noticia findNoticiaById(int i) {
		return gest.findNoticiaById(i);
	}

	public void addNoticia(String titulo, String contenido, String imagen) {
		gest.add(new Noticia(titulo, contenido, imagen));
	}

	public void deleteNoticia(int id) {
		gest.delete(id);
	}
	
}
