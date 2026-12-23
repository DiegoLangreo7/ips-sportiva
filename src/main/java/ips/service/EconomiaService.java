package ips.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import ips.model.Factura;
import ips.repository.GestionVentas;

public class EconomiaService {
	public static final int INGRESOS = 0;
	public static final int VENTAS = 1;
	public static final int TOTAL = 2;
	
	private GestionVentas gestVentas = new GestionVentas();
	private List<Factura> facturas;
	
	public void crearGrafico(int modo) {
		
		switch(modo) {
		case INGRESOS:
			
		}
		
	}

	public List<Factura> getFacturas() {
		return gestVentas.getFacturas();
	}
	
	 
    public List<Integer> getAniosUnicos() {
    	facturas = getFacturas();
        Set<Integer> anosUnicos = new HashSet<>();
        for (Factura factura : facturas) {
            String fecha = factura.getFecha();
            String[] partesFecha = fecha.split("/"); 
            if (partesFecha.length == 3) {
                try {
                    int ano = Integer.parseInt(partesFecha[2]); 
                    anosUnicos.add(ano);
                } catch (NumberFormatException e) {
                    System.err.println("Fecha inválida encontrada: " + fecha);
                }
            }
        }
        return new ArrayList<>(anosUnicos); 
    }
    
    public List<Factura> getFacturasPorAnoYMes(int ano, int mes) {
    	facturas = getFacturas();
        List<Factura> resultado = new ArrayList<>();
        for (Factura factura : facturas) {
            String[] partesFecha = factura.getFecha().split("/"); 
            int mesFactura = Integer.parseInt(partesFecha[1]);
            int anoFactura = Integer.parseInt(partesFecha[2]);

            if (anoFactura == ano && mesFactura == mes) {
                resultado.add(factura);
            }
        }
        return resultado;
    }
    
  
	
}
