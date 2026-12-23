
package ips.ui.director_deportivo;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import ips.service.CredencialesService;
import ips.service.EmpleadosService;
import ips.service.FacturaService;
import ips.ui.sesion.SwingVentanaAministrador;
import net.miginfocom.swing.MigLayout;

public class SwingVenderJugadores extends JDialog {

	/**
	 * 
	 */
	private EmpleadosService service;
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private CardLayout layout;
	private JPanel panelPrincipal;
	private JPanel panelEquipos;
	private JScrollPane panelTablaEquipos;
	private JTable tableEquipos;
	private JLabel lblEquipoElegido;
	private JTextField txtEquipoElegido;
	private JLabel lblEquiposDisponibles;
	private JPanel panelJugadoresDisponibles;
	private JScrollPane panelTablaJugadores;
	private JTable tableJugadores;
	private JLabel lblJugadoresDisponibles;
	private JLabel lblJugadorElegido;
	private JTextField txtJugadorElegido;
	private JPanel panelDatosVenta;
	private JLabel lblDatos;
	private JPanel panelDatos;
	private JPanel panelBotones;
	private JButton btnAtras;
	private JLabel lblPrecio;
	private JSpinner spinner;
	private JButton btnVenta;
	private JTextField txtPrecioFinal;

	/**
	 * Create the frame.
	 * 
	 * @param entradasService
	 * 
	 * @param serviceManager
	 */
	public SwingVenderJugadores(CredencialesService service, EmpleadosService serviceManager) {
		this.service = serviceManager;
		setBounds(100, 100, 1400, 400);
		setMinimumSize(new Dimension(1400, 390));
		setIconImage(
				Toolkit.getDefaultToolkit().getImage(SwingVentanaAministrador.class.getResource("/ips/img/logo.png")));
		setTitle("Innovazione Progretti Sportiva España : Menu "+service.getUsuarioActual().getUsername()+" : Vender Jugadores");
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		this.setModal(true);

		this.layout = new CardLayout(0, 0);
		contentPane.setLayout(layout);
		contentPane.add(getPanelPrincipal(), "panelPrincipal");
		this.rellenaEquiposDisponibles();

		getPanelEquipos().setPreferredSize(new Dimension(400, 0));
		getPanelDatos().setPreferredSize(new Dimension(400, 0));
        getTxtPrecioFinal().setText(getSpinner().getValue() + " €");

	}

	/////////////////////////////////////////////////////////////////////////////

	/**
	 * Rellena la tabla de equipos disponibles con todos los equipos disponibles a
	 * disposicion del entrenador para asignar los horarios.
	 */
	private void rellenaEquiposDisponibles() {
		DefaultTableModel model = new DefaultTableModel();
		String[] columnas = new String[] { "ID", "Nombre", "Categoría" };
		for (String col : columnas) {
			model.addColumn(col);
		}
		List<String[]> equipos = service.getEquipos();
		for (String[] equipo : equipos) {
			model.addRow(equipo);
		}

		getTableEquipos().setModel(model);

		DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
		centerRenderer.setHorizontalAlignment(JLabel.CENTER);
		getTableEquipos().getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
		getTableEquipos().getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
		getTableEquipos().getColumnModel().getColumn(2).setCellRenderer(centerRenderer);

	}

	/**
	 * Rellena la tabla de jugadores con los jugadores del equipo electo.
	 */
	private void rellenarJugadores() {
		getTxtJugadorElegido().setText("Ningun Jugador seleccionado");

		DefaultTableModel model = new DefaultTableModel();
		String[] columnas = new String[] { "ID", "NIF", "Nombre", "Apellido", "Telefono", "Sueldo" };
		for (String col : columnas) {
			model.addColumn(col);
		}

		int selectedRow = tableEquipos.getSelectedRow();
		String id_equipo = (String) tableEquipos.getValueAt(selectedRow, 0);

		List<String[]> jugadores = service.getJugadoresParaEquipo(id_equipo);
		for (String[] jugador : jugadores) {
			model.addRow(jugador);
		}

		getTableJugadores().setModel(model);

		DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
		centerRenderer.setHorizontalAlignment(JLabel.CENTER);
		getTableJugadores().getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
		getTableJugadores().getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
		getTableJugadores().getColumnModel().getColumn(2).setCellRenderer(centerRenderer);
		getTableJugadores().getColumnModel().getColumn(3).setCellRenderer(centerRenderer);
		getTableJugadores().getColumnModel().getColumn(4).setCellRenderer(centerRenderer);
		getTableJugadores().getColumnModel().getColumn(5).setCellRenderer(centerRenderer);
	}

	//////////////////////////////////////////////////////////////////////////////

	private JPanel getPanelPrincipal() {
		if (panelPrincipal == null) {
			panelPrincipal = new JPanel();
			panelPrincipal.setBackground(Color.WHITE);
			panelPrincipal.setLayout(new BorderLayout(0, 0));
			panelPrincipal.add(getPanelEquipos(), BorderLayout.WEST);
			panelPrincipal.add(getPanelJugadoresDisponibles(), BorderLayout.CENTER);
			panelPrincipal.add(getPanelDatosVenta(), BorderLayout.EAST);
			panelPrincipal.add(getPanelBotones(), BorderLayout.SOUTH);
		}
		return panelPrincipal;
	}

	private JPanel getPanelEquipos() {
		if (panelEquipos == null) {
			panelEquipos = new JPanel();
			panelEquipos.setBackground(Color.WHITE);
			panelEquipos.setLayout(new BorderLayout(0, 0));
			panelEquipos.add(getPanelTabla_1());
			panelEquipos.add(getLblEquiposDisponibles_1(), BorderLayout.NORTH);
		}
		return panelEquipos;
	}

	private JScrollPane getPanelTabla_1() {
		if (panelTablaEquipos == null) {
			panelTablaEquipos = new JScrollPane();
			panelTablaEquipos.setBackground(Color.WHITE);
			panelTablaEquipos.setPreferredSize(new Dimension(600, 100));
			panelTablaEquipos.setBorder(new LineBorder(new Color(0, 0, 0)));
			panelTablaEquipos.setViewportView(getTableEquipos());
		}
		return panelTablaEquipos;
	}

	private JLabel getLblEquipoElegido() {
		if (lblEquipoElegido == null) {
			lblEquipoElegido = new JLabel("Equipo elegido:     ");
			lblEquipoElegido.setLabelFor(getTxtEquipoElegido());
		}
		return lblEquipoElegido;
	}

	private JTextField getTxtEquipoElegido() {
		if (txtEquipoElegido == null) {
			txtEquipoElegido = new JTextField();
			txtEquipoElegido.setFocusable(false);
			txtEquipoElegido.setBackground(new Color(255, 255, 255));
			txtEquipoElegido.setEditable(false);
			txtEquipoElegido.setText("Ningun equipo seleccionado");
			txtEquipoElegido.setColumns(20);
		}
		return txtEquipoElegido;
	}

	private JLabel getLblEquiposDisponibles_1() {
		if (lblEquiposDisponibles == null) {
			lblEquiposDisponibles = new JLabel("Equipos locales disponibles:");
			lblEquiposDisponibles.setFont(new Font("Arial Black", Font.BOLD, 12));
			lblEquiposDisponibles.setBackground(Color.WHITE);
		}
		return lblEquiposDisponibles;
	}

	private JPanel getPanelJugadoresDisponibles() {
		if (panelJugadoresDisponibles == null) {
			panelJugadoresDisponibles = new JPanel();
			panelJugadoresDisponibles.setBackground(Color.WHITE);
			panelJugadoresDisponibles.setLayout(new BorderLayout(0, 0));
			panelJugadoresDisponibles.add(getPanelTablaJugadores());
			panelJugadoresDisponibles.add(getLblEquiposDisponibles_1_1(), BorderLayout.NORTH);
			panelJugadoresDisponibles.setBorder(new EmptyBorder(0, 10, 0, 0));
		}
		return panelJugadoresDisponibles;
	}

	private JScrollPane getPanelTablaJugadores() {
		if (panelTablaJugadores == null) {
			panelTablaJugadores = new JScrollPane();
			panelTablaJugadores.setBackground(Color.WHITE);
			panelTablaJugadores.setViewportView(getTableJugadores());
		}
		return panelTablaJugadores;
	}

	private JTable getTableJugadores() {
		if (tableJugadores == null) {
			tableJugadores = new JTable();
			tableJugadores.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			tableJugadores.setBackground(Color.WHITE);
			tableJugadores.getTableHeader().setReorderingAllowed(false);
			tableJugadores.setDefaultEditor(Object.class, null);
			tableJugadores.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
				@Override
				public void valueChanged(ListSelectionEvent event) {
					if (!event.getValueIsAdjusting()) {
						int selectedRow = tableJugadores.getSelectedRow();
						if (selectedRow != -1) {
							String nombre = (String) tableJugadores.getValueAt(selectedRow, 2);
							String apellido = (String) tableJugadores.getValueAt(selectedRow, 3);
							getTxtJugadorElegido().setText(nombre + " " + apellido);
							if(tableJugadores.getRowCount()>7) {
								getBtnVenta().setEnabled(true);
							}else {
							    JOptionPane.showMessageDialog(null, "Error: No se pueden vender mas jugadores de este equipo.", "Error", JOptionPane.ERROR_MESSAGE);
							}
						} else {
							getTxtJugadorElegido().setText("Ningun Jugador seleccionado");
						}
					}
				}
			});
		}
		return tableJugadores;
	}

	private JTable getTableEquipos() {
		if (tableEquipos == null) {
			tableEquipos = new JTable();
			tableEquipos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			tableEquipos.setBackground(Color.WHITE);
			tableEquipos.getTableHeader().setReorderingAllowed(false);
			tableEquipos.setDefaultEditor(Object.class, null);
			tableEquipos.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
				@Override
				public void valueChanged(ListSelectionEvent event) {
					if (!event.getValueIsAdjusting()) {
						int selectedRow = tableEquipos.getSelectedRow();
						if (selectedRow != -1) {
							String nombreEquipo = (String) tableEquipos.getValueAt(selectedRow, 1);
							getTxtEquipoElegido().setText(nombreEquipo);
							rellenarJugadores();
							getBtnVenta().setEnabled(false);
						} else {
							getTxtEquipoElegido().setText("Ningun equipo seleccionado");
						}
					}
				}
			});
		}
		return tableEquipos;
	}

	private JLabel getLblEquiposDisponibles_1_1() {
		if (lblJugadoresDisponibles == null) {
			lblJugadoresDisponibles = new JLabel("Jugadores del equipo seleccionado:");
			lblJugadoresDisponibles.setFont(new Font("Arial Black", Font.BOLD, 12));
			lblJugadoresDisponibles.setBackground(Color.WHITE);
		}
		return lblJugadoresDisponibles;
	}

	private JLabel getLblJugadorElegido() {
		if (lblJugadorElegido == null) {
			lblJugadorElegido = new JLabel("Jugador elegido:     ");
		}
		return lblJugadorElegido;
	}

	private JTextField getTxtJugadorElegido() {
		if (txtJugadorElegido == null) {
			txtJugadorElegido = new JTextField();
			txtJugadorElegido.setText("Ningun Jugador seleccionado");
			txtJugadorElegido.setFocusable(false);
			txtJugadorElegido.setEditable(false);
			txtJugadorElegido.setColumns(20);
			txtJugadorElegido.setBackground(Color.WHITE);
		}
		return txtJugadorElegido;
	}

	private JPanel getPanelDatosVenta() {
		if (panelDatosVenta == null) {
			panelDatosVenta = new JPanel();
			panelDatosVenta.setBackground(Color.WHITE);
			panelDatosVenta.setLayout(new BorderLayout(0, 0));
			panelDatosVenta.add(getLblDatos(), BorderLayout.NORTH);
			panelDatosVenta.add(getPanelDatos(), BorderLayout.CENTER);
			panelDatosVenta.setBorder(new EmptyBorder(0, 10, 0, 0));
		}
		return panelDatosVenta;
	}

	private JLabel getLblDatos() {
		if (lblDatos == null) {
			lblDatos = new JLabel("Datos de la venta:");
			lblDatos.setFont(new Font("Arial Black", Font.BOLD, 12));
		}
		return lblDatos;
	}

	private JPanel getPanelDatos() {
		if (panelDatos == null) {
			panelDatos = new JPanel();
			panelDatos.setBackground(Color.WHITE);
			panelDatos.setLayout(new MigLayout("", "[grow][grow][grow][grow][grow]",
					"[][][grow][][][][grow][][grow][][][][][][][][][][grow][grow][][][][][][][][][][][][]"));
			panelDatos.add(getLblEquipoElegido(), "cell 2 1,aligny center");
			panelDatos.add(getTxtEquipoElegido(), "cell 3 1");
			panelDatos.add(getLblJugadorElegido(), "cell 2 3,aligny center");
			panelDatos.add(getTxtJugadorElegido(), "cell 3 3");
			panelDatos.add(getLblPrecio(), "cell 2 7,growx,aligny center");
			panelDatos.add(getSpinner(), "cell 3 7,growx");
			panelDatos.add(getTxtPrecioFinal(), "cell 2 12,growx");
			panelDatos.add(getBtnVenta(), "cell 3 12,growx");
		}
		return panelDatos;
	}

	private JPanel getPanelBotones() {
		if (panelBotones == null) {
			panelBotones = new JPanel();
			panelBotones.setBackground(Color.WHITE);
			panelBotones.setLayout(new BoxLayout(panelBotones, BoxLayout.X_AXIS));
			panelBotones.add(getBtnAtras());
			panelBotones.setBorder(new EmptyBorder(10, 0, 0, 0));
		}
		return panelBotones;
	}

	private JButton getBtnAtras() {
		if (btnAtras == null) {
			btnAtras = new JButton("Volver");
			btnAtras.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					dispose();
				}
			});
		}
		return btnAtras;
	}

	private JLabel getLblPrecio() {
		if (lblPrecio == null) {
			lblPrecio = new JLabel("Introduzca precio de venta:");
		}
		return lblPrecio;
	}

	private JSpinner getSpinner() {
	    if (spinner == null) {
	        spinner = new JSpinner();
	        spinner.setModel(new SpinnerNumberModel(Double.valueOf(10000), Double.valueOf(0), null, Double.valueOf(1)));
	        spinner.addChangeListener(e -> {
	            Double valor = (Double) spinner.getValue();
	            getTxtPrecioFinal().setText(valor + " €");
	        });
	    }
	    return spinner;
	}

	private JButton getBtnVenta() {
		if (btnVenta == null) {
			btnVenta = new JButton("Vender Jugador");
			btnVenta.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					int selectedRow = getTableJugadores().getSelectedRow();
					String id_jugador = (String) getTableJugadores().getValueAt(selectedRow, 0);
					boolean result = service.venderJugador(id_jugador);
					if(result) {
					    JOptionPane.showMessageDialog(null, "La venta se ha efectuado con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
					    FacturaService fs = new FacturaService();
					    double importe = (Double) spinner.getValue();
						fs.finalizarVentaJugador(importe);
						rellenarJugadores();
						btnVenta.setEnabled(false);
					}else{
					    JOptionPane.showMessageDialog(null, "Error: No se ha podido efectuar la venta.", "Error", JOptionPane.ERROR_MESSAGE);
					}
					
				}
			});
			btnVenta.setEnabled(false);
		}
		return btnVenta;
	}

	private JTextField getTxtPrecioFinal() {
		if (txtPrecioFinal == null) {
			txtPrecioFinal = new JTextField();
			txtPrecioFinal.setBackground(Color.WHITE);
			txtPrecioFinal.setHorizontalAlignment(SwingConstants.CENTER);
			txtPrecioFinal.setEditable(false);
			txtPrecioFinal.setColumns(10);
		}
		return txtPrecioFinal;
	}
}
