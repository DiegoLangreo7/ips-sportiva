
package ips.ui.medico;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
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
import javax.swing.SpinnerNumberModel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import ips.service.CredencialesService;
import ips.service.EmpleadosService;
import ips.service.UsuariosService;
import ips.ui.sesion.SwingVentanaAministrador;

public class SwingVisActMedico extends JDialog {

	/**
	 * 
	 */
	private EmpleadosService service;
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private CardLayout layout;
	private JPanel panelPrincipal;
	private JScrollPane panelTablaJugadores;
	private JTable tableJugadoresLesionados;
	private JButton btnContinuar;
	private JPanel panelRegistroLesion;
	private JButton btnsalir;
	private CredencialesService credenciales;
	private JPanel panelJugadoresLesionados;
	private JLabel lblJugadoresLesionados;
	private JPanel panelDatosLesion;
	private JLabel lblDatosLesion;
	private JPanel panelDatos;
	private JPanel panelDatosPrefijos;
	private JLabel lblEstadoLesion;
	private JComboBox<String> cbEstado;
	private JLabel lblTiempoRecuperacion;
	private JPanel panelHoraFinSpinner;
	private JSpinner spMinFin;
	private JPanel panelAnotaciones;
	private JLabel lblAnotaciones;
	private JTextArea textArea;
	private JScrollPane panelTablaRegistros;
	private JTable tableRegistroLesion;
	private JLabel lblRegistroLesion;

	/**
	 * Create the frame.
	 * @param userService 
	 * 
	 * @param partidosService
	 */
	public SwingVisActMedico(UsuariosService userService, EmpleadosService empl, CredencialesService cred) {
 		this.credenciales = cred;
		this.service = empl;
		setBounds(100, 100, 1500, 400);
		setMinimumSize(new Dimension(1100, 300));
		setIconImage(Toolkit.getDefaultToolkit().getImage(SwingVentanaAministrador.class.getResource("/ips/img/logo.png")));
		setTitle("Innovazione Progretti Sportiva España : Menu "+credenciales.getUsuarioActual().getUsername()+" : Visualizar y actualizar estado de la lesion");
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		this.setModal(true);
		setLocationRelativeTo(null);

		this.layout = new CardLayout(0, 0);
		contentPane.setLayout(layout);
		contentPane.add(getPanelPrincipal(), "panelPrincipal");
		mostrarJugadoresLesionados();
	}

	/////////////////////////////////////////////////////////////////////////////
	
	private void mostrarJugadoresLesionados() {
		DefaultTableModel model = (DefaultTableModel) getTableJugadoresLesionados().getModel();
		List<String[]> jugadores = service.getLesionados();
		model.setRowCount(0);
		for (String[] jugador: jugadores) {
			Object[] rowData = {
	                jugador[0], 
	                jugador[1],  
	                jugador[2]
	            };
	            model.addRow(rowData);
		}
		listener();
	}

	private void listener() {
		tableJugadoresLesionados.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int filaSeleccionada = tableJugadoresLesionados.getSelectedRow(); // Obtener fila seleccionada
                if (filaSeleccionada != -1 ) {
                    List<String[]> info = service.getInformacionLesion(filaSeleccionada);
                    mostrarEvolución(info);
                    aplicarToolTip();
                }
            }
        });
	}
	
	private void mostrarEvolución(List<String[]> info) {
		DefaultTableModel model = (DefaultTableModel) getTableRegistroLesion().getModel();
		model.setRowCount(0);
		boolean primera  = true;
		String lugar =  "";
		for (String[] jugador: info) {
			if (primera) {
				Object[] rowData = {
		                jugador[1], 
		                jugador[2],  
		                jugador[3],
		                jugador[4],
		                jugador[5]
		            };
				lugar = jugador[2];
				model.addRow(rowData);
				primera = false;
			} else {
				Object[] rowData = {
		                jugador[0],
		                lugar,
		                jugador[1],  
		                jugador[2], 
		                jugador[3]
		            };
				model.addRow(rowData);
			}
		}
	}
	
	private JPanel getPanelPrincipal() {
		if (panelPrincipal == null) {
			panelPrincipal = new JPanel();
			panelPrincipal.setBackground(Color.WHITE);
			panelPrincipal.setLayout(new BorderLayout(0, 0));
			panelPrincipal.add(getPanelRegistroLesion(), BorderLayout.EAST);
			panelPrincipal.add(getPanelJugadoresLesionados(), BorderLayout.WEST);
			panelPrincipal.add(getPanelDatosLesion(), BorderLayout.CENTER);
		}
		return panelPrincipal;
	}

	private JScrollPane getPanelTablaJugadores() {
		if (panelTablaJugadores == null) {
			panelTablaJugadores = new JScrollPane();
			panelTablaJugadores.setPreferredSize(new Dimension(400, 2));
			panelTablaJugadores.setBorder(new LineBorder(new Color(0, 0, 0)));
			panelTablaJugadores.setViewportView(getTableJugadoresLesionados());
		}
		return panelTablaJugadores;
	}

	private JTable getTableJugadoresLesionados() {
		if (tableJugadoresLesionados == null) {
			tableJugadoresLesionados = new JTable();
			tableJugadoresLesionados.setModel(new DefaultTableModel(
				new Object[][] {
				},
				new String[] {
					"Dni", "Nombre", "Apellido"
				}
			));
			tableJugadoresLesionados.setEnabled(true);
			tableJugadoresLesionados.setBackground(Color.WHITE);
			tableJugadoresLesionados.getTableHeader().setReorderingAllowed(false);
			tableJugadoresLesionados.setDefaultEditor(Object.class, null);
		}
		return tableJugadoresLesionados;
	}

	private JButton getBtnContinuar() {
		if (btnContinuar == null) {
			btnContinuar = new JButton("Actualizar estado lesionado");
			btnContinuar.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					if (comprobarCampos()) {
						registrarEvolucion();
						resetearInterfaz();
					}
				}
			});
		}
		return btnContinuar;
	}
	
	private void registrarEvolucion() {
		insertarEvolucion();
		aplicarToolTip();
	}
	
	private void aplicarToolTip() {
		DefaultTableCellRenderer tooltipRenderer = new DefaultTableCellRenderer() {
            /**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			@Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                           boolean hasFocus, int row, int column) {
                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                setToolTipText(value.toString());
                return this;
            }
        };
        for (int i = 0; i < tableRegistroLesion.getColumnCount(); i++) {
        	tableRegistroLesion.getColumnModel().getColumn(i).setCellRenderer(tooltipRenderer);
        }
	}
	
	private void insertarEvolucion() {
		int index = getTableJugadoresLesionados().getSelectedRow();
		int tiempo = (int) getSpMinFin().getValue();
		LocalDate date = LocalDate.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String fecha = date.format(formatter);
        String explicacion = textArea.getText();
        String tipo = cbEstado.getSelectedItem().toString();
        if (tiempo != 0) {
        	service.insertarEvolucion(index, tiempo, fecha, explicacion, tipo);
        	añadirFilaEvolucion(fecha, tipo, tiempo, explicacion);
        } else {
        	service.removeLesion(index);
        	service.insertarEvolucion(index, tiempo, fecha, explicacion, tipo);
        	añadirFilaEvolucion(fecha, tipo, tiempo, explicacion);
        	int option = JOptionPane.showOptionDialog(
    			    null, 
    			    "El jugador se ha recuperado totalmente", 
    			    "Operación", 
    			    JOptionPane.DEFAULT_OPTION, 
    			    JOptionPane.INFORMATION_MESSAGE, 
    			    null, 
    			    new Object[]{"Aceptar"}, 
    			    "Aceptar"
    			);
    			if (option == JOptionPane.OK_OPTION) {
    				inicializarInterfaz();
    				dispose();
    			}	
        }
    }

	private void añadirFilaEvolucion(String fecha, String tipo, int tiempo, String explicacion) {
		DefaultTableModel model = (DefaultTableModel) getTableRegistroLesion().getModel();
		String lugar = (String) model.getValueAt(model.getRowCount()-1, 1);
		Object[] rowData = {
                fecha, 
                lugar,
                tipo,  
                tiempo + " semanas",
                explicacion
		};
        model.addRow(rowData);
	}

	private void inicializarInterfaz() {
		DefaultTableModel model = (DefaultTableModel) getTableJugadoresLesionados().getModel();
		model.setRowCount(0);
		DefaultTableModel model2 = (DefaultTableModel) getTableRegistroLesion().getModel();
		model2.setRowCount(0);
		resetearInterfaz();
	}

	private void resetearInterfaz() {
		cbEstado.setSelectedIndex(0);
		spMinFin.setValue(0);
		textArea.setText("");
	}

	private boolean comprobarCampos() {
		DefaultTableModel model = (DefaultTableModel) getTableRegistroLesion().getModel();
		int tiempoRecu = 0;
		if (model.getRowCount() > 0) {
			String tiempo = (String) model.getValueAt(model.getRowCount()-1, 3);
			tiempoRecu = Integer.parseInt(tiempo.split(" ")[0]);
		}
		if (textArea.getText().isBlank()) {
			JOptionPane.showMessageDialog(null, "Hay campos vacíos", "error", JOptionPane.ERROR_MESSAGE);
			return false;
		}
		else if (!textArea.getText().isBlank() && cbEstado.getSelectedItem().equals("Recaida")
				&& (int) getSpMinFin().getValue() == 0) {
			JOptionPane.showMessageDialog(null, "Una recaida no puede tener un tiempo de recuperación de 0 días", "error", JOptionPane.ERROR_MESSAGE);
			return false;
		}
		else if (!textArea.getText().isBlank() && cbEstado.getSelectedItem().equals("Recaida")
				&& tiempoRecu > (int) getSpMinFin().getValue()) {
			JOptionPane.showMessageDialog(null, "Para una recaída hay que aumentar el tiempo de recuperación", "error", JOptionPane.ERROR_MESSAGE);
			return false;
		}
		else if (!textArea.getText().isBlank() && cbEstado.getSelectedItem().equals("Recuperación")
				&& tiempoRecu < (int) getSpMinFin().getValue()) {
			JOptionPane.showMessageDialog(null, "Para una recuperación hay que disminuir el tiempo de recuperación", "error", JOptionPane.ERROR_MESSAGE);
			return false;
		}
		return true;
	}

	private JPanel getPanelRegistroLesion() {
		if (panelRegistroLesion == null) {
			panelRegistroLesion = new JPanel();
			panelRegistroLesion.setBorder(null);
			panelRegistroLesion.setBackground(Color.WHITE);
			panelRegistroLesion.setLayout(new BorderLayout(0, 0));
			panelRegistroLesion.add(getLblRegistroLesion(), BorderLayout.NORTH);
			panelRegistroLesion.add(getPanelTablaRegistros(), BorderLayout.CENTER);
		}
		return panelRegistroLesion;
	}

	private JButton getBtnsalir() {
		if (btnsalir == null) {
			btnsalir = new JButton("Salir");
			btnsalir.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					cerrarVentana();
				}
			});
		}
		return btnsalir;
	}

	private void cerrarVentana() {
		this.dispose();
	}
	private JPanel getPanelJugadoresLesionados() {
		if (panelJugadoresLesionados == null) {
			panelJugadoresLesionados = new JPanel();
			panelJugadoresLesionados.setBackground(Color.WHITE);
			panelJugadoresLesionados.setLayout(new BorderLayout(0, 0));
			panelJugadoresLesionados.add(getPanelTablaJugadores(), BorderLayout.CENTER);
			panelJugadoresLesionados.add(getLblJugadoresLesionados(), BorderLayout.NORTH);
		}
		return panelJugadoresLesionados;
	}
	private JLabel getLblJugadoresLesionados() {
		if (lblJugadoresLesionados == null) {
			lblJugadoresLesionados = new JLabel("Jugadores lesionados:");
			lblJugadoresLesionados.setFont(new Font("Arial Black", Font.BOLD, 12));
			lblJugadoresLesionados.setBackground(Color.WHITE);
		}
		return lblJugadoresLesionados;
	}
	private JPanel getPanelDatosLesion() {
		if (panelDatosLesion == null) {
			panelDatosLesion = new JPanel();
			panelDatosLesion.setBackground(Color.WHITE);
			panelDatosLesion.setLayout(new BorderLayout(0, 0));
			panelDatosLesion.add(getLblDatosDiaReserva_1(), BorderLayout.NORTH);
			panelDatosLesion.add(getPanelDatos(), BorderLayout.CENTER);
		}
		return panelDatosLesion;
	}
	private JLabel getLblDatosDiaReserva_1() {
		if (lblDatosLesion == null) {
			lblDatosLesion = new JLabel("Datos lesion:");
			lblDatosLesion.setFont(new Font("Arial Black", Font.BOLD, 12));
		}
		return lblDatosLesion;
	}
	private JPanel getPanelDatos() {
		if (panelDatos == null) {
			panelDatos = new JPanel();
			panelDatos.setBackground(Color.WHITE);
			panelDatos.setLayout(new BorderLayout(0, 0));
			panelDatos.add(getBtnsalir());
			panelDatos.add(getBtnContinuar(), BorderLayout.SOUTH);
			panelDatos.add(getPanelDatosPrefijos(), BorderLayout.NORTH);
			panelDatos.add(getPanelAnotaciones(), BorderLayout.CENTER);
			panelDatos.setBorder(new EmptyBorder(0, 10, 0, 10));
		}
		return panelDatos;
	}
	private JPanel getPanelDatosPrefijos() {
		if (panelDatosPrefijos == null) {
			panelDatosPrefijos = new JPanel();
			panelDatosPrefijos.setBackground(Color.WHITE);
			panelDatosPrefijos.setLayout(new GridLayout(2, 2, 0, 0));
			panelDatosPrefijos.add(getLblEstadoLesion_1());
			panelDatosPrefijos.add(getCbEstado_1());
			panelDatosPrefijos.add(getLblTiempoRecuperacion());
			panelDatosPrefijos.add(getPanelHoraFinSpinner_1());
		}
		return panelDatosPrefijos;
	}
	private JLabel getLblEstadoLesion_1() {
		if (lblEstadoLesion == null) {
			lblEstadoLesion = new JLabel("Estado de la lesion:");
		}
		return lblEstadoLesion;
	}
	private JComboBox<String> getCbEstado_1() {
		if (cbEstado == null) {
			cbEstado = new JComboBox<String>();
			cbEstado.setModel(new DefaultComboBoxModel<String>(new String[] {"Recaida", "Recuperación"}));
			cbEstado.setBackground(Color.WHITE);
		}
		return cbEstado;
	}
	private JLabel getLblTiempoRecuperacion() {
		if (lblTiempoRecuperacion == null) {
			lblTiempoRecuperacion = new JLabel("Tiempo de recuperacion en semanas:");
			lblTiempoRecuperacion.setAlignmentX(Component.CENTER_ALIGNMENT);
		}
		return lblTiempoRecuperacion;
	}
	private JPanel getPanelHoraFinSpinner_1() {
		if (panelHoraFinSpinner == null) {
			panelHoraFinSpinner = new JPanel();
			panelHoraFinSpinner.setBackground(Color.WHITE);
			panelHoraFinSpinner.add(getSpMinFin());
		}
		return panelHoraFinSpinner;
	}
	private JSpinner getSpMinFin() {
		if (spMinFin == null) {
			spMinFin = new JSpinner();
			spMinFin.setPreferredSize(new Dimension(40, 20));
			spMinFin.setModel(new SpinnerNumberModel(Integer.valueOf(0), Integer.valueOf(0), null, Integer.valueOf(1)));
			spMinFin.setBackground(Color.WHITE);
		}
		return spMinFin;
	}
	private JPanel getPanelAnotaciones() {
		if (panelAnotaciones == null) {
			panelAnotaciones = new JPanel();
			panelAnotaciones.setBackground(Color.WHITE);
			panelAnotaciones.setLayout(new BorderLayout(0, 0));
			panelAnotaciones.add(getLblAnotaciones(), BorderLayout.NORTH);
			panelAnotaciones.add(getTextArea(), BorderLayout.CENTER);
		}
		return panelAnotaciones;
	}
	private JLabel getLblAnotaciones() {
		if (lblAnotaciones == null) {
			lblAnotaciones = new JLabel("Anotaciones:");
		}
		return lblAnotaciones;
	}
	private JTextArea getTextArea() {
		if (textArea == null) {
			textArea = new JTextArea();
			textArea.setBorder(new LineBorder(new Color(0, 0, 0)));
		}
		return textArea;
	}
	private JScrollPane getPanelTablaRegistros() {
		if (panelTablaRegistros == null) {
			panelTablaRegistros = new JScrollPane();
			panelTablaRegistros.setPreferredSize(new Dimension(650, 100));
			panelTablaRegistros.setBorder(new LineBorder(new Color(0, 0, 0)));
			panelTablaRegistros.setViewportView(getTableRegistroLesion());
		}
		return panelTablaRegistros;
	}
	private JTable getTableRegistroLesion() {
		if (tableRegistroLesion == null) {
			tableRegistroLesion = new JTable();
			tableRegistroLesion.setModel(new DefaultTableModel(
				new Object[][] {
				},
				new String[] {
					"Fecha", "Producida en", "Estado", "Tiempo de recuperaci\u00F3n", "Evaluaci\u00F3n"
				}
			));
			tableRegistroLesion.getTableHeader().setReorderingAllowed(false);
			tableRegistroLesion.setEnabled(false);
			tableRegistroLesion.setBackground(Color.WHITE);
		}
		return tableRegistroLesion;
	}
	private JLabel getLblRegistroLesion() {
		if (lblRegistroLesion == null) {
			lblRegistroLesion = new JLabel("Registro de la lesion:");
			lblRegistroLesion.setBackground(new Color(255, 255, 255));
			lblRegistroLesion.setFont(new Font("Arial Black", Font.BOLD, 12));
		}
		return lblRegistroLesion;
	}
}
