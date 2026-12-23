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

public class SwingMostrarGraficoTotal extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;
    private JPanel panelSuperior;
    private GraficaBalancePanel graficaPanel;
    private JComboBox<Integer> selectorAno;
    private JComboBox<String> selectorMes;

    private EconomiaService serviceEc;
    private EmpleadosService serviceEm;

    public SwingMostrarGraficoTotal(EconomiaService serviceEc, EmpleadosService serviceEm) {
        this.serviceEc = serviceEc;
        this.serviceEm = serviceEm;
        setTitle("Balance Diario");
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

    private GraficaBalancePanel getGraficaPanel() {
        if (graficaPanel == null) {
            graficaPanel = new GraficaBalancePanel();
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

    private static class GraficaBalancePanel extends JPanel {

        private static final long serialVersionUID = 1L;
        private List<Factura> facturas = new ArrayList<>();
        private List<Empleado> empleados = new ArrayList<>();
        private static final int PADDING = 50;

        public void actualizarDatos(List<Factura> facturasFiltradas, List<Empleado> empleados) {
            this.facturas.clear();

            // Filtrar facturas de tipo FICHAJE y las demás
            this.facturas.addAll(facturasFiltradas);

            this.empleados.clear();
            this.empleados.addAll(empleados);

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
            int altoGrafica = getHeight() - 2 * PADDING - 50;

            // Dibujar ejes y etiquetas
            dibujarEjesYEtiquetas(g2, anchoGrafica, altoGrafica);

            // Dibujar barras del balance
            dibujarBarrasBalance(g2, anchoGrafica, altoGrafica);
        }

        private void dibujarEjesYEtiquetas(Graphics2D g2, int anchoGrafica, int altoGrafica) {
            int ejeX = getHeight()/2; // Posición vertical del eje X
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

            // Etiquetas y divisiones en el eje Y (balance)
            int divisionesY = 10; // Número de divisiones en el eje Y
            double maxImporte = calcularMaxBalance();
            int intervaloY = altoGrafica / divisionesY;

            // Dibujar líneas de división y etiquetas en el eje Y (positivas y negativas)
            for (int i = -divisionesY; i <= divisionesY; i++) {
                int y = ejeX - (i * intervaloY); // Ajustar el eje Y para centrado
                double valorEtiqueta = (maxImporte / divisionesY) * Math.abs(i); // Etiqueta en valor absoluto

                // Dibujar línea de división en el eje Y
                g2.setColor(Color.LIGHT_GRAY);
                g2.drawLine(PADDING, y, getWidth() - PADDING, y);

                // Dibujar etiqueta del eje Y
                g2.setColor(Color.BLACK);
                if (i != 0) { // Para evitar que se dibuje una etiqueta en el centro
                    g2.drawString(String.format("%.0f", (i > 0 ? valorEtiqueta : -valorEtiqueta)), PADDING - 40, y + 5);
                }
            }
        }


        private void dibujarBarrasBalance(Graphics2D g2, int anchoGrafica, int altoGrafica) {
            int dias = 31;
            double maxImporte = calcularMaxBalance();
            Map<Integer, Double> balancePorDia = calcularBalancePorDia();

            int anchoBarra = anchoGrafica / dias;

            for (int dia = 1; dia <= dias; dia++) {
                int x = PADDING + (dia - 1) * anchoBarra + anchoBarra / 4;
                int yBase = getHeight()/2;

                double balanceDia = balancePorDia.getOrDefault(dia, 0.0);
                int alturaBarra = (int) ((Math.abs(balanceDia) / maxImporte) * altoGrafica);

                // Si el balance es negativo, dibujar debajo del eje X (pérdidas)
                if (balanceDia < 0) {
                    g2.setColor(Color.RED); // Pérdidas en rojo
                    g2.fillRect(x, yBase, anchoBarra / 2, alturaBarra);
                } else {
                    g2.setColor(Color.GREEN); // Ganancias en verde
                    g2.fillRect(x, yBase - alturaBarra, anchoBarra / 2, alturaBarra);
                }
            }
        }
        
        
        //Barras huecas
//        private void dibujarBarrasBalance(Graphics2D g2, int anchoGrafica, int altoGrafica) {
//            int dias = 31;
//            double maxImporte = calcularMaxBalance();
//            Map<Integer, Double> balancePorDia = calcularBalancePorDia();
//
//            int anchoBarra = anchoGrafica / dias;
//
//            for (int dia = 1; dia <= dias; dia++) {
//                int x = PADDING + (dia - 1) * anchoBarra + anchoBarra / 4;
//                int yBase = getHeight() / 2;
//
//                double balanceDia = balancePorDia.getOrDefault(dia, 0.0);
//                int alturaBarra = (int) ((Math.abs(balanceDia) / maxImporte) * altoGrafica);
//
//                // Si el balance es negativo, dibujar debajo del eje X (pérdidas)
//                if (balanceDia < 0) {
//                    g2.setColor(Color.RED); // Pérdidas en rojo
//                    g2.drawRect(x, yBase, anchoBarra / 2, alturaBarra); // Dibujar contorno de barra
//                } else {
//                    g2.setColor(Color.GREEN); // Ganancias en verde
//                    g2.drawRect(x, yBase - alturaBarra, anchoBarra / 2, alturaBarra); // Dibujar contorno de barra
//                }
//            }
//        }


        private double calcularMaxBalance() {
            double maxBalance = 1.0;
            Map<Integer, Double> balancePorDia = calcularBalancePorDia();

            for (double balance : balancePorDia.values()) {
                maxBalance = Math.max(maxBalance, Math.abs(balance));
            }

            return maxBalance;
        }

        private Map<Integer, Double> calcularBalancePorDia() {
            Map<Integer, Double> balancePorDia = new HashMap<>();

            // Calcular balance considerando pérdidas y ganancias
            for (Factura factura : facturas) {
                String[] partesFecha = factura.getFecha().split("/");
                int dia = Integer.parseInt(partesFecha[0]);

                double importe = factura.getImporte();
                if (factura.getConcepto() == Factura.Concepto.FICHAJE) {
                    // Fichajes son pérdidas (restar)
                    balancePorDia.merge(dia, -importe, Double::sum);
                } else {
                    // Otras facturas son ganancias (sumar)
                    balancePorDia.merge(dia, importe, Double::sum);
                }
            }

            // Considerar los salarios de los empleados como pérdidas
            for (Empleado emp : empleados) {
                int dia = 1; // Suponiendo que se paga al principio de cada mes
                balancePorDia.merge(dia, -(double)emp.getSalario(), Double::sum);
            }

            return balancePorDia;
        }
    }
}
