package ips.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import ips.repository.GestionEntradas;

public class EntradasService {
	private GestionEntradas gestEntr = new GestionEntradas();
	private Map<String, Integer> partidos;
	
	private String selectedDni;
	
	public String[] getSecciones() {

		return gestEntr.getSecciones();

	}

	public String[] getTribunas() {

		return gestEntr.getTribunas();

	}
	
	public int getMaxFila() {

		return gestEntr.getMaxFilas();

	}

	public int getMaxAsientos() {

		return gestEntr.getMaxAsientosFila();

	}

	public boolean compraEntradas(String tribuna, String seccion, int asientos,int id_partido) {
		if(id_partido == -1) {
			return false;
		}
		return gestEntr.compra(tribuna, seccion, asientos,id_partido);

	}

	public void mostrarEntradas() {

		gestEntr.mostrarTabla();
	}
	public String[][] getMatrizEntradas(String tribuna, String seccion,int id_partido) {
		return gestEntr.generarMatrizAsientosSeccion(tribuna, seccion,id_partido);
	}

	public float getPrecio(Date date, String tribuna) {
		return gestEntr.getPrecioAbono(fechaValida(date),tribuna);
		
	}
	private java.sql.Date fechaValida(java.util.Date utilDate) {
		if(utilDate == null)return null;
    	return new java.sql.Date(utilDate.getTime());
	}

	public boolean comprarAbono(String nombre, String apellidos, String telefono, String direccion, Date fechaNacimiento, String tribuna, String seccion, double precio, int fila, int asiento) {
		return gestEntr.comprarNuevoAbono(selectedDni,nombre,apellidos,telefono,direccion,fechaValida(fechaNacimiento),tribuna,seccion,precio,fila,asiento);
	}

	public List<String> cargarPartidos() {
		partidos = gestEntr.getPartidos();
		return new ArrayList<>(partidos.keySet());
	}

	public int getPartidoId(String selectedItem) {
		return partidos.getOrDefault(selectedItem, -1);
	}

	public void setSelectedDni(String dni) {
		selectedDni = dni;
	}

	public String getErrorAbono() {
		return gestEntr.getErrorAbono();
	}

	public boolean iniciaSesion() {
		return gestEntr.iniciaSesion(selectedDni);
	}

	public String getSiguientePartido() {
		return gestEntr.getSiguientePartido();
	}

	public int getSiguientePartidoId() {
		return gestEntr.getSiguientePartidoId();
	}

	public String getUserTribuna() {
		return gestEntr.getTribuna(selectedDni);
	}

	public String getUserSeccion() {
		return gestEntr.getSeccion(selectedDni);
	}

	public int getUserAsiento() {
		return gestEntr.getAsiento(selectedDni);
	}

	public int getUserFila() {
		return gestEntr.getFila(selectedDni);
	}

	public boolean esSiguientePartidoEspecial() {
		return gestEntr.esSiguientePartidoEspecial();
	}

	public float getPrecioSuplemento() {
		return gestEntr.generatePrecioSuplemento();
	}

	public void pagarSuplemento() {
		gestEntr.pagarSuplemento(selectedDni);
		
	}

}
