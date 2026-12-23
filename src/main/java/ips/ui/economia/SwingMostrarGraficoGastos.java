package ips.ui.economia;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import ips.model.Factura;
import ips.service.EconomiaService;
import ips.service.EmpleadosService;
import ips.model.Empleado;

import java.awt.*;
import java.util.*;
import java.util.List;

public class SwingMostrarGraficoGastos extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;
    private JPanel panelSuperior;
    private GraficaPanel graficaPanel;
    private JComboBox<Integer> selectorAno;
    private JComboBox<String> selectorMes;

    private EconomiaService serviceEc;
    private EmpleadosService serviceEm;

    public SwingMostrarGraficoGastos(EconomiaService serviceEc, EmpleadosService serviceEm) {
        this.serviceEc = serviceEc;
        this.serviceEm = serviceEm;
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

            selectorAno = new JComboBox<>(serviceEc.getAniosUnicos().toArray(new Integer[0]));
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
            List<Factura> facturasFiltradas = serviceEc.getFacturasPorAnoYMes(anoSeleccionado, mesSeleccionado);
            getGraficaPanel().actualizarDatos(facturasFiltradas, serviceEm.getEmpleadosObj());
        }
    }

    public void inicializarVista() {
        contentPane.add(getPanelSuperior(), BorderLayout.NORTH);
        contentPane.add(getGraficaPanel(), BorderLayout.CENTER);
    }

    private static class GraficaPanel extends JPanel {

        private static final long serialVersionUID = 1L;
        private List<Factura> facturas = new ArrayList<>();
        private List<Empleado> empleados = new ArrayList<>();
        private Map<String, Color> coloresPorPosicion = new HashMap<>();
        private static final Color COLOR_FICHAJES = Color.BLUE;
        private static final int PADDING = 50;

        public void actualizarDatos(List<Factura> facturasFiltradas, List<Empleado> empleados) {
            this.facturas.clear();
            this.coloresPorPosicion.clear();

            // Filtrar facturas de tipo FICHAJE
            for (Factura factura : facturasFiltradas) {
                if (factura.getConcepto() == Factura.Concepto.FICHAJE) {
                    this.facturas.add(factura);
                }
            }

            // Generar colores únicos para cada posición
            for (Empleado empleado : empleados) {
            	this.empleados.add(empleado);
                coloresPorPosicion.putIfAbsent(empleado.getPosicion(), generarColorDesdeHash(empleado.getPosicion()));
            }

            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;

            if (facturas.isEmpty() && coloresPorPosicion.isEmpty()) {
                g.drawString("No hay datos para mostrar.", getWidth() / 2 - 50, getHeight() / 2);
                return;
            }

            int anchoGrafica = getWidth() - 2 * PADDING;
            int altoGrafica = getHeight() - 2 * PADDING - 50;

            // Dibujar ejes y etiquetas
            dibujarEjesYEtiquetas(g2, anchoGrafica, altoGrafica);

            // Dibujar barras apiladas
            dibujarBarrasApiladas(g2, anchoGrafica, altoGrafica);

            // Dibujar leyenda
            dibujarLeyenda(g2);
        }

        private void dibujarEjesYEtiquetas(Graphics2D g2, int anchoGrafica, int altoGrafica) {
            int ejeX = getHeight() - PADDING - 50; // Posición vertical del eje X
            int ejeY = PADDING;                   // Posición horizontal del eje Y

            // Dibujar eje X (horizontal)
            g2.drawLine(PADDING, ejeX, getWidth() - PADDING, ejeX);

            // Dibujar eje Y (vertical)
            g2.drawLine(PADDING, ejeX, PADDING, ejeY);

            // Etiquetas y divisiones en el eje X (días del mes)
            int dias = 31;
            int intervaloX = anchoGrafica / dias;
            for (int i = 0; i < dias; i++) {
                int x = PADDING + i * intervaloX + intervaloX / 2;
                g2.drawString(String.valueOf(i + 1), x - 5, ejeX + 20); // Etiqueta de día
            }

            // Etiquetas y divisiones en el eje Y (valores de importe)
            int divisionesY = 10; // Número de divisiones en el eje Y
            double maxImporte = calcularMaxImporte();
            int intervaloY = altoGrafica / divisionesY;

            for (int i = 0; i <= divisionesY; i++) {
                int y = ejeX - i * intervaloY; // Coordenada Y para la división
                double valorEtiqueta = (maxImporte / divisionesY) * i;

                // Dibujar línea de división en el eje Y
                g2.setColor(Color.LIGHT_GRAY);
                g2.drawLine(PADDING, y, getWidth() - PADDING, y);

                // Dibujar etiqueta del eje Y
                g2.setColor(Color.BLACK);
                g2.drawString(String.format("%.0f", valorEtiqueta), PADDING - 40, y + 5);
            }
        }




        private void dibujarBarrasApiladas(Graphics2D g2, int anchoGrafica, int altoGrafica) {
            int dias = 31;
            double maxImporte = calcularMaxImporte();
            Map<Integer, Map<String, Double>> datosPorDia = agruparDatos();

            int anchoBarra = anchoGrafica / dias;

            for (int dia = 1; dia <= dias; dia++) {
                int x = PADDING + (dia - 1) * anchoBarra + anchoBarra / 4;
                int yBase = getHeight() - PADDING - 50;

                Map<String, Double> datosDia = datosPorDia.getOrDefault(dia, Collections.emptyMap());
                for (Map.Entry<String, Double> entry : datosDia.entrySet()) {
                    String categoria = entry.getKey();
                    double importe = entry.getValue();
                    int alturaSegmento = (int) ((importe / maxImporte) * altoGrafica);

                    // Determinar color
                    Color color = categoria.equals("Fichajes") ? COLOR_FICHAJES : coloresPorPosicion.getOrDefault(categoria, Color.GRAY);
                    g2.setColor(color);

                    // Dibujar barra
                    g2.fillRect(x, yBase - alturaSegmento, anchoBarra / 2, alturaSegmento);

                    yBase -= alturaSegmento; // Subir la base para el siguiente segmento
                }
            }
        }



        private void dibujarLeyenda(Graphics2D g2) {
            int xInicio = PADDING;
            int yInicio = getHeight() - PADDING + 10;
            int espacioHorizontal = 150; // Espacio entre cada elemento de la leyenda
            int anchoDisponible = getWidth() - PADDING;

            // Dibujar fichajes
            g2.setColor(COLOR_FICHAJES);
            g2.fillRect(xInicio, yInicio, 20, 20);
            g2.setColor(Color.BLACK);
            g2.drawString("Fichajes", xInicio + 30, yInicio + 15);
            xInicio += espacioHorizontal;

            // Dibujar posiciones
            for (Map.Entry<String, Color> entry : coloresPorPosicion.entrySet()) {
                if (xInicio + espacioHorizontal > anchoDisponible) {
                    // Si se excede el ancho del panel, mover a la siguiente fila
                    xInicio = PADDING;
                    yInicio += 30;
                }
                g2.setColor(entry.getValue());
                g2.fillRect(xInicio, yInicio, 20, 20);
                g2.setColor(Color.BLACK);
                g2.drawString(entry.getKey(), xInicio + 30, yInicio + 15);
                xInicio += espacioHorizontal;
            }
        }

        private double calcularMaxImporte() {
            double maxImporte = 1.0;
            Map<Integer, Map<String, Double>> datosPorDia = agruparDatos();

            for (Map<String, Double> datosDia : datosPorDia.values()) {
                double sumaDia = datosDia.values().stream().mapToDouble(Double::doubleValue).sum();
                maxImporte = Math.max(maxImporte, sumaDia);
            }

            return maxImporte;
        }

        private Map<Integer, Map<String, Double>> agruparDatos() {
            Map<Integer, Map<String, Double>> datosPorDia = new HashMap<>();

            for (Factura factura : facturas) {
                String[] partesFecha = factura.getFecha().split("/");
                int dia = Integer.parseInt(partesFecha[0]);

                datosPorDia.putIfAbsent(dia, new HashMap<>());

                datosPorDia.get(dia).merge("Fichajes", factura.getImporte(), Double::sum);

                
            }
            for (Empleado emp : empleados) {
                int dia = 1;
                String posicion = emp.getPosicion();
                datosPorDia.putIfAbsent(dia, new HashMap<>());
                
                datosPorDia.get(dia).merge(posicion, (double)emp.getSalario(), Double::sum);
                
            }

            return datosPorDia;
        }



        private Color generarColorDesdeHash(String texto) {
            int hash = Math.abs(texto.hashCode());
            return new Color((hash & 0xFF0000) >> 16, (hash & 0xFF00) >> 8, hash & 0xFF);
        }
    }
}
