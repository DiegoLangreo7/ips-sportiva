package ips.ui.medico;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import ips.model.Jugador;
import ips.model.Partido;
import ips.service.PartidosService;

public class SwingRegistrarLesion extends JDialog {

	private static final long serialVersionUID = 1L;
	private JPanel panel;
	private JLabel lblTitulo;
	private JPanel panel_1;
	private JPanel ventana1;
	private JPanel panel_2;
	private JScrollPane scrollArea;
	private JTable tableJugadores;
	private JPanel panel_3;
	private JPanel panel_4;
	private JButton btnSeleccionarJugador;
	private JPanel panel_5;
	private JLabel lblTitulo2;
	private JPanel panel_6;
	private JPanel panel_7;
	private JPanel panel_8;
	private JPanel panel_9;
	private JPanel panel_10;
	private JLabel lblTiempo;
	private JSpinner spinnerTiempo;
	private JPanel panel_11;
	private JLabel lblJugador;
	private JLabel lblJugadorAct;
	private JPanel panel_12;
	private JLabel lblLugar;
	private JPanel panel_13;
	private JScrollPane scrollPane_1;
	private JTable tableLugar;
	private PartidosService partidosService;
	private JComboBox<String> comboBox;
	private JLabel lblLugarAct;
	private JLabel lblProducidaEn;
	private JPanel panel_14;
	private JButton btnSeleccionarLugar;
	private JPanel panel_15;
	private JButton btnRegistrar;
	private JButton btnSalir;
	private JTextArea textArea;
	private JScrollPane scrollPane;


	/**
	 * Create the dialog.
	 */
	public SwingRegistrarLesion(PartidosService partidosService) {
		this.partidosService = partidosService;
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 1024, 533);
		setMinimumSize(new Dimension(400, 300));
		setLocationRelativeTo(null);
		getContentPane().add(getPanel(), BorderLayout.NORTH);
		getContentPane().add(getPanel_1(), BorderLayout.CENTER);
		rellenarJugadoresLesionados();
		cargarPartidos();
	}

	private void cargarPartidos() {
		List<Partido> partidos = partidosService.getPartidosDisputados();
		DefaultTableModel tableModel = (DefaultTableModel) getTableLugar().getModel();
		tableModel.setRowCount(0);
		for (Partido partido: partidos) {
			Object[] rowData = {
	                partido.getEquipoLocal().getNombre(), 
	                partido.getEquipoVisitante().getNombre(),  
	                partido.getFecha(),
	                partido.getHora()
	            };
	            tableModel.addRow(rowData);  
		}
	}

	private void rellenarJugadoresLesionados() {
		DefaultTableModel tableModel = (DefaultTableModel) getTableJugadores().getModel();
		tableModel.setRowCount(0);
		for (Jugador jugador: partidosService.getJugadores()) {
			Object[] rowData = {
	                jugador.getDni(), 
	                jugador.getNombre(),  
	                jugador.getApellido()
	            };
	            tableModel.addRow(rowData);  
		}
	}
	
	private JPanel getPanel() {
		if (panel == null) {
			panel = new JPanel();
			panel.add(getLblTitulo());
		}
		return panel;
	}
	private JLabel getLblTitulo() {
		if (lblTitulo == null) {
			lblTitulo = new JLabel("Lesiones");
			lblTitulo.setFont(new Font("Tahoma", Font.PLAIN, 24));
		}
		return lblTitulo;
	}
	private JPanel getPanel_1() {
		if (panel_1 == null) {
			panel_1 = new JPanel();
			panel_1.setLayout(new CardLayout(0, 0));
			panel_1.add(getVentana1(), "ventana1");
		}
		return panel_1;
	}
	private JPanel getVentana1() {
		if (ventana1 == null) {
			ventana1 = new JPanel();
			ventana1.setLayout(new BorderLayout(0, 0));
			ventana1.add(getPanel_2(), BorderLayout.WEST);
			ventana1.add(getPanel_3(), BorderLayout.CENTER);
			ventana1.add(getPanel_11(), BorderLayout.EAST);
		}
		return ventana1;
	}
	private JPanel getPanel_2() {
		if (panel_2 == null) {
			panel_2 = new JPanel();
			panel_2.setLayout(new BorderLayout(0, 0));
			panel_2.add(getScrollPane());
			panel_2.add(getPanel_4(), BorderLayout.SOUTH);
			panel_2.add(getPanel_5(), BorderLayout.NORTH);
		}
		return panel_2;
	}
	private JScrollPane getScrollPane() {
		if (scrollPane == null) {
			scrollPane = new JScrollPane();
			scrollPane.setPreferredSize(new Dimension(300, 200));
			scrollPane.setViewportView(getTableJugadores());
		}
		return scrollPane;
	}
	private JTable getTableJugadores() {
		if (tableJugadores == null) {
			tableJugadores = new JTable();
			tableJugadores.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			tableJugadores.getTableHeader().setReorderingAllowed(false);
			tableJugadores.setPreferredScrollableViewportSize(new Dimension(600, 400));
			tableJugadores.setModel(new DefaultTableModel(
				new Object[][] {
				},
				new String[] {
					"DNI", "Nombre", "Apellido"
				}
			){
				 /**
				 * 
				 */
				private static final long serialVersionUID = 1L;

				@Override
				    public boolean isCellEditable(int row, int column) {
				        return false;  // Ninguna celda es editable
				    }
			});
		}
		return tableJugadores;
	}
	private JPanel getPanel_3() {
		if (panel_3 == null) {
			panel_3 = new JPanel();
			panel_3.setLayout(new GridLayout(5, 1, 0, 0));
			panel_3.add(getPanel_6());
			panel_3.add(getPanel_7());
			panel_3.add(getPanel_8());
			panel_3.add(getPanel_9());
			panel_3.add(getPanel_10());
		}
		return panel_3;
	}
	private JPanel getPanel_4() {
		if (panel_4 == null) {
			panel_4 = new JPanel();
			panel_4.add(getBtnSeleccionarJugador());
		}
		return panel_4;
	}
	private JButton getBtnSeleccionarJugador() {
		if (btnSeleccionarJugador == null) {
			btnSeleccionarJugador = new JButton("Selecionar Jugador");
			btnSeleccionarJugador.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					seleccionarJugador();
				}
			});
			btnSeleccionarJugador.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnSeleccionarJugador;
	}
	
	private void seleccionarJugador() {
		int index = getTableJugadores().getSelectedRow();
		if (index != -1) {
			Jugador jugador = partidosService.jugadorLesion(index);
			getLblJugadorAct().setText(jugador.getNombre() + " " + jugador.getApellido());
		}
	}
	
	private JPanel getPanel_5() {
		if (panel_5 == null) {
			panel_5 = new JPanel();
			panel_5.add(getLblTitulo2());
		}
		return panel_5;
	}
	private JLabel getLblTitulo2() {
		if (lblTitulo2 == null) {
			lblTitulo2 = new JLabel("Jugadores");
			lblTitulo2.setFont(new Font("Tahoma", Font.PLAIN, 18));
		}
		return lblTitulo2;
	}
	private JPanel getPanel_6() {
		if (panel_6 == null) {
			panel_6 = new JPanel();
		}
		return panel_6;
	}
	private JPanel getPanel_7() {
		if (panel_7 == null) {
			panel_7 = new JPanel();
			panel_7.setPreferredSize(new Dimension(80, 15));
			panel_7.add(getLblJugador_1());
			panel_7.add(getLblJugadorAct());
		}
		return panel_7;
	}
	private JPanel getPanel_8() {
		if (panel_8 == null) {
			panel_8 = new JPanel();
			panel_8.add(getLblJugador_1_1());
			panel_8.add(getLblProducidaEn());
		}
		return panel_8;
	}
	private JPanel getPanel_9() {
		if (panel_9 == null) {
			panel_9 = new JPanel();
			panel_9.setBorder(new TitledBorder(null, "Lesi\u00F3n", TitledBorder.LEADING, TitledBorder.TOP, null, null));
			panel_9.add(getScrollPaneArea());
		}
		return panel_9;
	}
	private JPanel getPanel_10() {
		if (panel_10 == null) {
			panel_10 = new JPanel();
			panel_10.add(getLabel_2());
			panel_10.add(getSpinnerTiempo());
		}
		return panel_10;
	}
	private JLabel getLabel_2() {
		if (lblTiempo == null) {
			lblTiempo = new JLabel("Tiempo en semanas:");
			lblTiempo.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblTiempo;
	}
	private JSpinner getSpinnerTiempo() {
		if (spinnerTiempo == null) {
			spinnerTiempo = new JSpinner();
			spinnerTiempo.setModel(new SpinnerNumberModel(Integer.valueOf(0), Integer.valueOf(0), null, Integer.valueOf(1)));
			spinnerTiempo.setPreferredSize(new Dimension(50, 20));
		}
		return spinnerTiempo;
	}
	private JPanel getPanel_11() {
		if (panel_11 == null) {
			panel_11 = new JPanel();
			panel_11.setLayout(new BorderLayout(0, 0));
			panel_11.add(getPanel_12(), BorderLayout.NORTH);
			panel_11.add(getPanel_13(), BorderLayout.CENTER);
			panel_11.add(getPanel_15(), BorderLayout.SOUTH);
		}
		return panel_11;
	}
	private JLabel getLblJugador_1() {
		if (lblJugador == null) {
			lblJugador = new JLabel("Jugador:");
			lblJugador.setPreferredSize(new Dimension(50, 13));
			lblJugador.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblJugador;
	}
	private JLabel getLblJugadorAct() {
		if (lblJugadorAct == null) {
			lblJugadorAct = new JLabel("");
			lblJugadorAct.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblJugadorAct;
	}
	private JPanel getPanel_12() {
		if (panel_12 == null) {
			panel_12 = new JPanel();
			panel_12.add(getLblLugar());
			panel_12.add(getComboBox_1());
		}
		return panel_12;
	}
	private JLabel getLblLugar() {
		if (lblLugar == null) {
			lblLugar = new JLabel("Lugar:");
			lblLugar.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblLugar;
	}
	private JComboBox<String> getComboBox_1() {
		if (comboBox == null) {
			comboBox = new JComboBox<String>();
			comboBox.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					String item = (String) comboBox.getSelectedItem();
					if (item.equals("Partido")) {
						formatoTablaPartidos();
						cargarPartidos();
					}else {
						formatoTablaEntrenamientos();
						cargarEntrenamientos();
					}
				}
			});
			comboBox.setModel(new DefaultComboBoxModel<String>(new String[] {"Partido", "Entrenamiento"}));
		}
		return comboBox;
	}
	
	private void cargarEntrenamientos() {
		List<String[]> entrenos = partidosService.entrenamientos();
		DefaultTableModel tableModel = (DefaultTableModel) getTableLugar().getModel();
		tableModel.setRowCount(0);
		for (String[] entreno: entrenos) {
			Object[] rowData = {
	                entreno[0], 
	                entreno[1],  
	                entreno[2],
	                entreno[3]
	            };
	            tableModel.addRow(rowData);  
		}
		
	}
	
	private void formatoTablaEntrenamientos() {
		DefaultTableModel tableModel = (DefaultTableModel) getTableLugar().getModel();
		tableModel.setRowCount(0);
		JTable table = getTableLugar();
		table.getTableHeader().setReorderingAllowed(false);
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"Equipo", "Instalación", "Fecha", "Hora"
			}
		){
			 /**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			@Override
			    public boolean isCellEditable(int row, int column) {
			        return false;  // Ninguna celda es editable
			    }
		});
		
	}
	private void formatoTablaPartidos() {
		DefaultTableModel tableModel = (DefaultTableModel) getTableLugar().getModel();
		tableModel.setRowCount(0);
		JTable table = getTableLugar();
		table.getTableHeader().setReorderingAllowed(false);
		scrollPane_1.setPreferredSize(new Dimension(350, 265));
		table.setPreferredScrollableViewportSize(new Dimension(600, 400));
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"Equipo local", "Equipo visitante", "Fecha", "Hora"
			}
		){
			 /**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			@Override
			    public boolean isCellEditable(int row, int column) {
			        return false;  // Ninguna celda es editable
			    }
		});
	}
	
	private JPanel getPanel_13() {
		if (panel_13 == null) {
			panel_13 = new JPanel();
			panel_13.setLayout(new BorderLayout(0, 0));
			panel_13.add(getScrollPane_1());
			panel_13.add(getPanel_14(), BorderLayout.SOUTH);
		}
		return panel_13;
	}
	private JScrollPane getScrollPane_1() {
		if (scrollPane_1 == null) {
			scrollPane_1 = new JScrollPane();
			scrollPane_1.setPreferredSize(new Dimension(300, 265));
			scrollPane_1.setViewportView(getTableLugar());
		}
		return scrollPane_1;
	}
	private JTable getTableLugar() {
		if (tableLugar == null) {
			tableLugar = new JTable();
			tableLugar.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			formatoTablaPartidos();
		}
		return tableLugar;
	}
	private JLabel getLblJugador_1_1() {
		if (lblLugarAct == null) {
			lblLugarAct = new JLabel("Producida en:");
			lblLugarAct.setPreferredSize(new Dimension(80, 13));
			lblLugarAct.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblLugarAct;
	}
	private JLabel getLblProducidaEn() {
		if (lblProducidaEn == null) {
			lblProducidaEn = new JLabel("");
			lblProducidaEn.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblProducidaEn;
	}
	private JPanel getPanel_14() {
		if (panel_14 == null) {
			panel_14 = new JPanel();
			panel_14.add(getBtnSeleccionarLugar());
		}
		return panel_14;
	}
	private JButton getBtnSeleccionarLugar() {
		if (btnSeleccionarLugar == null) {
			btnSeleccionarLugar = new JButton("Selecionar Lugar");
			btnSeleccionarLugar.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					seleccionarLugar();
				}
			});
			btnSeleccionarLugar.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnSeleccionarLugar;
	}
	
	private void seleccionarLugar() {
		String item = (String)getComboBox_1().getSelectedItem();
		if (item.equals("Partido")) {
			int index = getTableLugar().getSelectedRow();
			if (index != -1) {
				getLblProducidaEn().setText(item);
				Partido partido = partidosService.getPartidosDisputados().get(index);
				String cadena = "<html>" 
		                + partido.getEquipoLocal().getNombre() + " vs " + partido.getEquipoVisitante().getNombre() + "<br>"
		                + " Fecha: " +partido.getFecha().toString() + " Hora: " + partido.getHora() 
		                + "</html>";
				getLblProducidaEn().setText(cadena);
			}
		}else {
			int index = getTableLugar().getSelectedRow();
			if (index != -1) {
				getLblProducidaEn().setText(item);
				String[] entreno = partidosService.getEntrenos().get(index);
				String cadena = "<html>" 
		                + entreno[0] + "  Instalación: " + entreno[1] + "<br>" 
		                + "Fecha: " + entreno[2] + " Hora: " + entreno[3] 
		                + "</html>";
				getLblProducidaEn().setText(cadena);
			}
		}
	}
	
	private JPanel getPanel_15() {
		if (panel_15 == null) {
			panel_15 = new JPanel();
			panel_15.add(getBtnRegistrar());
			panel_15.add(getBtnSalir());
		}
		return panel_15;
	}
	private JButton getBtnRegistrar() {
		if (btnRegistrar == null) {
			btnRegistrar = new JButton("Registrar");
			btnRegistrar.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					grabarLesion();
				}
			});
			btnRegistrar.setBackground(Color.GREEN);
			btnRegistrar.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnRegistrar;
	}
	
	private void grabarLesion() {
		if (comprobarCampos()) {
			partidosService.grabarLesion(getLblProducidaEn().getText().replaceAll("<[^>]*>", ""), (int)getSpinnerTiempo().getValue()
					, getTextArea().getText());
			JOptionPane.showMessageDialog(null, "Los datos se han registrado con éxito");
			partidosService.inicializar();
			inicializarInterfaz();
		}
	}
	
	private void inicializarInterfaz() {
		getLblProducidaEn().setText("");
		getTextArea().setText("");
		getSpinnerTiempo().setValue(0);
		getLblJugadorAct().setText("");
		rellenarJugadoresLesionados();
		cargarPartidos();
		getComboBox_1().setSelectedIndex(0);
	}

	private boolean comprobarCampos() {
		if (!getLblProducidaEn().getText().isBlank() &&
				!getLblJugadorAct().getText().isBlank() &&
				(int) getSpinnerTiempo().getValue() != 0 &&
				!getTextArea().getText().isBlank()) {
				return true;
		} else {
			JOptionPane.showMessageDialog(null, "Rellene los datos correctamente", "error", JOptionPane.ERROR_MESSAGE);
			return false;
		}
	}

	private JButton getBtnSalir() {
		if (btnSalir == null) {
			btnSalir = new JButton("Salir");
			btnSalir.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnSalir;
	}
	
	private JScrollPane getScrollPaneArea() {
		if (scrollArea == null) {
			scrollArea = new JScrollPane();
			scrollArea.setPreferredSize(new Dimension(320, 60));
			scrollArea.setViewportView(getTextArea());
		}
		return scrollArea;
	}
	
	private JTextArea getTextArea() {
		if (textArea == null) {
			textArea = new JTextArea();
			textArea.setLineWrap(true);
			textArea.setWrapStyleWord(true);
			textArea.setPreferredSize(new Dimension(320, 60));
			textArea.setBorder(new LineBorder(new Color(0, 0, 0)));
		}
		return textArea;
	}
}
