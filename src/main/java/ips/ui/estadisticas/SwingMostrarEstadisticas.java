package ips.ui.estadisticas;

import java.awt.BorderLayout;
import java.awt.Dialog.ModalExclusionType;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;

import ips.model.Jugador;
import ips.service.EmpleadosService;
import ips.service.EstadisticasService;


public class SwingMostrarEstadisticas extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JPanel panel;
    private JButton btnCerrar;
    private JPanel panel_1;
    private JPanel panel_2;
    private JLabel lblSeleccionado;
    private JTextField tfEntrenador;
    private JScrollPane scrollPane;
    private JTable table;
    EmpleadosService serviceManager;
    EstadisticasService serviceEst;

    private JLabel lblSeleccioneEnt;
    private JPanel panelStats;
    private JLabel lblGoles;
    private JLabel lblMinutosJugados;
    private JLabel lblFaltas;
    private JLabel lblPromedioGoles;
    private JPanel chartPanel;
	private JLabel lblAsistencias;
	private JLabel lblAmarillas;
	private JLabel lblRojas;
	private JLabel lblFaltasRecibidas;


    public SwingMostrarEstadisticas(EmpleadosService serviceManager, EstadisticasService estadisticasService) {
        this.serviceEst = estadisticasService;
        this.serviceManager = serviceManager;

        setTitle("Estadísticas de Jugadores");
        setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 1200, 700); 

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(new BorderLayout(10, 10));

        contentPane.add(getPanel(), BorderLayout.SOUTH);      
        contentPane.add(getPanel_1(), BorderLayout.WEST);     
        contentPane.add(getPanelStats(), BorderLayout.CENTER); 

        cargarJugadores();
        repaint();
    }


    private JPanel getPanel() {
        if (panel == null) {
            panel = new JPanel();
            panel.setLayout(new GridLayout(0, 1, 0, 0));
            panel.add(getBtnCerrar());
        }
        return panel;
    }

    private JButton getBtnCerrar() {
        if (btnCerrar == null) {
            btnCerrar = new JButton("Cancelar");
            btnCerrar.addActionListener(new ActionListener() {
                @Override
				public void actionPerformed(ActionEvent e) {
                    updateSelectedJugador(null, null, null);
                    dispose();
                }
            });
            btnCerrar.setFont(new Font("Tahoma", Font.PLAIN, 25));
        }
        return btnCerrar;
    }

    private JPanel getPanel_1() {
        if (panel_1 == null) {
            panel_1 = new JPanel();
            panel_1.setLayout(new BorderLayout(10, 10)); 
            panel_1.add(getLblSeleccioneEnt_1(), BorderLayout.NORTH); 
            panel_1.add(getScrollPane(), BorderLayout.CENTER);       
            panel_1.add(getPanel_2(), BorderLayout.SOUTH);           
        }
        return panel_1;
    }

    private JPanel getPanel_2() {
        if (panel_2 == null) {
            panel_2 = new JPanel();
            panel_2.setLayout(new GridLayout(0, 2, 0, 0));
            panel_2.add(getLblSeleccionado());
            panel_2.add(getTfEntrenador());
        }
        return panel_2;
    }

    private JLabel getLblSeleccionado() {
        if (lblSeleccionado == null) {
            lblSeleccionado = new JLabel("Jugador:");
            lblSeleccionado.setHorizontalAlignment(SwingConstants.CENTER);
            lblSeleccionado.setFont(new Font("Tahoma", Font.PLAIN, 11));
        }
        return lblSeleccionado;
    }

    private JTextField getTfEntrenador() {
        if (tfEntrenador == null) {
            tfEntrenador = new JTextField();
            tfEntrenador.setEditable(false);
            tfEntrenador.setHorizontalAlignment(SwingConstants.CENTER);
            tfEntrenador.setColumns(10);
        }
        return tfEntrenador;
    }

    private JScrollPane getScrollPane() {
        if (scrollPane == null) {
            scrollPane = new JScrollPane();
            scrollPane.setViewportView(getTable());
        }
        return scrollPane;
    }

    private void cargarJugadores() {
        DefaultTableModel model = new DefaultTableModel();
        String[] columnas = new String[] { "DNI", "Nombre", "Apellido" };

        for (String col : columnas) {
            model.addColumn(col);
        }

        serviceEst.setJugadores(serviceManager.getJugadores());

        for (Jugador jugador : serviceEst.getJugadores()) {
            String[] fila = new String[3];
            fila[0] = jugador.getDni();
            fila[1] = jugador.getNombre();
            fila[2] = jugador.getApellido();

            model.addRow(fila);
        }

        getTable().setModel(model);
    }

    private JTable getTable() {
        if (table == null) {
            table = new JTable();
            table.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    int selectedRow = table.getSelectedRow();
                    updateSelectedJugador((String) table.getValueAt(selectedRow, 0),
                            (String) table.getValueAt(selectedRow, 1), (String) table.getValueAt(selectedRow, 2));
                    updateStats();
                }
            });
        }
        return table;
    }

    private void updateStats() {
        Jugador jugador = serviceEst.getSelectedJugador(); 
        if (jugador != null) {
            lblGoles.setText("Goles Totales: " + serviceEst.getGolesTotales());
            lblMinutosJugados.setText("Minutos Jugados: " + serviceEst.getMinutosTotales());
            lblFaltas.setText("Faltas Cometidas: " + serviceEst.getFaltas());
            double promedioGoles = serviceEst.getPromedioGoles();
            
            lblPromedioGoles.setText(String.format("Promedio de Goles por Minuto: %.2f", promedioGoles));

            lblAsistencias.setText("Asistencias: " + serviceEst.getAsistencias());
            lblAmarillas.setText("Tarjetas Amarillas: " + serviceEst.getAmarillas());
            lblRojas.setText("Tarjetas Rojas: " + serviceEst.getRojas());
            lblFaltasRecibidas.setText("Faltas Recibidas: " + serviceEst.getFaltasRecibidas());

            showGraph(jugador);
        }
    }


    private void showGraph(Jugador jugador) {
        int minutosJugados = serviceEst.getMinutosTotales();
        
        if (minutosJugados == 0) {
            minutosJugados = 1;  
        }

        double golesPor90 = (serviceEst.getGolesTotales() / (double) minutosJugados) * 90;
        double faltasPor90 = (serviceEst.getFaltas() / (double) minutosJugados) * 90;
        double faltasRecibidasPor90 = (serviceEst.getFaltasRecibidas() / (double) minutosJugados) * 90;
        double amarillasPor90 = (serviceEst.getAmarillas() / (double) minutosJugados) * 90;
        double rojasPor90 = (serviceEst.getRojas() / (double) minutosJugados) * 90;
        double asistenciasPor90 = (serviceEst.getAsistencias() / (double) minutosJugados) * 90;

        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        dataset.addValue(golesPor90, "Goles ", "Jugador");
        dataset.addValue(asistenciasPor90, "Asistencias", "Jugador");
        dataset.addValue(faltasPor90, "Faltas Cometidas", "Jugador");
        dataset.addValue(faltasRecibidasPor90, "Faltas Recibidas", "Jugador");
        dataset.addValue(amarillasPor90, "Tarjetas Amarillas", "Jugador");
        dataset.addValue(rojasPor90, "Tarjetas Rojas", "Jugador");

        JFreeChart chart = ChartFactory.createBarChart(
            "Estadísticas Normalizadas (Por 90 Minutos)", 
            "Categorías",                                
            "Por 90 minutos",                                   
            dataset,                                    
            PlotOrientation.VERTICAL,                    
            true,                                       
            true,                                       
            false                               
        );

        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new java.awt.Dimension(500, 270));
        
        getChartPanel().removeAll(); 
        getChartPanel().add(chartPanel);  
        getChartPanel().revalidate();  
        repaint();  
    }



    private JPanel getChartPanel() {
        if (chartPanel == null) {
            chartPanel = new JPanel();
        }
        return chartPanel;
    }

    private void updateSelectedJugador(String dni, String nombre, String apellido) {
        serviceEst.setSelectedPlayer(dni);
        getTfEntrenador().setText(nombre + " " + apellido + " - DNI: " + dni);
    }

    private JLabel getLblSeleccioneEnt_1() {
        if (lblSeleccioneEnt == null) {
            lblSeleccioneEnt = new JLabel("Seleccione Jugador:");
            lblSeleccioneEnt.setHorizontalAlignment(SwingConstants.CENTER);
            lblSeleccioneEnt.setFont(new Font("Tahoma", Font.PLAIN, 39));
        }
        return lblSeleccioneEnt;
    }

    private JPanel getPanelStats() {
        if (panelStats == null) {
            panelStats = new JPanel();
            panelStats.setLayout(new BorderLayout(10, 10)); 

            JPanel statsDetails = new JPanel();
            statsDetails.setLayout(new GridLayout(8, 1, 10, 10)); 
            statsDetails.add(getLblGoles());
            statsDetails.add(getLblMinutosJugados());
            statsDetails.add(getLblPromedioGoles());
            statsDetails.add(getLblAsistencias());
            statsDetails.add(getLblFaltas());
            statsDetails.add(getLblFaltasRecibidas());
            statsDetails.add(getLblAmarillas());
            statsDetails.add(getLblRojas());
           

            panelStats.add(statsDetails, BorderLayout.NORTH); 
            panelStats.add(getChartPanel(), BorderLayout.CENTER); 
        }
        return panelStats;
    }

    
    private JLabel getLblAsistencias() {
        if (lblAsistencias == null) {
            lblAsistencias = new JLabel("Asistencias: ");
            lblAsistencias.setFont(new Font("Tahoma", Font.PLAIN, 14));
        }
        return lblAsistencias;
    }

    private JLabel getLblAmarillas() {
        if (lblAmarillas == null) {
            lblAmarillas = new JLabel("Tarjetas Amarillas: ");
            lblAmarillas.setFont(new Font("Tahoma", Font.PLAIN, 14));
        }
        return lblAmarillas;
    }

    private JLabel getLblRojas() {
        if (lblRojas == null) {
            lblRojas = new JLabel("Tarjetas Rojas: ");
            lblRojas.setFont(new Font("Tahoma", Font.PLAIN, 14));
        }
        return lblRojas;
    }

    private JLabel getLblFaltasRecibidas() {
        if (lblFaltasRecibidas == null) {
            lblFaltasRecibidas = new JLabel("Faltas Recibidas: ");
            lblFaltasRecibidas.setFont(new Font("Tahoma", Font.PLAIN, 14));
        }
        return lblFaltasRecibidas;
    }


    private JLabel getLblGoles() {
        if (lblGoles == null) {
            lblGoles = new JLabel("Goles Totales: ");
            lblGoles.setFont(new Font("Tahoma", Font.PLAIN, 14));
        }
        return lblGoles;
    }

    private JLabel getLblMinutosJugados() {
        if (lblMinutosJugados == null) {
            lblMinutosJugados = new JLabel("Minutos Jugados: ");
            lblMinutosJugados.setFont(new Font("Tahoma", Font.PLAIN, 14));
        }
        return lblMinutosJugados;
    }

    private JLabel getLblFaltas() {
        if (lblFaltas == null) {
            lblFaltas = new JLabel("Faltas Cometidas: ");
            lblFaltas.setFont(new Font("Tahoma", Font.PLAIN, 14));
        }
        return lblFaltas;
    }

    private JLabel getLblPromedioGoles() {
        if (lblPromedioGoles == null) {
            lblPromedioGoles = new JLabel("Promedio de Goles por Partido: ");
            lblPromedioGoles.setFont(new Font("Tahoma", Font.PLAIN, 14));
        }
        return lblPromedioGoles;
    }
}
