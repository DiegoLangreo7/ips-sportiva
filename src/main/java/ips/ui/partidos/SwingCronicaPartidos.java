package ips.ui.partidos;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;

import javax.swing.ButtonGroup;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.border.TitledBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import ips.model.Jugador;
import ips.model.Partido;
import ips.service.NoticiasService;
import ips.service.PartidosService;

public class SwingCronicaPartidos extends JDialog {

	private static final long serialVersionUID = 1L;
	private JPanel panel;
	private JLabel lblTitulo;
	private JPanel panelCard;
	private JPanel ventana1;
	private JPanel panel_2;
	private JScrollPane scrollPane;
	private JTable partidos;
	private JPanel panel_4;
	private JButton btnSiguiente;
	private JPanel panel_5;
	private JLabel lblTitulo2;
	private JPanel ventana2;
	private JPanel panel_10;
	private JScrollPane scrollPane_1;
	private JTable tableJugadores;
	private JPanel panel_11;
	private JPanel panel_12;
	private JPanel panelAmonestaciones;
	private PartidosService partidosService;
	private JPanel panel_21;
	private JPanel panel_22;
	private JButton btnSeleccionaJugador;
	private JPanel panel_23;
	private JScrollPane scrollPaneEvento;
	private JTable tableEventos;
	private JPanel panelGoles;
	private JPanel panel_14;
	private JPanel panel_15;
	private JLabel lblMinuto;
	private JSpinner spinnerMinutoGol;
	private JLabel lblAsistencia;
	private JComboBox<String> comboBox;
	private JPanel panel_13;
	private JButton btnRegistrarGol;
	private JPanel panel_16;
	private JPanel panel_17;
	private JPanel panel_18;
	private JRadioButton rdbtnAmarilla;
	private JRadioButton rdbtnRoja;
	private JButton btnRegistrarAmonestacion;
	private JLabel lblMinutoAmonestacion;
	private JSpinner spinnerMinutoAmonestacion;
	private JPanel panelLesionesMinutos;
	private JPanel panel_24;
	private JPanel panel_25;
	private JLabel lblMinutoLesion;
	private JSpinner spinnerMinutoLesion;
	private JButton btnRegistrarLesion;
	private JPanel panel_26;
	private JLabel lblJugador;
	private JTextField tfJugador;
	private JButton btnAtras;
	private JButton btnAtrasPartido;
	private NoticiasService noticiasService;
	private JLabel lblMinutosJugados;
	private JSpinner spinnerMinutos;
	private JButton btnRegistrarMinutos;
	private final ButtonGroup buttonGroup = new ButtonGroup();
	private JPanel panel_1;
	private JTextField tfResultado;
	private JLabel lblResultado;
	private JLabel lblGolesContra;
	private JSpinner spinnerGolesContra;
	private JButton btnConfirmar;
	private boolean eliminar = true;
	private boolean inicio = false;


	/**
	 * Create the dialog.
	 */
	public SwingCronicaPartidos(PartidosService partidosService, NoticiasService noticiasService) {
		this.noticiasService = noticiasService;
		this.partidosService = partidosService;
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 1125, 564);
		setMinimumSize(new Dimension(400, 300));
		setLocationRelativeTo(null);
		getContentPane().add(getPanel(), BorderLayout.NORTH);
		getContentPane().add(getPanelCard(), BorderLayout.CENTER);
		partidosService.inicializar();
		rellenarPartidosDisputados();
		addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
            	if (eliminar && inicio) {
                    eliminarRegistro();
            	}
            }
        });
	}
	
	private void eliminarRegistro() {
		partidosService.eliminarRegistros();
	}

	private void rellenarPartidosDisputados() {
		DefaultTableModel tableModel = (DefaultTableModel) getTablePartidos().getModel();
		tableModel.setRowCount(0);
		for (Partido partido: partidosService.getPartidosDisputadosCronica()) {
			Object[] rowData = {
	                partido.getEquipoLocal().getNombre(), 
	                partido.getEquipoVisitante().getNombre(),  
	                partido.getFecha(),
	                partido.getHora()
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
			lblTitulo = new JLabel("Crónica del Partido");
			lblTitulo.setFont(new Font("Tahoma", Font.PLAIN, 24));
		}
		return lblTitulo;
	}
	private JPanel getPanelCard() {
		if (panelCard == null) {
			panelCard = new JPanel();
			panelCard.setLayout(new CardLayout(0, 0));
			panelCard.add(getVentana1(), "ventana1");
			panelCard.add(getVentana2(), "ventana2");
		}
		return panelCard;
	}
	private JPanel getVentana1() {
		if (ventana1 == null) {
			ventana1 = new JPanel();
			ventana1.setLayout(new BorderLayout(0, 0));
			ventana1.add(getPanel_2(), BorderLayout.CENTER);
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
			scrollPane.setPreferredSize(new Dimension(550, 200));
			scrollPane.setViewportView(getTablePartidos());
		}
		return scrollPane;
	}
	private JTable getTablePartidos() {
		if (partidos == null) {
			partidos = new JTable();
			partidos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			partidos.getTableHeader().setReorderingAllowed(false);
			partidos.setPreferredScrollableViewportSize(new Dimension(600, 400));
			partidos.setModel(new DefaultTableModel(
				new Object[][] {
				},
				new String[] {
					"Equipo Local", "Equipo Visitante", "Fecha", "Hora"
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
			DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
			centerRenderer.setHorizontalAlignment(JLabel.CENTER);
			getTablePartidos().getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
			getTablePartidos().getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
			getTablePartidos().getColumnModel().getColumn(2).setCellRenderer(centerRenderer);
			getTablePartidos().getColumnModel().getColumn(3).setCellRenderer(centerRenderer);
		}
		return partidos;
	}
	private JPanel getPanel_4() {
		if (panel_4 == null) {
			panel_4 = new JPanel();
			panel_4.add(getBtnSiguiente());
			panel_4.add(getBtnAtras());
		}
		return panel_4;
	}
	private JButton getBtnSiguiente() {
		if (btnSiguiente == null) {
			btnSiguiente = new JButton("Siguiente");
			btnSiguiente.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					seleccionarPartido();
					rellenarTablaJugadores();
					rellenarComboJugadores();
					CardLayout cl = (CardLayout) (getPanelCard().getLayout());
			        cl.show(panelCard, "ventana2");
				}
			});
			btnSiguiente.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnSiguiente;
	}
	private void rellenarComboJugadores() {
		List<Jugador> jugadores = partidosService.getPartidoSeleccionado().getEquipoLocal().getJugadores();
		String[] jugadoresArray = procesarLista(jugadores);
		JComboBox<String> combo = getComboBox();
		combo.setModel(new DefaultComboBoxModel<String>(jugadoresArray));
	}
	
	public void seleccionarPartido() {
		 int filaSeleccionada = getTablePartidos().getSelectedRow(); 
		 if (filaSeleccionada != -1) {
			 partidosService.partidoSeleccionado(filaSeleccionada);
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
			lblTitulo2 = new JLabel("Partidos Disputados");
			lblTitulo2.setFont(new Font("Tahoma", Font.PLAIN, 18));
		}
		return lblTitulo2;
	}
	
	private void rellenarTablaJugadores() {
		DefaultTableModel tableModel = (DefaultTableModel) getTableJugadores().getModel();
		tableModel.setRowCount(0);
		for (Jugador jugador: partidosService.getPartidoSeleccionado().getEquipoLocal().getJugadores()) {
			Object[] rowData = {
	                jugador.getDni(),
	                jugador.getNombre(), 
	                jugador.getApellido() 
	            };
	            tableModel.addRow(rowData);  
		}
	}
	private JPanel getVentana2() {
		if (ventana2 == null) {
			ventana2 = new JPanel();
			ventana2.setLayout(new BorderLayout(0, 0));
			ventana2.add(getPanel_10(), BorderLayout.WEST);
			ventana2.add(getPanel_12(), BorderLayout.CENTER);
			ventana2.add(getPanel_23(), BorderLayout.EAST);
		}
		return ventana2;
	}
	private JPanel getPanel_10() {
		if (panel_10 == null) {
			panel_10 = new JPanel();
			panel_10.setLayout(new BorderLayout(0, 0));
			panel_10.add(getScrollPane_1());
			panel_10.add(getPanel_11(), BorderLayout.SOUTH);
		}
		return panel_10;
	}
	private JScrollPane getScrollPane_1() {
		if (scrollPane_1 == null) {
			scrollPane_1 = new JScrollPane();
			scrollPane_1.setPreferredSize(new Dimension(550, 200));
			scrollPane_1
			.setViewportView(getTableJugadores());
		}
		return scrollPane_1;
	}
	private JTable getTableJugadores() {
		if (tableJugadores == null) {
			tableJugadores = new JTable();
			tableJugadores.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			tableJugadores.getTableHeader().setReorderingAllowed(false);
			tableJugadores.setModel(new DefaultTableModel(
				new Object[][] {
				},
				new String[] {
					"DNI", "Nombre", "Apellidos"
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
	private JPanel getPanel_11() {
		if (panel_11 == null) {
			panel_11 = new JPanel();
			panel_11.setLayout(new GridLayout(0, 2, 0, 0));
			panel_11.add(getPanel_21());
			panel_11.add(getPanel_22());
		}
		return panel_11;
	}
	private JPanel getPanel_12() {
		if (panel_12 == null) {
			panel_12 = new JPanel();
			panel_12.setLayout(new GridLayout(3, 1, 0, 0));
			panel_12.add(getPanelLesionesMinutos());
			panel_12.add(getPanelGoles());
			panel_12.add(getPanelAmonestaciones());
		}
		return panel_12;
	}
	private JPanel getPanelAmonestaciones() {
		if (panelAmonestaciones == null) {
			panelAmonestaciones = new JPanel();
			panelAmonestaciones.setBorder(new TitledBorder(null, "Amonestaciones", TitledBorder.LEADING, TitledBorder.TOP, null, null));
			panelAmonestaciones.setLayout(new GridLayout(3, 1, 0, 0));
			panelAmonestaciones.add(getPanel_17());
			panelAmonestaciones.add(getPanel_18());
			panelAmonestaciones.add(getPanel_16());
		}
		return panelAmonestaciones;
	}
	
	private JPanel getPanel_21() {
		if (panel_21 == null) {
			panel_21 = new JPanel();
			panel_21.add(getBtnSeleccionaJugador_1());
			panel_21.add(getBtnSeleccionaJugador_1_1());
		}
		return panel_21;
	}
	private JPanel getPanel_22() {
		if (panel_22 == null) {
			panel_22 = new JPanel();
			FlowLayout flowLayout = (FlowLayout) panel_22.getLayout();
			flowLayout.setAlignment(FlowLayout.LEFT);
			flowLayout.setVgap(10);
			panel_22.add(getLblJugador());
			panel_22.add(getTfJugador());
		}
		return panel_22;
	}
	private JButton getBtnSeleccionaJugador_1() {
		if (btnSeleccionaJugador == null) {
			btnSeleccionaJugador = new JButton("Seleccionar Jugador");
			btnSeleccionaJugador.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					seleccionarJugador();
				}
			});
			btnSeleccionaJugador.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnSeleccionaJugador;
	}
	
	private void seleccionarJugador() {
		int index = getTableJugadores().getSelectedRow();
		if (index != -1) {
			inicializarSpinners();
			Jugador jugador = partidosService.jugadorSeleccionado(index);
			int minutos = partidosService.getMinutos();
			if (minutos == -1) {
				getBtnRegistrarMinutos().setEnabled(true);
				getBtnRegistrarGol().setEnabled(false);
				getBtnRegistrarAmonestacion().setEnabled(false);
				getBtnRegistrarLesion().setEnabled(false);
			} else {
				getBtnRegistrarMinutos().setEnabled(false);
				getSpinnerMinutos().setValue(minutos);
				getBtnRegistrarGol().setEnabled(true);
				getBtnRegistrarAmonestacion().setEnabled(true);
				getBtnRegistrarLesion().setEnabled(true);
			}
			getTfJugador().setText(jugador.getNombre() + " " + jugador.getApellido());
		}
	}
	private JPanel getPanel_23() {
		if (panel_23 == null) {
			panel_23 = new JPanel();
			panel_23.setLayout(new BorderLayout(0, 0));
			panel_23.add(getScrollPaneEvento());
			panel_23.add(getPanel_26(), BorderLayout.SOUTH);
			panel_23.add(getPanel_1(), BorderLayout.NORTH);
		}
		return panel_23;
	}
	private JScrollPane getScrollPaneEvento() {
		if (scrollPaneEvento == null) {
			scrollPaneEvento = new JScrollPane();
			scrollPaneEvento.setPreferredSize(new Dimension(300, 400));
			scrollPaneEvento.setViewportView(getTableEventos());
		}
		return scrollPaneEvento;
	}
	private JTable getTableEventos() {
		if (tableEventos == null) {
			tableEventos = new JTable();
			tableEventos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			tableEventos.getTableHeader().setReorderingAllowed(false);
			tableEventos.setModel(new DefaultTableModel(
				new Object[][] {
				},
				new String[] {
					"Minuto", "Evento"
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
		return tableEventos;
	}
	private JPanel getPanelGoles() {
		if (panelGoles == null) {
			panelGoles = new JPanel();
			panelGoles.setBorder(new TitledBorder(null, "Goles", TitledBorder.LEADING, TitledBorder.TOP, null, null));
			panelGoles.setLayout(new GridLayout(3, 2, 0, 0));
			panelGoles.add(getPanel_15());
			panelGoles.add(getPanel_14());
			panelGoles.add(getPanel_13());
		}
		return panelGoles;
	}
	private JPanel getPanel_14() {
		if (panel_14 == null) {
			panel_14 = new JPanel();
			panel_14.add(getLblMinuto());
			panel_14.add(getSpinnerMinutoGol());
		}
		return panel_14;
	}
	private JPanel getPanel_15() {
		if (panel_15 == null) {
			panel_15 = new JPanel();
			panel_15.add(getLblAsistencia());
			panel_15.add(getComboBox());
		}
		return panel_15;
	}
	private JLabel getLblMinuto() {
		if (lblMinuto == null) {
			lblMinuto = new JLabel("Minuto:");
		}
		return lblMinuto;
	}
	private JSpinner getSpinnerMinutoGol() {
		if (spinnerMinutoGol == null) {
			spinnerMinutoGol = new JSpinner();
			spinnerMinutoGol.setModel(new SpinnerNumberModel(Integer.valueOf(0), Integer.valueOf(0), null, Integer.valueOf(1)));
			spinnerMinutoGol.setPreferredSize(new Dimension(40, 20));
		}
		return spinnerMinutoGol;
	}
	private JLabel getLblAsistencia() {
		if (lblAsistencia == null) {
			lblAsistencia = new JLabel("Asistencia:");
		}
		return lblAsistencia;
	}
	private JComboBox<String> getComboBox() {
		if (comboBox == null) {
			comboBox = new JComboBox<String>();
		}
		return comboBox;
	}
	
	private String[] procesarLista(List<Jugador> jugadores) {
		String[] jugadoresArray = new String[jugadores.size()];
		int i = 0;
		for (Jugador j: jugadores) {
			jugadoresArray[i] = j.getNombre() + " " + j.getApellido();
			i++;
		}
		return jugadoresArray;
	}

	private JPanel getPanel_13() {
		if (panel_13 == null) {
			panel_13 = new JPanel();
			panel_13.add(getBtnRegistrarGol());
		}
		return panel_13;
	}
	private JButton getBtnRegistrarGol() {
		if (btnRegistrarGol == null) {
			btnRegistrarGol = new JButton("Registrar");
			btnRegistrarGol.setEnabled(false);
			btnRegistrarGol.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					registrarGolAsistencia();
				}
			});
		}
		return btnRegistrarGol;
	}
	
	private boolean comprobarMinuto(int minuto) {
		DefaultTableModel model =  (DefaultTableModel) getTableEventos().getModel();
		if (model.getRowCount() > 0 ) {
			int ultimoMinuto = (int) model.getValueAt(model.getRowCount()-1, 0);
			if (ultimoMinuto > minuto) {
				JOptionPane.showMessageDialog(null, "Tienes que añadir un evento minutos después de otro evento", "error", JOptionPane.ERROR_MESSAGE);
				return false;
			}
		}
		return true;
	}
	
	private void registrarGolAsistencia() {
	    int minuto = (int) getSpinnerMinutoGol().getValue();
	    int asistenteIndex = getComboBox().getSelectedIndex();
	    String goleador = getTfJugador().getText();
	    
	    if (!partidosService.puedoInsertarEvento(minuto)) {
	    	return;
	    }

	    if (!comprobarMinuto(minuto)) {
	        return;
	    }

	    String asistente = (String) getComboBox().getSelectedItem();

	    if (!validarJugador(partidosService.getIndexJugadorSeleccionado(), goleador, minuto)) {
	        return;
	    }

	    if (!asistente.equals(goleador)) {
	        if (!validarJugador(asistenteIndex, asistente, minuto)) {
	            return;
	        }
	        registroAsistente(minuto, asistenteIndex, asistente, goleador);
	    }
	    else {
		    registrarEvento("Gol", goleador, minuto);
	    }
	}

	private void registroAsistente(int minuto, int asistenteIndex, String asistente, String goleador) {
		if (!partidosService.getEstadisticasJugador(asistenteIndex)) {
			JSpinner spinnerMinutos = new JSpinner(new SpinnerNumberModel(0, 0, 90, 1));
			spinnerMinutos.setPreferredSize(new Dimension(60, 30));
			
			// Crear el panel que contiene el spinner
			JPanel panel = new JPanel();
			panel.setLayout(new BorderLayout());
			panel.add(new JLabel("Minutos jugados por el asistente:"), BorderLayout.NORTH);
			panel.add(spinnerMinutos, BorderLayout.CENTER);

			// Mostrar el JOptionPane
			int option = JOptionPane.showOptionDialog(
			    null, 
			    panel, 
			    "Registrar Minutos", 
			    JOptionPane.OK_CANCEL_OPTION, 
			    JOptionPane.PLAIN_MESSAGE, 
			    null, 
			    new Object[]{"Registrar", "Cancelar"}, 
			    "Registrar"
			);

			// Procesar la opción seleccionada
			if (option == JOptionPane.OK_OPTION) {
			    int minutos = (int) spinnerMinutos.getValue();
			    if ((int)getSpinnerMinutoGol().getValue() <= minutos) {
			    	if (partidosService.insertarAsistencia(asistenteIndex, minuto, minutos)){
					    rellenarTablaEvento("Asistencia: " + asistente, minuto);
						getBtnConfirmar().setEnabled(true);
					    registrarEvento("Gol", goleador, minuto);
					}
			    } else {
					JOptionPane.showMessageDialog(null, "El jugador asistente tendrá que jugar más minutos", "error", JOptionPane.ERROR_MESSAGE);
			    }
				
			}
		} else {
			if (partidosService.insertarAsistencia(asistenteIndex, minuto, 0)) {
			    rellenarTablaEvento("Asistencia: " + asistente, minuto);
				getBtnConfirmar().setEnabled(true);
			    registrarEvento("Gol", goleador, minuto);
			}
		}
		
		
	}

	private boolean validarJugador(int jugadorIndex, String jugadorNombre, int minuto) {
	    if (partidosService.expulsado(jugadorIndex)) {
	        JOptionPane.showMessageDialog(null, 
	            jugadorNombre + " esta expulsado", 
	            "error", 
	            JOptionPane.ERROR_MESSAGE);
	        return false;
	    }

	    if (lesionJugador(jugadorIndex)) {
	        JOptionPane.showMessageDialog(null, 
	        	jugadorNombre + " está lesionado", 
	            "error", 
	            JOptionPane.ERROR_MESSAGE);
	        return false;
	    }

	    return true;
	}

	private void registrarEvento(String tipo, String jugador, int minuto) {
	    if (partidosService.puedoInsertarEvento(minuto)) {
	    	partidosService.insertarEvento(minuto, tipo);
		    rellenarTablaEvento(tipo + ": " + jugador, minuto);
			getBtnConfirmar().setEnabled(true);
			actualizarResultado();
	    }
	}

	private void actualizarResultado() {
	    String[] resultado = getTfResultado().getText().split(" a ");
	    int gol = Integer.parseInt(resultado[0]) + 1;
	    getTfResultado().setText(gol + " a " + resultado[1]);
	}

	
	private boolean lesionJugador(int index) {
		return partidosService.lesionJugador(index);
	}

	private void rellenarTablaEvento(String evento, int minuto) {
		DefaultTableModel tableModel = (DefaultTableModel) getTableEventos().getModel();
		Object[] rowData = {
				minuto,
				evento
            };
		tableModel.addRow(rowData);
		}

	private JPanel getPanel_16() {
		if (panel_16 == null) {
			panel_16 = new JPanel();
			panel_16.add(getBtnRegistrarAmonestacion());
		}
		return panel_16;
	}
	private JPanel getPanel_17() {
		if (panel_17 == null) {
			panel_17 = new JPanel();
			FlowLayout flowLayout = (FlowLayout) panel_17.getLayout();
			flowLayout.setVgap(-5);
			flowLayout.setHgap(0);
			panel_17.setBorder(new TitledBorder(null, "Tipo", TitledBorder.LEADING, TitledBorder.TOP, null, null));
			panel_17.add(getRdbtnAmarilla());
			panel_17.add(getRdbtnRoja());
		}
		return panel_17;
	}
	private JPanel getPanel_18() {
		if (panel_18 == null) {
			panel_18 = new JPanel();
			panel_18.add(getLblMinutoAmonestacion());
			panel_18.add(getSpinnerMinutoAmonestacion());
		}
		return panel_18;
	}
	private JRadioButton getRdbtnAmarilla() {
		if (rdbtnAmarilla == null) {
			rdbtnAmarilla = new JRadioButton("Amarilla");
			rdbtnAmarilla.setSelected(true);
			buttonGroup.add(rdbtnAmarilla);
		}
		return rdbtnAmarilla;
	}
	private JRadioButton getRdbtnRoja() {
		if (rdbtnRoja == null) {
			rdbtnRoja = new JRadioButton("Roja");
			buttonGroup.add(rdbtnRoja);
		}
		return rdbtnRoja;
	}
	private JButton getBtnRegistrarAmonestacion() {
		if (btnRegistrarAmonestacion == null) {
			btnRegistrarAmonestacion = new JButton("Registrar");
			btnRegistrarAmonestacion.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					registrarAmonestacion();
				}
			});
			btnRegistrarAmonestacion.setEnabled(false);
		}
		return btnRegistrarAmonestacion;
	}
	
	private void registrarAmonestacion() {
		Jugador jugador = partidosService.getJugadorSeleccionado();
		int minuto = (int) getSpinnerMinutoAmonestacion().getValue();
		if (comprobarMinuto(minuto)) {
			if (validarJugador(partidosService.getIndexJugadorSeleccionado(), jugador.getNombre() + " " + jugador.getApellido(), minuto)) {
				if (rdbtnAmarilla.isSelected() && partidosService.dobleAmarilla()) {
					if ((int)getSpinnerMinutos().getValue() <= minuto) {
						if (partidosService.puedoInsertarEvento(minuto)) {
							partidosService.insertarEvento(minuto, "Doble Amarilla");
							partidosService.insertarEvento(minuto, "Roja");
							rellenarTablaEvento("Doble Amarilla: " + jugador.getNombre() + " " + jugador.getApellido()
							, minuto);
							rellenarTablaEvento("Roja: " + jugador.getNombre() + " " + jugador.getApellido()
							, minuto);
							getBtnConfirmar().setEnabled(true);
						}
					} else {
						JOptionPane.showMessageDialog(null, "El jugador ha estado mas tiempo en el terreno de juego", "error", JOptionPane.ERROR_MESSAGE);
					}
					
				} else if (rdbtnRoja.isSelected()) {
					if ((int)getSpinnerMinutos().getValue() <= minuto) {
						if (partidosService.puedoInsertarEvento(minuto)) {
							partidosService.insertarEvento(minuto, "Roja");
							rellenarTablaEvento("Roja: " + jugador.getNombre() + " " + jugador.getApellido()
							, minuto);
							getBtnConfirmar().setEnabled(true);
						}
					} else {
						JOptionPane.showMessageDialog(null, "El jugador ha estado mas tiempo en el terreno de juego", "error", JOptionPane.ERROR_MESSAGE);
					}
				}
				
				else {
					if (partidosService.puedoInsertarEvento(minuto)) {
						rellenarTablaEvento("Amarilla: " + jugador.getNombre() + " " + jugador.getApellido()
						, (int) getSpinnerMinutoAmonestacion().getValue());
						partidosService.insertarEvento(minuto, "Amarilla");
						getBtnConfirmar().setEnabled(true);
					}
				}
			}
		}
	}
	
	private JLabel getLblMinutoAmonestacion() {
		if (lblMinutoAmonestacion == null) {
			lblMinutoAmonestacion = new JLabel("Minuto:");
		}
		return lblMinutoAmonestacion;
	}
	private JSpinner getSpinnerMinutoAmonestacion() {
		if (spinnerMinutoAmonestacion == null) {
			spinnerMinutoAmonestacion = new JSpinner();
			spinnerMinutoAmonestacion.setModel(new SpinnerNumberModel(Integer.valueOf(0), Integer.valueOf(0), null, Integer.valueOf(1)));
			spinnerMinutoAmonestacion.setPreferredSize(new Dimension(40, 20));
		}
		return spinnerMinutoAmonestacion;
	}
	private JPanel getPanelLesionesMinutos() {
		if (panelLesionesMinutos == null) {
			panelLesionesMinutos = new JPanel();
			panelLesionesMinutos.setLayout(new GridLayout(2, 1, 0, 0));
			panelLesionesMinutos.add(getPanel_25());
			panelLesionesMinutos.add(getPanel_24());
		}
		return panelLesionesMinutos;
	}
	private JPanel getPanel_24() {
		if (panel_24 == null) {
			panel_24 = new JPanel();
			panel_24.setBorder(new TitledBorder(null, "Lesiones", TitledBorder.LEADING, TitledBorder.TOP, null, null));
			panel_24.add(getLblMinutoLesion());
			panel_24.add(getSpinnerMinutoLesion());
			panel_24.add(getBtnRegistrarLesion());
		}
		return panel_24;
	}
	private JPanel getPanel_25() {
		if (panel_25 == null) {
			panel_25 = new JPanel();
			panel_25.setBorder(new TitledBorder(null, "Minutos", TitledBorder.LEADING, TitledBorder.TOP, null, null));
			panel_25.add(getLblMinutosJugados());
			panel_25.add(getSpinnerMinutos());
			panel_25.add(getBtnRegistrarMinutos());
		}
		return panel_25;
	}
	private JLabel getLblMinutoLesion() {
		if (lblMinutoLesion == null) {
			lblMinutoLesion = new JLabel("Minuto:");
		}
		return lblMinutoLesion;
	}
	private JSpinner getSpinnerMinutoLesion() {
		if (spinnerMinutoLesion == null) {
			spinnerMinutoLesion = new JSpinner();
			spinnerMinutoLesion.setModel(new SpinnerNumberModel(Integer.valueOf(0), Integer.valueOf(0), null, Integer.valueOf(1)));
			spinnerMinutoLesion.setPreferredSize(new Dimension(40, 20));
		}
		return spinnerMinutoLesion;
	}
	private JButton getBtnRegistrarLesion() {
		if (btnRegistrarLesion == null) {
			btnRegistrarLesion = new JButton("Registrar");
			btnRegistrarLesion.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					registrarLesion();
				}
			});
			btnRegistrarLesion.setEnabled(false);
		}
		return btnRegistrarLesion;
	}
	
	private void registrarLesion() {
		Jugador jugador = partidosService.getJugadorSeleccionado();
		int minuto = (int)getSpinnerMinutoLesion().getValue();
		if (comprobarMinuto(minuto)) {
			if (validarJugador(partidosService.getIndexJugadorSeleccionado(), jugador.getNombre() + " " + jugador.getApellido(), minuto)) {
				if ((int)getSpinnerMinutos().getValue() <= minuto) {
					if (partidosService.puedoInsertarEvento(minuto)) {
						partidosService.insertarEvento(minuto, "Lesion");
						getBtnConfirmar().setEnabled(true);
						rellenarTablaEvento("Lesion: " + getTfJugador().getText(), minuto);
					}
				} else {
					JOptionPane.showMessageDialog(null, "El jugador ha estado mas tiempo en el terreno de juego", "error", JOptionPane.ERROR_MESSAGE);
				}	
			}
		}	
	}
	
	private JPanel getPanel_26() {
		if (panel_26 == null) {
			panel_26 = new JPanel();
			panel_26.add(getBtnConfirmar());
		}
		return panel_26;
	}
	private JLabel getLblJugador() {
		if (lblJugador == null) {
			lblJugador = new JLabel("Jugador:");
			lblJugador.setPreferredSize(new Dimension(50, 13));
			lblJugador.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblJugador;
	}
	private JTextField getTfJugador() {
		if (tfJugador == null) {
			tfJugador = new JTextField();
			tfJugador.setEditable(false);
			tfJugador.setColumns(10);
		}
		return tfJugador;
	}
	private JButton getBtnAtras() {
		if (btnAtras == null) {
			btnAtras = new JButton("Atras");
			btnAtras.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					int value = JOptionPane.showConfirmDialog(null, "¿Está seguro de salir?\nVolverá al menú principal");
					if(value==JOptionPane.OK_OPTION)
						dispose();
				}
			});
			btnAtras.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnAtras;
	}
	private JButton getBtnSeleccionaJugador_1_1() {
		if (btnAtrasPartido == null) {
			btnAtrasPartido = new JButton("Atras");
			btnAtrasPartido.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					salir();
				}
			});
			btnAtrasPartido.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnAtrasPartido;
	}
	
	private void salir() {
		inicializarInterfaz();
		CardLayout cl = (CardLayout) (getPanelCard().getLayout());
        cl.show(panelCard, "ventana1");
	}
	
	private JLabel getLblMinutosJugados() {
		if (lblMinutosJugados == null) {
			lblMinutosJugados = new JLabel("Minutos Jugados:");
		}
		return lblMinutosJugados;
	}
	private JSpinner getSpinnerMinutos() {
		if (spinnerMinutos == null) {
			spinnerMinutos = new JSpinner();
			spinnerMinutos.setModel(new SpinnerNumberModel(Integer.valueOf(0), Integer.valueOf(0), null, Integer.valueOf(1)));
			spinnerMinutos.setPreferredSize(new Dimension(40, 20));
		}
		return spinnerMinutos;
	}
	private JButton getBtnRegistrarMinutos() {
		if (btnRegistrarMinutos == null) {
			btnRegistrarMinutos = new JButton("Registrar");
			btnRegistrarMinutos.setEnabled(false);
			btnRegistrarMinutos.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					registrarMinutos();
				}
			});
		}
		return btnRegistrarMinutos;
	}
	
	private void registrarMinutos() {
		int minutos = (int) getSpinnerMinutos().getValue();
		partidosService.registrarMinutos(minutos);
		getBtnRegistrarGol().setEnabled(true);
		getBtnRegistrarAmonestacion().setEnabled(true);
		getBtnRegistrarLesion().setEnabled(true);
		getBtnConfirmar().setEnabled(true);
		getBtnRegistrarMinutos().setEnabled(false);
		inicio = true;
	}
	private JPanel getPanel_1() {
		if (panel_1 == null) {
			panel_1 = new JPanel();
			panel_1.add(getLblResultado_1());
			panel_1.add(getTfResultado());
			panel_1.add(getLblGolesContra_1());
			panel_1.add(getSpinnerGolesContra());
		}
		return panel_1;
	}
	private JTextField getTfResultado() {
		if (tfResultado == null) {
			tfResultado = new JTextField();
			tfResultado.setFont(new Font("Tahoma", Font.PLAIN, 12));
			tfResultado.setText("0 a 0");
			tfResultado.setEditable(false);
			tfResultado.setColumns(5);
		}
		return tfResultado;
	}
	private JLabel getLblResultado_1() {
		if (lblResultado == null) {
			lblResultado = new JLabel("Resultado:");
			lblResultado.setPreferredSize(new Dimension(60, 13));
			lblResultado.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblResultado;
	}
	private JLabel getLblGolesContra_1() {
		if (lblGolesContra == null) {
			lblGolesContra = new JLabel("Goles en contra:");
			lblGolesContra.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblGolesContra;
	}
	private JSpinner getSpinnerGolesContra() {
		if (spinnerGolesContra == null) {
			spinnerGolesContra = new JSpinner();
			spinnerGolesContra.setModel(new SpinnerNumberModel(Integer.valueOf(0), Integer.valueOf(0), null, Integer.valueOf(1)));
			spinnerGolesContra.addChangeListener(new ChangeListener() {
				@Override
				public void stateChanged(ChangeEvent e) {
					int goles = (int) spinnerGolesContra.getValue();
					String[] resultado = getTfResultado().getText().split(" a ");
					getTfResultado().setText(resultado[0] + " a " + goles);
					
				}
			});
		}
		return spinnerGolesContra;
	}
	
	
	private JButton getBtnConfirmar() {
		if (btnConfirmar == null) {
			btnConfirmar = new JButton("Confirmar");
			btnConfirmar.setEnabled(false);
			btnConfirmar.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					grabarDatos();
				}
			});
		}
		return btnConfirmar;
	}
	
	private void grabarDatos() {
		grabarNotica();
		String[] resultado = getTfResultado().getText().split(" a ");
		partidosService.grabarResultado(Integer.parseInt(resultado[0]), Integer.parseInt(resultado[1]));
		inicializarInterfaz();
		partidosService.inicializar();
		int option = JOptionPane.showOptionDialog(
			    null, 
			    "Operación realizado con éxito", 
			    "Operación", 
			    JOptionPane.DEFAULT_OPTION, 
			    JOptionPane.INFORMATION_MESSAGE, 
			    null, 
			    new Object[]{"Aceptar"}, 
			    "Aceptar"
			);
			if (option == JOptionPane.OK_OPTION) {
				eliminar = false;
				dispose();
			}	
		}

	private void grabarNotica() {
		Partido partido = partidosService.getPartidoSeleccionado();
		String titulo = partido.getEquipoLocal().getNombre() + " vs " + partido.getEquipoVisitante().getNombre();
		String contenido = "Resultado: " + getTfResultado().getText();
		DefaultTableModel model = (DefaultTableModel) getTableEventos().getModel();
		contenido += "\n";
		for (int i=0; i < model.getRowCount(); i++) {
			contenido += "\n";
			contenido += "\t-" + model.getValueAt(i, 1);
		}
		noticiasService.addNoticia(titulo, contenido, "src/main/java/ips/img/logo.png");
	}

	private void inicializarInterfaz() {
		DefaultTableModel modelJugadores = (DefaultTableModel) getTableJugadores().getModel();
		modelJugadores.setRowCount(0);
		DefaultTableModel modelEventos = (DefaultTableModel) getTableEventos().getModel();
		modelEventos.setRowCount(0);
		inicializarSpinners();
		getTfResultado().setText("0 a 0");
		getTfJugador().setText("");
		getComboBox().removeAllItems();
		getBtnRegistrarMinutos().setEnabled(false);
		getBtnRegistrarGol().setEnabled(false);
		getBtnRegistrarAmonestacion().setEnabled(false);
		getBtnRegistrarLesion().setEnabled(false);
		getBtnConfirmar().setEnabled(false);
	}

	private void inicializarSpinners() {
		spinnerMinutos.setValue(0);
		spinnerGolesContra.setValue(0);
		spinnerMinutoAmonestacion.setValue(0);
		spinnerMinutoLesion.setValue(0);
		spinnerGolesContra.setValue(0);
		spinnerMinutoGol.setValue(0);
	}
}
