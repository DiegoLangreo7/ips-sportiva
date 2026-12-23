package ips.ui.economia;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import ips.model.Factura;
import ips.service.EconomiaService;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class SwingMostrarGrafico extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;
    private JPanel panelSuperior;
    private GraficaPanel graficaPanel;
    private JComboBox<Integer> selectorAno;
    private JComboBox<String> selectorMes;
    
    private EconomiaService service;

 

    public SwingMostrarGrafico(EconomiaService service) {
    	this.service = service;
        setTitle("Gráfico");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1300, 600);
        setLocationRelativeTo(null);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(new BorderLayout(0, 20));
        setContentPane(contentPane);
        
        inicializarVista();
        actualizarGrafica();
    }

    
    private JPanel getPanelSuperior() {
        if (panelSuperior == null) {
            panelSuperior = new JPanel();

            selectorAno = new JComboBox<>(service.getAniosUnicos().toArray(new Integer[0]));


            selectorMes = new JComboBox<>(new String[]{"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio", 
                                                        "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"});

            panelSuperior.add(new JLabel("Año:"));
            panelSuperior.add(selectorAno);
            panelSuperior.add(new JLabel("Mes:"));
            panelSuperior.add(selectorMes);

            selectorAno.addActionListener(e -> actualizarGrafica());
            selectorMes.addActionListener(e -> actualizarGrafica());
        }
        return panelSuperior;
    }

    
    private GraficaPanel getGraficaPanel() {
        if (graficaPanel == null) {
            graficaPanel = new GraficaPanel();
        }
        return graficaPanel;
    }

    
    private void actualizarGrafica() {
        if (selectorAno != null && selectorMes != null) {
            int anoSeleccionado = (int) selectorAno.getSelectedItem();
            int mesSeleccionado = selectorMes.getSelectedIndex() + 1; 
            List<Factura> facturasFiltradas = service.getFacturasPorAnoYMes(anoSeleccionado, mesSeleccionado);

            
            facturasFiltradas.removeIf(f -> f.getConcepto() == Factura.Concepto.FICHAJE);

            getGraficaPanel().actualizarDatos(facturasFiltradas);
        }
    }


   
    public void inicializarVista() {
        contentPane.add(getPanelSuperior(), BorderLayout.NORTH);
        contentPane.add(getGraficaPanel(), BorderLayout.CENTER);
    }
    
   

    private static class GraficaPanel extends JPanel {

        private static final long serialVersionUID = 1L;
        private List<Factura> facturas = new ArrayList<>();
        private static final int PADDING = 50; 

        public void actualizarDatos(List<Factura> facturasFiltradas) {
            this.facturas = facturasFiltradas;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;

            if (facturas.isEmpty()) {
                g.drawString("No hay datos para mostrar.", getWidth() / 2 - 50, getHeight() / 2);
                return;
            }

            int anchoGrafica = getWidth() - 2 * PADDING;
            int altoGrafica = getHeight() - 2 * PADDING - 50; // Espacio adicional para la leyenda

            dibujarEjesYEtiquetas(g2, anchoGrafica, altoGrafica);

            dibujarBarrasApiladas(g2, anchoGrafica, altoGrafica);

            dibujarLeyenda(g2);
        }

        private void dibujarEjesYEtiquetas(Graphics2D g2, int anchoGrafica, int altoGrafica) {
            int ejeX = getHeight() - PADDING - 50; 
            int ejeY = PADDING;

            g2.drawLine(PADDING, ejeX, getWidth() - PADDING, ejeX); 
            g2.drawLine(PADDING, ejeX, PADDING, ejeY); 

            int dias = 31;
            int intervaloX = anchoGrafica / dias;
            for (int i = 0; i < dias; i++) {
                int x = PADDING + i * intervaloX + intervaloX / 2;
                g2.drawString(String.valueOf(i + 1), x - 5, ejeX + 20);
            }

            // Etiquetas del eje Y (valores de dinero)
            int numEtiquetasY = 5;
            double maxImporte = calcularMaxImporte();
            for (int i = 0; i <= numEtiquetasY; i++) {
                int y = ejeX - (i * altoGrafica / numEtiquetasY);
                String etiqueta = String.format("%.2f", (maxImporte / numEtiquetasY) * i);
                g2.drawString(etiqueta, PADDING - 40, y + 5);
                g2.drawLine(PADDING - 5, y, PADDING, y); // Líneas guía
            }
        }

        private void dibujarBarrasApiladas(Graphics2D g2, int anchoGrafica, int altoGrafica) {
            int dias = 31;
            double maxImporte = calcularMaxImporte();
            double[][] datosPorDiaYConcepto = agruparDatos();

            int anchoBarra = anchoGrafica / dias;
            for (int dia = 0; dia < dias; dia++) {
                int x = PADDING + dia * anchoBarra + anchoBarra / 4; // Centrar la barra
                int yBase = getHeight() - PADDING - 50; // Base inicial de la barra

                for (int concepto = 0; concepto < Factura.Concepto.values().length; concepto++) {
                    double importe = datosPorDiaYConcepto[dia][concepto];
                    int alturaBarra = (int) ((importe / maxImporte) * altoGrafica);

                    g2.setColor(getColorPorConcepto(Factura.Concepto.values()[concepto]));
                    g2.fillRect(x, yBase - alturaBarra, anchoBarra / 2, alturaBarra); // Barra apilada

                    yBase -= alturaBarra; // Actualizar la base para la siguiente barra
                }
            }
        }

        private void dibujarLeyenda(Graphics2D g2) {
            int xInicio = PADDING;
            int yInicio = getHeight() - PADDING + 10; // Debajo del gráfico
            int espacioEntreLeyendas = 150; // Mayor separación entre las leyendas

            for (Factura.Concepto concepto : Factura.Concepto.values()) {
                if (concepto == Factura.Concepto.FICHAJE) {
                    continue; // Omitir FICHAJE
                }

                g2.setColor(getColorPorConcepto(concepto));
                g2.fillRect(xInicio, yInicio, 20, 20);
                g2.setColor(Color.BLACK);
                g2.drawString(concepto.name(), xInicio + 30, yInicio + 15);

                xInicio += espacioEntreLeyendas;
            }
        }


        private double calcularMaxImporte() {
            double maxImporte = 1.0;
            double[][] datosPorDiaYConcepto = agruparDatos();
            for (double[] dia : datosPorDiaYConcepto) {
                for (double importe : dia) {
                    if (importe > maxImporte) {
                        maxImporte = importe;
                    }
                }
            }
            return maxImporte;
        }

        private double[][] agruparDatos() {
            int dias = 31; // Máximo días del mes
            double[][] datosPorDiaYConcepto = new double[dias][Factura.Concepto.values().length];

            for (Factura factura : facturas) {
                String[] partesFecha = factura.getFecha().split("/");
                int dia = Integer.parseInt(partesFecha[0]) - 1;
                int indiceConcepto = factura.getConcepto().ordinal();

                datosPorDiaYConcepto[dia][indiceConcepto] += factura.getImporte();
            }
            return datosPorDiaYConcepto;
        }

        private Color getColorPorConcepto(Factura.Concepto concepto) {
            switch (concepto) {
                case MERCHANDISING:
                    return Color.BLUE;
                case ENTRADA:
                    return Color.RED;
                case INSTALACION:
                    return Color.GREEN;
                case ACCIONES:
                    return Color.ORANGE;
                case TRASPASO:
                    return Color.MAGENTA;
                case FICHAJE:
                    return Color.CYAN;
                case ABONO:
                    return Color.YELLOW;
                case SUPLEMENTO:
                    return Color.PINK;
                default:
                    return Color.GRAY;
            }
        }
    }



}
