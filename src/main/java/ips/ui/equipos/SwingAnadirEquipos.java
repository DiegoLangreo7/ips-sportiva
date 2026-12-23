
package ips.ui.equipos;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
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
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import ips.service.CredencialesService;
import ips.service.EmpleadosService;
import ips.ui.sesion.SwingVentanaAministrador;
import net.miginfocom.swing.MigLayout;

public class SwingAnadirEquipos extends JDialog {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblNombreEquipo;
	private JTextField txtNombreEquipo;
	private JLabel lblEsProfesional;
	private JLabel lblTipoDeEquipo;
	private JLabel lblDatosEquipo;
	private JLabel lblPrimerEntrenador;
	private JPanel panelDatosEquipo;
	private JPanel panelJugadoresEquipo;
	private JButton btAtras1;
	private CardLayout layout;
	private final ButtonGroup buttonGroup = new ButtonGroup();
	private JPanel panelBotonesSINO;
	private JRadioButton rbEsProfesionalSi;
	private JRadioButton rbEsProfesionalNo;
	private JComboBox<String> cbCategoria;
	private String[] equiposProfesionales = new String[2];
	private String[] equiposFormacion = new String[6];
	private JLabel lblSegundoEntrenador;
	EmpleadosService serviceManager;
	private JScrollPane scrollPaneListaEntrenadores;
	private JButton btnAnadirJugador;
	private JButton btnContinuarDatos;
	private JButton btnContinuar;
	private JScrollPane scrollPaneJugadoresAElegir;
	private JScrollPane scrollPaneJugadoresElegidos;
	private JTextField txtPrimerEntrenador;
	private JTextField txtSegundoEntrenador;
	private JButton btnAñadirPrimerEntrenador;
	private JButton btnAñadirSegundoEntrenador;
	private JTable tableJugadoresAElegir;
	private JTable tableJugadoresElegidos;
	private JPanel panelBotones;
	private JLabel lblEntrenadoresAElegir;
	private JButton btnBorrarJugador;
	private JPanel panelAnadirBorrar;
	private JPanel panelCabecera;
	private JLabel lblTablaElegir;
	private JLabel lblTableElegido;
	private JTable tableEntrenadores;
	private JButton btnSalir;
	private CredencialesService credenciales;

	/**
	 * Create the frame.
	 * 
	 * @param serviceManager
	 */
	public SwingAnadirEquipos(EmpleadosService serviceManager, CredencialesService cred) {
		this.credenciales = cred;
		this.serviceManager = serviceManager;
		crearCategorias();
		setBounds(100, 100, 1000, 350);
		setMinimumSize(new Dimension(1100, 300));
		setIconImage(Toolkit.getDefaultToolkit().getImage(SwingVentanaAministrador.class.getResource("/ips/img/logo.png")));
		setTitle("Innovazione Progretti Sportiva España : Menu "+credenciales.getUsuarioActual().getUsername()+" : Añadir equipos deportivos");
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		this.setModal(true);

		this.layout = new CardLayout(0, 0);
		contentPane.setLayout(layout);
		contentPane.add(getPanelDatosEquipo(), "panelDatosEquipo");
		contentPane.add(getPanelJugadoresEquipo(), "panelJugadoresEquipo");

		cargarEntrenadores();
	}

	/**
	 * Genera las categorias a elegir en el combobox de categoria
	 */
	private void crearCategorias() {

		equiposProfesionales[0] = "Primer equipo";
		equiposProfesionales[1] = "Equipo Filial";

		equiposFormacion[0] = "Juvenil";
		equiposFormacion[1] = "Cadete";
		equiposFormacion[2] = "Infantil";
		equiposFormacion[3] = "Alevin";
		equiposFormacion[4] = "Benjamin";
		equiposFormacion[5] = "Pre-Benjamin";
	}

	private JLabel getLblNombreEquipo() {
		if (lblNombreEquipo == null) {
			lblNombreEquipo = new JLabel("Nombre Equipo:");
		}
		return lblNombreEquipo;
	}

	private JTextField getTxtNombreEquipo() {
		if (txtNombreEquipo == null) {
			txtNombreEquipo = new JTextField();
			txtNombreEquipo.setBackground(Color.WHITE);
			txtNombreEquipo.setColumns(10);
		}
		return txtNombreEquipo;
	}

	private JLabel getLblEsProfesional() {
		if (lblEsProfesional == null) {
			lblEsProfesional = new JLabel("Tipo de Equipo:");
		}
		return lblEsProfesional;
	}

	private JLabel getLblTipoDeEquipo() {
		if (lblTipoDeEquipo == null) {
			lblTipoDeEquipo = new JLabel("Categoria:");
		}
		return lblTipoDeEquipo;
	}

	private JLabel getLblDatosEquipo() {
		if (lblDatosEquipo == null) {
			lblDatosEquipo = new JLabel("Datos del Equipo");
			lblDatosEquipo.setFont(new Font("Arial Black", Font.BOLD, 12));
		}
		return lblDatosEquipo;
	}

	private JLabel getLblPrimerEntrenador() {
		if (lblPrimerEntrenador == null) {
			lblPrimerEntrenador = new JLabel("Primer Entrenador:");
		}
		return lblPrimerEntrenador;
	}

	private JPanel getPanelDatosEquipo() {
		if (panelDatosEquipo == null) {
			panelDatosEquipo = new JPanel();
			panelDatosEquipo.setBackground(Color.WHITE);
			panelDatosEquipo.setLayout(new MigLayout("", "[80,grow][130,grow][100,grow][grow]",
					"[][][grow][grow][][][][][][][][][][][][][][][][][][][][][]"));
			panelDatosEquipo.add(getLblDatosEquipo(), "cell 1 2,alignx center");
			panelDatosEquipo.add(getLblEntrenadoresAElegir(), "cell 2 2,alignx center,growy");
			panelDatosEquipo.add(getScrollPaneListaEntrenadores(), "cell 2 3 1 6,grow");
			panelDatosEquipo.add(getLblNombreEquipo(), "cell 0 4,alignx trailing");
			panelDatosEquipo.add(getTxtNombreEquipo(), "cell 1 4,growx");
			panelDatosEquipo.add(getLblEsProfesional(), "cell 0 5,alignx trailing");
			panelDatosEquipo.add(getPanelBotonesSINO(), "flowx,cell 1 5,alignx left");
			panelDatosEquipo.add(getLblTipoDeEquipo(), "cell 0 6,alignx trailing");
			panelDatosEquipo.add(getCbCategoria(), "cell 1 6,growx");
			panelDatosEquipo.add(getLblPrimerEntrenador(), "cell 0 7,alignx trailing");
			panelDatosEquipo.add(getTxtPrimerEntrenador(), "cell 1 7,growx");
			panelDatosEquipo.add(getLblSegundoEntrenador(), "cell 0 8,alignx trailing");
			panelDatosEquipo.add(getTxtSegundoEntrenador(), "cell 1 8,growx");
			panelDatosEquipo.add(getBtnAñadirPrimerEntrenador(), "flowx,cell 2 9,grow");
			panelDatosEquipo.add(getBtnAñadirSegundoEntrenador(), "cell 2 9,grow");
			panelDatosEquipo.add(getBtnSalir(), "cell 0 15,alignx right,growy");
			panelDatosEquipo.add(getBtnContinuarDatos(), "cell 2 15,grow");
		}
		return panelDatosEquipo;
	}

	private JPanel getPanelJugadoresEquipo() {
		if (panelJugadoresEquipo == null) {
			panelJugadoresEquipo = new JPanel();
			panelJugadoresEquipo.setBackground(Color.WHITE);
			panelJugadoresEquipo.setLayout(new BorderLayout(0, 0));
			panelJugadoresEquipo.add(getScrollPaneJugadoresAElegir(), BorderLayout.WEST);
			panelJugadoresEquipo.add(getScrollPaneJugadoresElegidos(), BorderLayout.EAST);
			panelJugadoresEquipo.add(getPanelBotones(), BorderLayout.SOUTH);
			panelJugadoresEquipo.add(getPanelCabecera(), BorderLayout.NORTH);
		}
		return panelJugadoresEquipo;
	}

	private JButton getBtAtras1() {
		if (btAtras1 == null) {
			btAtras1 = new JButton("Atrás");
			btAtras1.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					layout.show(contentPane, "panelDatosEquipo");
					setTitle("Innovazione Progretti Sportiva España : Menu "+credenciales.getUsuarioActual().getUsername()+" : Añadir equipos deportivos");
				}
			});
		}
		return btAtras1;
	}

	/**
	 * Retorna true si esta vacio o blanco el string pasado como parámetro
	 * 
	 * @param value String a comprobar
	 * @return true si lo cumple
	 */
	private boolean vacioOBlanco(String value) {
		return value.isBlank() || value.isEmpty();
	}

	private JPanel getPanelBotonesSINO() {
		if (panelBotonesSINO == null) {
			panelBotonesSINO = new JPanel();
			panelBotonesSINO.setBackground(Color.WHITE);
			panelBotonesSINO.add(getRbEsProfesionalSi());
			panelBotonesSINO.add(getRbEsProfesionalNo());
		}
		return panelBotonesSINO;
	}

	private JRadioButton getRbEsProfesionalSi() {
		if (rbEsProfesionalSi == null) {
			rbEsProfesionalSi = new JRadioButton("Profesional");
			rbEsProfesionalSi.setBackground(Color.WHITE);
			rbEsProfesionalSi.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					getCbCategoria().setModel(new DefaultComboBoxModel<String>(equiposProfesionales));
				}
			});
			buttonGroup.add(rbEsProfesionalSi);
			rbEsProfesionalSi.setSelected(true);
		}
		return rbEsProfesionalSi;
	}

	private JRadioButton getRbEsProfesionalNo() {
		if (rbEsProfesionalNo == null) {
			rbEsProfesionalNo = new JRadioButton("Formacion");
			rbEsProfesionalNo.setBackground(Color.WHITE);
			rbEsProfesionalNo.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					getCbCategoria().setModel(new DefaultComboBoxModel<String>(equiposFormacion));
				}
			});
			buttonGroup.add(rbEsProfesionalNo);
		}
		return rbEsProfesionalNo;
	}

	private JComboBox<String> getCbCategoria() {
		if (cbCategoria == null) {
			cbCategoria = new JComboBox<String>();
			cbCategoria.setBackground(Color.WHITE);
			cbCategoria.setModel(new DefaultComboBoxModel<String>(equiposProfesionales));
		}
		return cbCategoria;
	}

	private JLabel getLblSegundoEntrenador() {
		if (lblSegundoEntrenador == null) {
			lblSegundoEntrenador = new JLabel("Segundo Entrenador:");
		}
		return lblSegundoEntrenador;
	}

	private JScrollPane getScrollPaneListaEntrenadores() {
		if (scrollPaneListaEntrenadores == null) {
			scrollPaneListaEntrenadores = new JScrollPane();
			scrollPaneListaEntrenadores.setBackground(Color.WHITE);
			scrollPaneListaEntrenadores.setViewportView(getTableEntrenadores());
		}
		return scrollPaneListaEntrenadores;
	}

	private JButton getBtnAnadirJugador() {
		if (btnAnadirJugador == null) {
			btnAnadirJugador = new JButton("Añadir Jugador");
			btnAnadirJugador.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					anadirJugadores();
					getBtnBorrarJugador().setEnabled(true);
				}
			});
		}
		return btnAnadirJugador;
	}

	/**
	 * Añade jugadores a la tabla de jugadores convocados para el equipo.
	 */
	protected void anadirJugadores() {
		// RECOGE DATOS JUGADORES A AÑADIR
		int[] filasSeleccionadas = getTableJugadoresAElegir().getSelectedRows();
		if (filasSeleccionadas.length > 0) {
			DefaultTableModel modeloOrigen = (DefaultTableModel) getTableJugadoresAElegir().getModel();
			DefaultTableModel modeloDestino = (DefaultTableModel) getTableJugadoresElegidos().getModel();
			for (int i = filasSeleccionadas.length - 1; i >= 0; i--) {
				int filaSeleccionada = filasSeleccionadas[i];
				String[] datosJugador = new String[modeloOrigen.getColumnCount()];
				for (int j = 0; j < modeloOrigen.getColumnCount(); j++) {
					datosJugador[j] = (String) modeloOrigen.getValueAt(filaSeleccionada, j);
				}

				// AÑADIR JUGADOR A LA TABLA CONVOCADOS
				modeloDestino.addRow(datosJugador);
				modeloOrigen.removeRow(filaSeleccionada); // Eliminar el jugador de la tabla de origen
			}

			// Habilitar el botón de continuar si hay al menos 7 jugadores para asegurarnos
			// que cumpla la norma
			if (modeloDestino.getRowCount() >= 7) {
				getBtnContinuar().setEnabled(true);
			}
		} else {
			JOptionPane.showMessageDialog(null, "Por favor, selecciona al menos un jugador para añadir.");
		}
	}

	/**
	 * Borra jugadores de la tabla de jugadores convocados.
	 */
	protected void eliminarJugadores() {
		// COJE LOS JUGADORES
		int[] filasSeleccionadas = getTableJugadoresElegidos().getSelectedRows();
		if (filasSeleccionadas.length > 0) {
			DefaultTableModel modeloDestino = (DefaultTableModel) getTableJugadoresElegidos().getModel();
			DefaultTableModel modeloOrigen = (DefaultTableModel) getTableJugadoresAElegir().getModel();
			for (int i = filasSeleccionadas.length - 1; i >= 0; i--) {
				int filaSeleccionada = filasSeleccionadas[i];
				String[] datosJugador = new String[modeloDestino.getColumnCount()];
				for (int j = 0; j < modeloDestino.getColumnCount(); j++) {
					datosJugador[j] = (String) modeloDestino.getValueAt(filaSeleccionada, j);
				}

				modeloDestino.removeRow(filaSeleccionada);
				modeloOrigen.addRow(datosJugador);
			}

			// Deshabilitar el botón de continuar si hay menos de 7 jugadores para seguir
			// compliendo la norma
			if (modeloDestino.getRowCount() < 7) {
				getBtnContinuar().setEnabled(false);
			}
		} else {
			JOptionPane.showMessageDialog(null, "Por favor, selecciona al menos un jugador para eliminar.");
		}
	}

	/**
	 * Finaliza el proceso de anadir equipo.
	 */
	protected void finalizarAnadirEquipo() {
		boolean resultadoAnadirEquipo = serviceManager.registrarEquipo(
				getRbEsProfesionalSi().isSelected(), (String) getCbCategoria().getSelectedItem(),
				getTxtNombreEquipo().getText(), getTxtPrimerEntrenador().getText(), getTxtSegundoEntrenador().getText(),
				obtenerDatosJugadoresElegidos());
		if (resultadoAnadirEquipo) {
			JOptionPane.showMessageDialog(null, "Se ha añadido el equipo con exito.");
			dispose();
		} else {
			JOptionPane.showMessageDialog(contentPane, "No se ha podido añadir el equipo.", "Error",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	/**
	 * Metodo creado para recoger los jugadores elegidos para el equipo
	 * 
	 * @return
	 */
	private List<String> obtenerDatosJugadoresElegidos() {
		List<String> listaJugadores = new ArrayList<>();

		DefaultTableModel modelo = (DefaultTableModel) getTableJugadoresElegidos().getModel();

		for (int i = 0; i < modelo.getRowCount(); i++) {
			String[] datosJugador = new String[modelo.getColumnCount()];
			for (int j = 0; j < modelo.getColumnCount(); j++) {
				datosJugador[j] = (String) modelo.getValueAt(i, j);
			}
			listaJugadores.add(datosJugador[0]);
		}

		return listaJugadores;
	}

	private JButton getBtnContinuarDatos() {
		if (btnContinuarDatos == null) {
			btnContinuarDatos = new JButton("Continuar");
			btnContinuarDatos.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					if (comprobarDatosEquipo()) {
						layout.show(contentPane, "panelJugadoresEquipo");
						rellenarTablaJugadores();
						rellenarTablaJugadoresE();
						getBtnBorrarJugador().setEnabled(false);
						getBtnContinuar().setEnabled(false);
						setTitle("Innovazione Progretti Sportiva España : Menu "+credenciales.getUsuarioActual().getUsername()+" : Añadir equipos deportivos : Asignar jugadores");
					}
				}
			});
		}
		return btnContinuarDatos;
	}

	/**
	 * Comprueba que ha introducido bien los datos el usuario
	 * 
	 * @return
	 */
	protected boolean comprobarDatosEquipo() {
		if (!vacioOBlanco(getTxtNombreEquipo().getText())) {
			if (!vacioOBlanco(getTxtPrimerEntrenador().getText())) {
				if (!vacioOBlanco(getTxtSegundoEntrenador().getText())) {
					if (!getTxtPrimerEntrenador().getText().equals(getTxtSegundoEntrenador().getText())) {
						return true;
					} else {
						JOptionPane.showMessageDialog(contentPane,
								"El mismo entrenador no puede ejercer de primero y segundo entrenador", "Error",
								JOptionPane.ERROR_MESSAGE);
						return false;
					}
				} else {
					JOptionPane.showMessageDialog(contentPane, "El Equipo debe tener Segundo entrenador", "Error",
							JOptionPane.ERROR_MESSAGE);
					return false;

				}
			} else {
				JOptionPane.showMessageDialog(contentPane, "El Equipo debe tener primer entrenador", "Error",
						JOptionPane.ERROR_MESSAGE);
				return false;
			}
		} else {
			JOptionPane.showMessageDialog(contentPane, "El Equipo debe tener un nombre", "Error",
					JOptionPane.ERROR_MESSAGE);
			return false;
		}

	}

	private JButton getBtnContinuar() {
		if (btnContinuar == null) {
			btnContinuar = new JButton("Añadir Equipo");
			btnContinuar.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					finalizarAnadirEquipo();
				}
			});
		}
		return btnContinuar;
	}

	private JScrollPane getScrollPaneJugadoresAElegir() {
		if (scrollPaneJugadoresAElegir == null) {
			scrollPaneJugadoresAElegir = new JScrollPane();
			scrollPaneJugadoresAElegir.setBackground(Color.WHITE);
			scrollPaneJugadoresAElegir.setViewportView(getTableJugadoresAElegir());
		}
		return scrollPaneJugadoresAElegir;
	}

	private JScrollPane getScrollPaneJugadoresElegidos() {
		if (scrollPaneJugadoresElegidos == null) {
			scrollPaneJugadoresElegidos = new JScrollPane();
			scrollPaneJugadoresElegidos.setBackground(Color.WHITE);
			scrollPaneJugadoresElegidos.setViewportView(getTableJugadoresElegidos());
		}
		return scrollPaneJugadoresElegidos;
	}

	private JTextField getTxtPrimerEntrenador() {
		if (txtPrimerEntrenador == null) {
			txtPrimerEntrenador = new JTextField();
			txtPrimerEntrenador.setBackground(Color.WHITE);
			txtPrimerEntrenador.setEditable(false);
			txtPrimerEntrenador.setColumns(10);
		}
		return txtPrimerEntrenador;
	}

	private JTextField getTxtSegundoEntrenador() {
		if (txtSegundoEntrenador == null) {
			txtSegundoEntrenador = new JTextField();
			txtSegundoEntrenador.setBackground(Color.WHITE);
			txtSegundoEntrenador.setEditable(false);
			txtSegundoEntrenador.setColumns(10);
		}
		return txtSegundoEntrenador;
	}

	private JButton getBtnAñadirPrimerEntrenador() {
		if (btnAñadirPrimerEntrenador == null) {
			btnAñadirPrimerEntrenador = new JButton("Añadir 1er Entrenador");
			btnAñadirPrimerEntrenador.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					anadirPrimerEntrenadorTXT();
				}
			});
		}
		return btnAñadirPrimerEntrenador;
	}

	private void anadirPrimerEntrenadorTXT() {
		int filaSeleccionada = getTableEntrenadores().getSelectedRow();
		if (filaSeleccionada != -1) {
			String dni = getTableEntrenadores().getValueAt(filaSeleccionada, 0).toString();
			String nombre = getTableEntrenadores().getValueAt(filaSeleccionada, 1).toString();
			String apellido = getTableEntrenadores().getValueAt(filaSeleccionada, 2).toString();
			String datosEntrenador = dni + "- " + nombre + " " + apellido;
			getTxtPrimerEntrenador().setText(datosEntrenador);
		} else {
			JOptionPane.showMessageDialog(null, "Por favor, selecciona un entrenador de la tabla.");
		}
	}

	private JButton getBtnAñadirSegundoEntrenador() {
		if (btnAñadirSegundoEntrenador == null) {
			btnAñadirSegundoEntrenador = new JButton("Añadir 2do Entrenador");
			btnAñadirSegundoEntrenador.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					anadirSegundoEntrenadorTXT();
				}
			});
		}
		return btnAñadirSegundoEntrenador;
	}

	private void anadirSegundoEntrenadorTXT() {
		int filaSeleccionada = getTableEntrenadores().getSelectedRow();
		if (filaSeleccionada != -1) {
			String dni = getTableEntrenadores().getValueAt(filaSeleccionada, 0).toString();
			String nombre = getTableEntrenadores().getValueAt(filaSeleccionada, 1).toString();
			String apellido = getTableEntrenadores().getValueAt(filaSeleccionada, 2).toString();
			String datosEntrenador = dni + "- " + nombre + " " + apellido;
			getTxtSegundoEntrenador().setText(datosEntrenador);
		} else {
			JOptionPane.showMessageDialog(null, "Por favor, selecciona un entrenador de la tabla.");
		}
	}

	/**
	 * Genera los strings de los entrenadores para ser escogidos en la tabla como
	 * opcion a primer o segundo entrenador
	 */
	private void cargarEntrenadores() {
		DefaultTableModel model = new DefaultTableModel();
		String[] columnas = new String[] { "DNI", "Nombre", "Apellido", "Salario" };
		for (String col : columnas) {
			model.addColumn(col);
		}
		List<String[]> entrenadores = serviceManager.getEntrenadores();
		for (String[] entrenador : entrenadores) {
			model.addRow(entrenador);
		}
		getTableEntrenadores().setModel(model);
	}

	/**
	 * Rellena la tabla con jugadores posibles para la categoría electa.
	 */
	private void rellenarTablaJugadores() {
		DefaultTableModel model = new DefaultTableModel();
		String[] columnas = new String[] { "DNI", "Nombre", "Apellido", "Fecha Nacimiento", "Salario" };
		for (String col : columnas) {
			model.addColumn(col);
		}
		List<String[]> jugadores = serviceManager.getJugadores((String) getCbCategoria().getSelectedItem());
		for (String[] jugador : jugadores) {
			model.addRow(jugador);
		}
		getTableJugadoresAElegir().setModel(model);
	}

	private void rellenarTablaJugadoresE() {
		DefaultTableModel model = new DefaultTableModel();
		String[] columnas = new String[] { "DNI", "Nombre", "Apellido", "Fecha Nacimiento", "Salario" };
		for (String col : columnas) {
			model.addColumn(col);
		}
		getTableJugadoresElegidos().setModel(model);
	}

	private JTable getTableJugadoresAElegir() {
		if (tableJugadoresAElegir == null) {
			tableJugadoresAElegir = new JTable();
			tableJugadoresAElegir.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
			tableJugadoresAElegir.setBackground(Color.WHITE);
			tableJugadoresAElegir.getTableHeader().setReorderingAllowed(false);
			tableJugadoresAElegir.setDefaultEditor(Object.class, null);
		}
		return tableJugadoresAElegir;
	}

	private JTable getTableJugadoresElegidos() {
		if (tableJugadoresElegidos == null) {
			tableJugadoresElegidos = new JTable();
			tableJugadoresElegidos.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
			tableJugadoresElegidos.setBackground(Color.WHITE);
			tableJugadoresElegidos.getTableHeader().setReorderingAllowed(false);
			tableJugadoresElegidos.setDefaultEditor(Object.class, null);
		}
		return tableJugadoresElegidos;
	}

	private JPanel getPanelBotones() {
		if (panelBotones == null) {
			panelBotones = new JPanel();
			panelBotones.setBackground(Color.WHITE);
			panelBotones.setAlignmentX(Component.LEFT_ALIGNMENT);
			panelBotones.setLayout(new BorderLayout(0, 0));
			panelBotones.add(getBtAtras1(), BorderLayout.WEST);
			panelBotones.add(getBtnContinuar(), BorderLayout.EAST);
			panelBotones.add(getPanelAnadirBorrar(), BorderLayout.CENTER);
		}
		return panelBotones;
	}

	private JLabel getLblEntrenadoresAElegir() {
		if (lblEntrenadoresAElegir == null) {
			lblEntrenadoresAElegir = new JLabel("Entrenadores disponibles:");
			lblEntrenadoresAElegir.setFont(new Font("Arial Black", Font.BOLD, 12));
		}
		return lblEntrenadoresAElegir;
	}

	private JButton getBtnBorrarJugador() {
		if (btnBorrarJugador == null) {
			btnBorrarJugador = new JButton("Borrar Jugador");
			btnBorrarJugador.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					eliminarJugadores();
				}
			});
		}
		return btnBorrarJugador;
	}

	private JPanel getPanelAnadirBorrar() {
		if (panelAnadirBorrar == null) {
			panelAnadirBorrar = new JPanel();
			panelAnadirBorrar.setBackground(Color.WHITE);
			panelAnadirBorrar.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
			panelAnadirBorrar.add(getBtnAnadirJugador());
			panelAnadirBorrar.add(getBtnBorrarJugador());
		}
		return panelAnadirBorrar;
	}

	private JPanel getPanelCabecera() {
		if (panelCabecera == null) {
			panelCabecera = new JPanel();
			panelCabecera.setBackground(Color.WHITE);
			panelCabecera.setLayout(new BorderLayout(0, 0));
			panelCabecera.add(getLblTablaElegir(), BorderLayout.WEST);
			panelCabecera.add(getLblTableElegido(), BorderLayout.EAST);
		}
		return panelCabecera;
	}

	private JLabel getLblTablaElegir() {
		if (lblTablaElegir == null) {
			lblTablaElegir = new JLabel("Jugadores disponibles:");
			lblTablaElegir.setFont(new Font("Arial Black", Font.BOLD, 12));
			lblTablaElegir.setLabelFor(getTableJugadoresAElegir());
		}
		return lblTablaElegir;
	}

	private JLabel getLblTableElegido() {
		if (lblTableElegido == null) {
			lblTableElegido = new JLabel("Jugadores convocados:");
			lblTableElegido.setFont(new Font("Arial Black", Font.BOLD, 12));
			lblTableElegido.setLabelFor(getTableJugadoresElegidos());
		}
		return lblTableElegido;
	}

	private JTable getTableEntrenadores() {
		if (tableEntrenadores == null) {
			tableEntrenadores = new JTable();
			tableEntrenadores.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			tableEntrenadores.setBackground(Color.WHITE);
			tableEntrenadores.getTableHeader().setReorderingAllowed(false);
			tableEntrenadores.setDefaultEditor(Object.class, null);
		}
		return tableEntrenadores;
	}

	private JButton getBtnSalir() {
		if (btnSalir == null) {
			btnSalir = new JButton("Salir");
			btnSalir.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					cerrar();
				}
			});
		}
		return btnSalir;
	}

	private void cerrar() {
		this.dispose();
	}
}
