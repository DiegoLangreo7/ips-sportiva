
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

public class SwingComprarJugadores extends JDialog {

	/**
	 * 
	 */
	private EmpleadosService service;
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private CardLayout layout;
	private JPanel panelPrincipal;
	private JPanel panelJugadoresVenta;
	private JScrollPane panelTablaJugadoresVenta;
	private JTable tableJugadoresVenta;
	private JLabel lblJugadorElegido;
	private JTextField txtJugadorElegido;
	private JLabel lblJugadoresALaVentaDisponibles;
	private JPanel panelEquiposDisponibles;
	private JScrollPane panelEquipos;
	private JTable tableEquipos;
	private JLabel lblEquiposDisponibles;
	private JLabel lblEquipoElegido;
	private JTextField txtEquipoElegido;
	private JPanel panelDatosVenta;
	private JLabel lblDatos;
	private JPanel panelDatos;
	private JPanel panelBotones;
	private JButton btnAtras;
	private JLabel lblPrecio;
	private JButton btnCompra;
	private JTextField txtPrecioFinal;
	private JSpinner spinnerSalario;
	private JLabel lblSalario;

	/**
	 * Create the frame.
	 * 
	 * @param entradasService
	 * 
	 * @param serviceManager
	 */
	public SwingComprarJugadores(CredencialesService service, EmpleadosService serviceManager) {
		this.service = serviceManager;
		setBounds(100, 100, 1400, 400);
		setMinimumSize(new Dimension(1400, 390));
		setIconImage(
				Toolkit.getDefaultToolkit().getImage(SwingVentanaAministrador.class.getResource("/ips/img/logo.png")));
		setTitle("Innovazione Progretti Sportiva España : Menu "+service.getUsuarioActual().getUsername()+" : Comprar Jugadores");
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		this.setModal(true);

		this.layout = new CardLayout(0, 0);
		contentPane.setLayout(layout);
		contentPane.add(getPanelPrincipal(), "panelPrincipal");
		this.rellenaJugadoresALaVenta();

		getPanelJugadoresVenta().setPreferredSize(new Dimension(400, 0));
		getPanelDatos().setPreferredSize(new Dimension(400, 0));

	}

	/////////////////////////////////////////////////////////////////////////////
	
	private void rellenaJugadoresALaVenta() {
		getTxtJugadorElegido().setText("Ningun jugador seleccionado");
		getTxtPrecioFinal().setText("x€");
		DefaultTableModel model = new DefaultTableModel();
		String[] columnas = new String[] { "NIF", "Nombre", "Apellido", "Fecha Nacimiento", "Telefono", "Sueldo Actual", "Precio", "Equipo Actual" };
		for (String col : columnas) {
			model.addColumn(col);
		}
		List<String[]> jugadores = service.getJugadoresALaVenta();
		for (String[] jugador : jugadores) {
			model.addRow(jugador);
		}

		getTableJugadoresVenta().setModel(model);

		DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
		centerRenderer.setHorizontalAlignment(JLabel.CENTER);
		getTableJugadoresVenta().getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
		getTableJugadoresVenta().getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
		getTableJugadoresVenta().getColumnModel().getColumn(2).setCellRenderer(centerRenderer);
		getTableJugadoresVenta().getColumnModel().getColumn(3).setCellRenderer(centerRenderer);
		getTableJugadoresVenta().getColumnModel().getColumn(4).setCellRenderer(centerRenderer);
		getTableJugadoresVenta().getColumnModel().getColumn(5).setCellRenderer(centerRenderer);
		getTableJugadoresVenta().getColumnModel().getColumn(6).setCellRenderer(centerRenderer);
		getTableJugadoresVenta().getColumnModel().getColumn(7).setCellRenderer(centerRenderer);
		
		getTableJugadoresVenta().setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		getTableJugadoresVenta().getColumnModel().getColumn(0).setPreferredWidth(100); 
		getTableJugadoresVenta().getColumnModel().getColumn(1).setPreferredWidth(100);
		getTableJugadoresVenta().getColumnModel().getColumn(2).setPreferredWidth(100);
		getTableJugadoresVenta().getColumnModel().getColumn(3).setPreferredWidth(100);
		getTableJugadoresVenta().getColumnModel().getColumn(4).setPreferredWidth(100);
		getTableJugadoresVenta().getColumnModel().getColumn(5).setPreferredWidth(100);
		getTableJugadoresVenta().getColumnModel().getColumn(6).setPreferredWidth(100);
		getTableJugadoresVenta().getColumnModel().getColumn(7).setPreferredWidth(100);


	}

	private void rellenarEquipos() {
		getTxtEquipoElegido().setText("Ningun equipo seleccionado");

		DefaultTableModel model = new DefaultTableModel();
		String[] columnas = new String[] { "ID", "Nombre", "Categoria"};
		for (String col : columnas) {
			model.addColumn(col);
		}

//		int selectedRow = getTableJugadoresVenta().getSelectedRow();
//		String fecha_nacimiento = (String) getTableJugadoresVenta().getValueAt(selectedRow, 3);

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
		
		getTableEquipos().setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		getTableEquipos().getColumnModel().getColumn(0).setPreferredWidth(50); 
		getTableEquipos().getColumnModel().getColumn(1).setPreferredWidth(150);
		getTableEquipos().getColumnModel().getColumn(2).setPreferredWidth(147);
	}

	//////////////////////////////////////////////////////////////////////////////

	private JPanel getPanelPrincipal() {
	    if (panelPrincipal == null) {
	        panelPrincipal = new JPanel();
	        panelPrincipal.setBackground(Color.WHITE);
	        panelPrincipal.setLayout(new BorderLayout(0, 0));
	        panelPrincipal.add(getPanelJugadoresVenta(), BorderLayout.CENTER);
	        JPanel contenedorCentroDerecha = new JPanel(new BorderLayout());
	        contenedorCentroDerecha.add(getPanelEquiposDisponibles(), BorderLayout.WEST);
	        contenedorCentroDerecha.add(getPanelDatosVenta(), BorderLayout.EAST);
	        panelPrincipal.add(contenedorCentroDerecha, BorderLayout.EAST);
	        panelPrincipal.add(getPanelBotones(), BorderLayout.SOUTH);
	    }
	    return panelPrincipal;
	}

	private JPanel getPanelJugadoresVenta() {
		if (panelJugadoresVenta == null) {
			panelJugadoresVenta = new JPanel();
			panelJugadoresVenta.setBackground(Color.WHITE);
			panelJugadoresVenta.setLayout(new BorderLayout(0, 0));
			panelJugadoresVenta.setPreferredSize(new Dimension(600, 0)); 
			panelJugadoresVenta.setMinimumSize(new Dimension(400, 0));
			panelJugadoresVenta.add(getPanelTablaJugadoresVenta());
			panelJugadoresVenta.add(getLblEquiposDisponibles_1(), BorderLayout.NORTH);
		}
		return panelJugadoresVenta;
	}

	private JScrollPane getPanelTablaJugadoresVenta() {
		if (panelTablaJugadoresVenta == null) {
			panelTablaJugadoresVenta = new JScrollPane();
			panelTablaJugadoresVenta.setBackground(Color.WHITE);
			panelTablaJugadoresVenta.setPreferredSize(new Dimension(600, 300)); 
			panelTablaJugadoresVenta.setBorder(new LineBorder(new Color(0, 0, 0)));
			panelTablaJugadoresVenta.setViewportView(getTableJugadoresVenta());
		}
		return panelTablaJugadoresVenta;
	}

	private JLabel getLblJugadorElegido() {
		if (lblJugadorElegido == null) {
			lblJugadorElegido = new JLabel("Jugador elegido:");
			lblJugadorElegido.setLabelFor(getTxtJugadorElegido());
		}
		return lblJugadorElegido;
	}

	private JTextField getTxtJugadorElegido() {
		if (txtJugadorElegido == null) {
			txtJugadorElegido = new JTextField();
			txtJugadorElegido.setFocusable(false);
			txtJugadorElegido.setBackground(new Color(255, 255, 255));
			txtJugadorElegido.setEditable(false);
			txtJugadorElegido.setText("Ningun jugador seleccionado");
			txtJugadorElegido.setColumns(20);
		}
		return txtJugadorElegido;
	}

	private JLabel getLblEquiposDisponibles_1() {
		if (lblJugadoresALaVentaDisponibles == null) {
			lblJugadoresALaVentaDisponibles = new JLabel("Jugadores a la venta disponibles:");
			lblJugadoresALaVentaDisponibles.setFont(new Font("Arial Black", Font.BOLD, 12));
			lblJugadoresALaVentaDisponibles.setBackground(Color.WHITE);
		}
		return lblJugadoresALaVentaDisponibles;
	}

	private JPanel getPanelEquiposDisponibles() {
		if (panelEquiposDisponibles == null) {
			panelEquiposDisponibles = new JPanel();
			panelEquiposDisponibles.setBackground(Color.WHITE);
			panelEquiposDisponibles.setLayout(new BorderLayout(0, 0));
			panelEquiposDisponibles.add(getPanelEquipos());
			panelEquiposDisponibles.add(getLblEquiposDisponibles_1_1(), BorderLayout.NORTH);
			panelEquiposDisponibles.setBorder(new EmptyBorder(0, 10, 0, 0));
		}
		return panelEquiposDisponibles;
	}

	private JScrollPane getPanelEquipos() {
		if (panelEquipos == null) {
			panelEquipos = new JScrollPane();
			panelEquipos.setBackground(Color.WHITE);
			panelEquipos.setViewportView(getTableEquipos());
			panelEquipos.setPreferredSize(new Dimension(350,0));
		}
		return panelEquipos;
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
							String nombre = (String) tableEquipos.getValueAt(selectedRow, 1);
							String apellido = (String) tableEquipos.getValueAt(selectedRow, 2);
							getTxtEquipoElegido().setText(nombre+" "+apellido);
						} else {
							getTxtEquipoElegido().setText("Ningun jugador seleccionado");
						}
					}

					 comprobarBotonContinuar();
				}
			});
		}
		return tableEquipos;
	}

	private JTable getTableJugadoresVenta() {
		if (tableJugadoresVenta == null) {
			tableJugadoresVenta = new JTable();
			tableJugadoresVenta.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			tableJugadoresVenta.setBackground(Color.WHITE);
			tableJugadoresVenta.getTableHeader().setReorderingAllowed(false);
			tableJugadoresVenta.setDefaultEditor(Object.class, null);
			tableJugadoresVenta.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
				@Override
				public void valueChanged(ListSelectionEvent event) {
					if (!event.getValueIsAdjusting()) {
						int selectedRow = tableJugadoresVenta.getSelectedRow();
						if (selectedRow != -1) {
							String nombreJugador = (String) tableJugadoresVenta.getValueAt(selectedRow, 1);
							String apellidoJugador = (String) tableJugadoresVenta.getValueAt(selectedRow, 2);
							String precio = (String) tableJugadoresVenta.getValueAt(selectedRow, 6);
							getTxtJugadorElegido().setText(nombreJugador+" "+apellidoJugador);
							getTxtPrecioFinal().setText(precio+"€");
							rellenarEquipos();							

							comprobarBotonContinuar();
						} else {
							getTxtJugadorElegido().setText("Ningun jugador seleccionado");
							getTxtPrecioFinal().setText("x€");
						}
					}
				}
			});
		}
		return tableJugadoresVenta;
	}
	
	private void comprobarBotonContinuar() {
		int selectedRowJugadores = getTableJugadoresVenta().getSelectedRow();
		int selectedRowEquipos = getTableEquipos().getSelectedRow();
		if (selectedRowJugadores != -1 && selectedRowEquipos != -1) {
			getBtnCompra().setEnabled(true);
		}else {
			getBtnCompra().setEnabled(false);
		}
		
	}

	private JLabel getLblEquiposDisponibles_1_1() {
		if (lblEquiposDisponibles == null) {
			lblEquiposDisponibles = new JLabel("Equipos disponibles para el jugador:");
			lblEquiposDisponibles.setFont(new Font("Arial Black", Font.BOLD, 12));
			lblEquiposDisponibles.setBackground(Color.WHITE);
		}
		return lblEquiposDisponibles;
	}

	private JLabel getLblEquipoElegido() {
		if (lblEquipoElegido == null) {
			lblEquipoElegido = new JLabel("Equipo elegido:");
		}
		return lblEquipoElegido;
	}

	private JTextField getTxtEquipoElegido() {
		if (txtEquipoElegido == null) {
			txtEquipoElegido = new JTextField();
			txtEquipoElegido.setText("Ningun equipo seleccionado");
			txtEquipoElegido.setFocusable(false);
			txtEquipoElegido.setEditable(false);
			txtEquipoElegido.setColumns(20);
			txtEquipoElegido.setBackground(Color.WHITE);
		}
		return txtEquipoElegido;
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
			lblDatos = new JLabel("Datos de la compra");
			lblDatos.setFont(new Font("Arial Black", Font.BOLD, 12));
		}
		return lblDatos;
	}

	private JPanel getPanelDatos() {
		if (panelDatos == null) {
			panelDatos = new JPanel();
			panelDatos.setBackground(Color.WHITE);
			panelDatos.setLayout(new MigLayout("", "[grow][grow][grow][grow][grow]", "[][][grow][][][][][grow][][grow][][][][][][][][][][][grow][grow][][][][][][][][][][][][]"));
			panelDatos.add(getLblJugadorElegido(), "cell 2 1,aligny center");
			panelDatos.add(getTxtJugadorElegido(), "cell 3 1");
			panelDatos.add(getLblEquipoElegido(), "cell 2 3,aligny center");
			panelDatos.add(getTxtEquipoElegido(), "cell 3 3");
			panelDatos.add(getLblPrecio(), "cell 2 5,alignx left,aligny center");
			panelDatos.add(getTxtPrecioFinal(), "cell 3 5,growx");
			panelDatos.add(getLblSalario(), "cell 2 10");
			panelDatos.add(getSpinnerSalario(), "cell 3 10,grow");
			panelDatos.add(getBtnCompra(), "cell 3 14,growx");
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
			lblPrecio = new JLabel("Precio de compra:");
		}
		return lblPrecio;
	}

	private JButton getBtnCompra() {
		if (btnCompra == null) {
			btnCompra = new JButton("Comprar Jugador");
			btnCompra.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					int selectedRow = getTableJugadoresVenta().getSelectedRow();
					String nif = (String) getTableJugadoresVenta().getValueAt(selectedRow, 0);
					String nombre = (String) getTableJugadoresVenta().getValueAt(selectedRow, 1);
					String apellido = (String) getTableJugadoresVenta().getValueAt(selectedRow, 2);
					String fecha_nacimiento = (String) getTableJugadoresVenta().getValueAt(selectedRow, 3);
					String telefono = (String) getTableJugadoresVenta().getValueAt(selectedRow, 4);
					double precio = Double.parseDouble((String)getTableJugadoresVenta().getValueAt(selectedRow, 6));
					selectedRow = getTableEquipos().getSelectedRow();
					String id_equipo = (String) getTableEquipos().getValueAt(selectedRow, 0);
					double salario = (double) getSpinnerSalario().getValue();

					boolean result = service.ficharJugador(nif,nombre,apellido,fecha_nacimiento,telefono,precio,id_equipo,salario);
					if(result) {
					    JOptionPane.showMessageDialog(null, "La compra se ha efectuado con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
					    FacturaService fs = new FacturaService();
						fs.finalizarCompraJugador(precio);
						rellenaJugadoresALaVenta();
						rellenarEquipos();
						btnCompra.setEnabled(false);
					}else{
					    JOptionPane.showMessageDialog(null, "Error: No se ha podido efectuar la compra.", "Error", JOptionPane.ERROR_MESSAGE);
					}
					
				}
			});
			btnCompra.setEnabled(false);
		}
		return btnCompra;
	}
	private JTextField getTxtPrecioFinal() {
		if (txtPrecioFinal == null) {
			txtPrecioFinal = new JTextField();
			txtPrecioFinal.setHorizontalAlignment(SwingConstants.CENTER);
			txtPrecioFinal.setEditable(false);
			txtPrecioFinal.setColumns(10);
			txtPrecioFinal.setBackground(Color.WHITE);
		}
		return txtPrecioFinal;
	}
	private JSpinner getSpinnerSalario() {
		if (spinnerSalario == null) {
			spinnerSalario = new JSpinner();
			spinnerSalario.setModel(new SpinnerNumberModel(Double.valueOf(0), Double.valueOf(0), null, Double.valueOf(1)));
		}
		return spinnerSalario;
	}
	private JLabel getLblSalario() {
		if (lblSalario == null) {
			lblSalario = new JLabel("Introduzca su nuevo salario:");
			lblSalario.setLabelFor(getSpinnerSalario());
		}
		return lblSalario;
	}
}
