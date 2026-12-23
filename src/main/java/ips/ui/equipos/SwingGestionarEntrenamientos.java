
package ips.ui.equipos;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Date;
import java.util.List;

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
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import com.toedter.calendar.JDateChooser;

import ips.service.CredencialesService;
import ips.service.EmpleadosService;
import ips.ui.sesion.SwingVentanaAministrador;
import net.miginfocom.swing.MigLayout;

public class SwingGestionarEntrenamientos extends JDialog {

	/**
	 * 
	 */
	private EmpleadosService service;
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private CardLayout layout;
	private JPanel panelPrincipal;
	private JPanel panelDatos;
	private JButton btnContinuar;
	private JPanel panelInstalacionesDisponiblesHorario;
	private JDateChooser dcFechaInicio;
	private JLabel lblSelecionarDiaEntrenamiento;
	private JPanel panelHoraInicioSpinner;
	private JSpinner spHoraIni;
	private JLabel lb1;
	private JSpinner spMinIni;
	private JLabel lblSeleccionarHoraInicio;
	private JLabel lblSeleccionarHoraFinal;
	private JPanel panelHoraFinSpinner;
	private JSpinner spHoraFin;
	private JLabel lb1_1;
	private JSpinner spMinFin;
	private JLabel lblDiaEntramiento;
	private JButton btnsalir;
	private JPanel panelEquipos;
	private JScrollPane panelTablaEquipos;
	private JTable tableEquipos;
	private JPanel panelEquipoElegido;
	private JLabel lblEquipoElegido;
	private JTextField txtEquipoElegido;
	private JScrollPane panelTablaInstalaciones;
	private JTable tableInstalaciones;
	private JLabel lblEquiposDisponibles;
	private JLabel lblInstalacionesDisponibles;
	private JPanel panelInstalacionElegida;
	private JLabel lblInstalacionElegida;
	private JTextField txtInstalacionElegida;
	private CredencialesService credenciales;

	/**
	 * Create the frame.
	 * 
	 * @param serviceManager
	 */
	public SwingGestionarEntrenamientos(EmpleadosService serviceManager, CredencialesService cred) {
		this.credenciales = cred;
		this.service = serviceManager;
		setBounds(100, 100, 900, 350);
		setMinimumSize(new Dimension(900, 300));
		setIconImage(Toolkit.getDefaultToolkit().getImage(SwingVentanaAministrador.class.getResource("/ips/img/logo.png")));
		setTitle("Innovazione Progretti Sportiva España : Menu "+credenciales.getUsuarioActual().getUsername()+" : Gestion de entrenamientos");
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		this.setModal(true);

		this.layout = new CardLayout(0, 0);
		contentPane.setLayout(layout);
		contentPane.add(getPanelPrincipal(), "panelPrincipal");
		mostrarHorarios();
		configurarSpinners();
		this.rellenaEquiposDisponibles();
	}

	/////////////////////////////////////////////////////////////////////////////

	/**
	 * Rellena para los datos de fecha elegidos, las instalacines deportivas
	 * disponibles para asignar al entrenamiento.
	 */
	private void rellenaInstalacionesDisponibles() {
		DefaultTableModel model = new DefaultTableModel();
		String[] columnas = new String[] { "ID", "Nombre" };
		for (String col : columnas) {
			model.addColumn(col);
		}
		List<String[]> instalaciones = service.obtenerInstalacionesTable();
		for (String[] instalacion : instalaciones) {
			model.addRow(instalacion);
		}
		getTableInstalaciones().setModel(model);
	}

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
	 * Configura los spinner para que se autoregulen 
	 */
	private void configurarSpinners() {
		spHoraIni.addChangeListener(e -> actualizarHoraFin());
		spMinIni.addChangeListener(e -> actualizarHoraFin());
	}

	/**
	 * Configuracion automatica aplicada a los spinners
	 */
	private void actualizarHoraFin() {
		int horaIni = (Integer) spHoraIni.getValue();
		int minIni = (Integer) spMinIni.getValue();

		int nuevaHoraFin = horaIni;
		int nuevosMinFin = minIni + 60;

		if (nuevosMinFin >= 60) {
			nuevaHoraFin++;
			nuevosMinFin -= 60;
		}

		getSpHoraFin().setModel(new SpinnerNumberModel(nuevaHoraFin, nuevaHoraFin, 23, 1));
		JSpinner.DefaultEditor editor1 = (JSpinner.DefaultEditor) getSpHoraFin().getEditor();
		editor1.getTextField().setEditable(false);
		getSpHoraFin().setEditor(editor1);
		/////////////////////////////////////////////////////////////////////////
		getSpMinFin().setModel(new SpinnerNumberModel(nuevosMinFin, nuevosMinFin, 59, 1));
		JSpinner.DefaultEditor editor2 = (JSpinner.DefaultEditor) getSpMinFin().getEditor();
		editor2.getTextField().setEditable(false);
		getSpMinFin().setEditor(editor2);

		int horaFinActual = (Integer) getSpHoraFin().getValue();
		if (horaFinActual < nuevaHoraFin
				|| (horaFinActual == nuevaHoraFin && (Integer) getSpMinFin().getValue() < nuevosMinFin)) {
			getSpHoraFin().setValue(nuevaHoraFin);
			getSpMinFin().setValue(nuevosMinFin);
		}
	}

	private void finalizarEntrenamiento() {
		int id_equipo = Integer
				.parseInt(getTableEquipos().getValueAt(getTableEquipos().getSelectedRow(), 0).toString());
		int id_instalacion = Integer
				.parseInt(getTableInstalaciones().getValueAt(getTableInstalaciones().getSelectedRow(), 0).toString());
		String fechaEntrenamiento = obtenerDatosDelDia(dcFechaInicio.getDate());
		String horaInicio = String.format("%02d:%02d", getSpHoraIni().getValue(), getSpMinIni().getValue());
		String horaFinal = String.format("%02d:%02d", getSpHoraFin().getValue(), getSpMinFin().getValue());
		boolean result = this.service.registrarEntrenamiento(id_equipo, id_instalacion, fechaEntrenamiento, horaInicio,
				horaFinal);
		if (result) {
			JOptionPane.showMessageDialog(contentPane, "¡El entrenamiento se ha registrado con exito!", "Aviso",
					JOptionPane.INFORMATION_MESSAGE);
			this.dispose();
		} else {
			JOptionPane.showMessageDialog(contentPane, "No se ha podido registrar el entrenamiento", "Error",
					JOptionPane.ERROR_MESSAGE);
		}

	}

	/**
	 * Comprueba si hay un equipo y una instalacion seleccionada para formalizar el
	 * entrenamiento.
	 */
	private void comprobarBotonContinuar() {
		if (getTableEquipos().getSelectedRow() != -1 && getTableInstalaciones().getSelectedRow() != -1) {
			getBtnContinuar().setEnabled(true);
		} else {
			getBtnContinuar().setEnabled(false);
		}
	}

	private void actualizaInstalacionesDisponibles() {
		// es necesario escoger como minimo la fecha
		if (dcFechaInicio.getDate() == null) {
			return;
		}
		// -- PARTE DE LA VENTANA
		getPanelInstalacionesDisponiblesHorario().setVisible(true);
		setBounds(100, 100, 1250, 350);
		setMinimumSize(new Dimension(1250, 300));
		// -- PARTE LOGICA
		DefaultTableModel model = new DefaultTableModel();
		String[] columnas = new String[] { "ID", "Nombre" };
		for (String col : columnas) {
			model.addColumn(col);
		}
		//
		String datosDelDia = obtenerDatosDelDia(dcFechaInicio.getDate());
		int horaIni = (Integer) getSpHoraIni().getValue();
		int minIni = (Integer) getSpMinIni().getValue();
		int horaFin = (Integer) getSpHoraFin().getValue();
		int minFin = (Integer) getSpMinFin().getValue();
		//
		List<String[]> instalaciones = service.obtenerInstalacionesParaHorario(datosDelDia, horaIni, minIni, horaFin,
				minFin);
		for (String[] instalacion : instalaciones) {
			model.addRow(instalacion);
		}
		getTableInstalaciones().setModel(model);
		if (instalaciones.size() == 0) {
			JOptionPane.showMessageDialog(contentPane,
					"No se han encontrado instalaciones \n para el dia y hora seleccionados", "Error",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	//////////////////////////////////////////////////////////////////////////////

	private JPanel getPanelPrincipal() {
		if (panelPrincipal == null) {
			panelPrincipal = new JPanel();
			panelPrincipal.setBackground(Color.WHITE);
			panelPrincipal.setLayout(new BorderLayout(0, 0));
			panelPrincipal.add(getPanelDatos(), BorderLayout.CENTER);
			panelPrincipal.add(getPanelInstalacionesDisponiblesHorario(), BorderLayout.EAST);
			panelPrincipal.add(getPanelEquipos(), BorderLayout.WEST);
		}
		return panelPrincipal;
	}

	private void mostrarHorarios() {
		DefaultTableModel model = new DefaultTableModel();
		String[] columnas = new String[] { "Hora inicio", "Hora final", "Dia", "Propietario", "Instalacion", "ID" };
		for (String col : columnas) {
			model.addColumn(col);
		}
		List<String[]> horarios = service.getHorariosInstalaciones();
		for (String[] horario : horarios) {
			model.addRow(horario);
		}
	}

	private JPanel getPanelDatos() {
		if (panelDatos == null) {
			panelDatos = new JPanel();
			panelDatos.setBackground(Color.WHITE);
			panelDatos.setLayout(new MigLayout("", "[grow][][grow][grow]",
					"[][][grow][][grow][grow][][][][][][][][][][][][][][][][][][]"));
			panelDatos.add(getLblDiaEntramiento(), "cell 1 0");
			panelDatos.add(getLblSelecionarDiaEntrenamiento(), "cell 1 2,alignx trailing,growy");
			panelDatos.add(getDcFechaInicio(), "cell 1 3,grow");
			panelDatos.add(getLblSeleccionarHoraInicio(), "cell 1 4,alignx trailing,growy");
			panelDatos.add(getPanelHoraInicioSpinner(), "cell 1 5,growx,aligny center");
			panelDatos.add(getLblSeleccionarHoraFinal(), "cell 1 6,alignx trailing,growy");
			panelDatos.add(getPanelHoraFinSpinner(), "cell 1 7,growx,aligny center");
			panelDatos.add(getBtnContinuar(), "cell 1 9,grow");
			panelDatos.add(getBtnsalir(), "cell 1 10,grow");
		}
		return panelDatos;
	}

	private JButton getBtnContinuar() {
		if (btnContinuar == null) {
			btnContinuar = new JButton("Asignar Entrenamiento");
			btnContinuar.setEnabled(false);
			btnContinuar.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					finalizarEntrenamiento();
				}
			});
		}
		return btnContinuar;
	}

	public JPanel getPanelInstalacionesDisponiblesHorario() {
		if (panelInstalacionesDisponiblesHorario == null) {
			panelInstalacionesDisponiblesHorario = new JPanel();
			panelInstalacionesDisponiblesHorario.setBorder(null);
			panelInstalacionesDisponiblesHorario.setBackground(Color.WHITE);
			panelInstalacionesDisponiblesHorario.setLayout(new BorderLayout(0, 0));
			panelInstalacionesDisponiblesHorario.add(getLblInstalacionesDisponibles(), BorderLayout.NORTH);
			panelInstalacionesDisponiblesHorario.add(getPanelTablaInstalaciones(), BorderLayout.CENTER); 
																										
			panelInstalacionesDisponiblesHorario.add(getPanelInstalacionElegida(), BorderLayout.SOUTH);
			panelInstalacionesDisponiblesHorario.setVisible(false);
		}
		return panelInstalacionesDisponiblesHorario;
	}
	
	private JDateChooser getDcFechaInicio() {
		if (dcFechaInicio == null) {
			dcFechaInicio = new JDateChooser();

			dcFechaInicio.addPropertyChangeListener("date", new PropertyChangeListener() {
				@Override
				public void propertyChange(PropertyChangeEvent evt) {
					Date selectedDate = (Date) evt.getNewValue();
					if (selectedDate != null) {
						LocalDate selectedLocalDate = new java.sql.Date(selectedDate.getTime()).toLocalDate();
						LocalDate today = LocalDate.now();

						if (selectedLocalDate.isEqual(today)) {
							LocalTime now = LocalTime.now();
							int hora = now.getHour();
							int minutos = now.getMinute();

							getSpHoraIni().setModel(new SpinnerNumberModel(hora, hora, 22, 1));
							getSpMinIni().setModel(new SpinnerNumberModel(minutos, minutos, 59, 1));
							actualizarHoraFin();
							
						} else {
							getSpHoraIni().setModel(new SpinnerNumberModel(8, 6, 22, 1));
							getSpMinIni().setModel(new SpinnerNumberModel(0, 0, 59, 1));
							actualizarHoraFin();
						}

						actualizaInstalacionesDisponibles();
						getBtnContinuar().setEnabled(false);
					}
				}
			});

			dcFechaInicio.setDateFormatString("dd/MM/yyyy");
			dcFechaInicio.setMinSelectableDate(new java.util.Date());
		}
		return dcFechaInicio;
	}

	private String obtenerDatosDelDia(Date fecha) {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		return sdf.format(fecha);
	}

	private JLabel getLblSelecionarDiaEntrenamiento() {
		if (lblSelecionarDiaEntrenamiento == null) {
			lblSelecionarDiaEntrenamiento = new JLabel("Seleccione el dia del entrenamiento: ");
			lblSelecionarDiaEntrenamiento.setLabelFor(getDcFechaInicio());
		}
		return lblSelecionarDiaEntrenamiento;
	}

	private JPanel getPanelHoraInicioSpinner() {
		if (panelHoraInicioSpinner == null) {
			panelHoraInicioSpinner = new JPanel();
			panelHoraInicioSpinner.setBackground(Color.WHITE);
			panelHoraInicioSpinner.add(getSpHoraIni());
			panelHoraInicioSpinner.add(getLb1());
			panelHoraInicioSpinner.add(getSpMinIni());
		}
		return panelHoraInicioSpinner;
	}

	private JSpinner getSpHoraIni() {
		if (spHoraIni == null) {
			spHoraIni = new JSpinner();
			spHoraIni.setModel(new SpinnerNumberModel(8, 6, 22, 1));
			JSpinner.DefaultEditor editor = (JSpinner.DefaultEditor) spHoraIni.getEditor();
			editor.getTextField().setEditable(false);
			spHoraIni.setEditor(editor);
			spHoraIni.addChangeListener(e -> {
				this.actualizaInstalacionesDisponibles();
			});
		}
		return spHoraIni;
	}

	private JLabel getLb1() {
		if (lb1 == null) {
			lb1 = new JLabel(":");
		}
		return lb1;
	}

	private JSpinner getSpMinIni() {
		if (spMinIni == null) {
			spMinIni = new JSpinner();
			spMinIni.setModel(new SpinnerNumberModel(0, 0, 59, 1));
			JSpinner.DefaultEditor editor = (JSpinner.DefaultEditor) spMinIni.getEditor();
			editor.getTextField().setEditable(false);
			spMinIni.setEditor(editor);
			spMinIni.addChangeListener(e -> {
				this.actualizaInstalacionesDisponibles();
			});
		}
		return spMinIni;
	}

	private JLabel getLblSeleccionarHoraInicio() {
		if (lblSeleccionarHoraInicio == null) {
			lblSeleccionarHoraInicio = new JLabel("Selecciona la hora de inicio:");
			lblSeleccionarHoraInicio.setLabelFor(getPanelHoraInicioSpinner());
		}
		return lblSeleccionarHoraInicio;
	}

	private JLabel getLblSeleccionarHoraFinal() {
		if (lblSeleccionarHoraFinal == null) {
			lblSeleccionarHoraFinal = new JLabel("Selecciona la hora de fin:");
			lblSeleccionarHoraFinal.setLabelFor(getPanelHoraFinSpinner());
		}
		return lblSeleccionarHoraFinal;
	}

	private JPanel getPanelHoraFinSpinner() {
		if (panelHoraFinSpinner == null) {
			panelHoraFinSpinner = new JPanel();
			panelHoraFinSpinner.setBackground(Color.WHITE);
			panelHoraFinSpinner.add(getSpHoraFin());
			panelHoraFinSpinner.add(getLb1_1());
			panelHoraFinSpinner.add(getSpMinFin());

		}
		return panelHoraFinSpinner;
	}

	private JSpinner getSpHoraFin() {
		if (spHoraFin == null) {
			spHoraFin = new JSpinner();
			spHoraFin.setModel(new SpinnerNumberModel(9, 7, 23, 1));
			JSpinner.DefaultEditor editor = (JSpinner.DefaultEditor) spHoraFin.getEditor();
			editor.getTextField().setEditable(false);
			spHoraFin.setEditor(editor);
			spHoraFin.addChangeListener(e -> {
				this.actualizaInstalacionesDisponibles();
			});
		}
		return spHoraFin;
	}

	private JLabel getLb1_1() {
		if (lb1_1 == null) {
			lb1_1 = new JLabel(":");
		}
		return lb1_1;
	}

	private JSpinner getSpMinFin() {
		if (spMinFin == null) {
			spMinFin = new JSpinner();
			spMinFin.setModel(new SpinnerNumberModel(0, 0, 59, 1));
			JSpinner.DefaultEditor editor = (JSpinner.DefaultEditor) spMinFin.getEditor();
			editor.getTextField().setEditable(false);
			spMinFin.setEditor(editor);
			spMinFin.addChangeListener(e -> {
				this.actualizaInstalacionesDisponibles();
			});
		}
		return spMinFin;
	}

	private JLabel getLblDiaEntramiento() {
		if (lblDiaEntramiento == null) {
			lblDiaEntramiento = new JLabel("Horario del entrenamiento:");
			lblDiaEntramiento.setFont(new Font("Arial Black", Font.BOLD, 12));
		}
		return lblDiaEntramiento;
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

	private JPanel getPanelEquipos() {
		if (panelEquipos == null) {
			panelEquipos = new JPanel();
			panelEquipos.setBackground(Color.WHITE);
			panelEquipos.setLayout(new BorderLayout(0, 0));
			panelEquipos.add(getPanelTabla_1());
			panelEquipos.add(getPanelEquipoElegido(), BorderLayout.SOUTH);
			panelEquipos.add(getLblEquiposDisponibles_1(), BorderLayout.NORTH);
		}
		return panelEquipos;
	}

	private JScrollPane getPanelTabla_1() {
		if (panelTablaEquipos == null) {
			panelTablaEquipos = new JScrollPane();
			panelTablaEquipos.setPreferredSize(new Dimension(600, 100));
			panelTablaEquipos.setBorder(new LineBorder(new Color(0, 0, 0)));
			panelTablaEquipos.setViewportView(getTableEquipos());
		}
		return panelTablaEquipos;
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
						} else {
							getTxtEquipoElegido().setText("Ningun equipo seleccionado");
						}
					}

					comprobarBotonContinuar();
				}
			});
		}
		return tableEquipos;
	}

	private JPanel getPanelEquipoElegido() {
		if (panelEquipoElegido == null) {
			panelEquipoElegido = new JPanel();
			panelEquipoElegido.setBackground(new Color(255, 255, 255));
			panelEquipoElegido.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
			panelEquipoElegido.add(getLblEquipoElegido());
			panelEquipoElegido.add(getTxtEquipoElegido());
		}
		return panelEquipoElegido;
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

	private JScrollPane getPanelTablaInstalaciones() {
		if (panelTablaInstalaciones == null) {
			panelTablaInstalaciones = new JScrollPane(getTableInstalaciones());
			panelTablaInstalaciones.setBorder(new LineBorder(new Color(0, 0, 0)));
			panelTablaInstalaciones.setPreferredSize(new Dimension(282, 100));
		}
		return panelTablaInstalaciones;
	}

	private JTable getTableInstalaciones() {
		if (tableInstalaciones == null) {
			tableInstalaciones = new JTable();
			tableInstalaciones.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			tableInstalaciones.setBackground(Color.WHITE);
			tableInstalaciones.getTableHeader().setReorderingAllowed(false);
			tableInstalaciones.setDefaultEditor(Object.class, null);
			this.rellenaInstalacionesDisponibles();

			DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
			centerRenderer.setHorizontalAlignment(JLabel.CENTER);

			tableInstalaciones.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
			tableInstalaciones.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);

			tableInstalaciones.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
				@Override
				public void valueChanged(ListSelectionEvent event) {
					if (!event.getValueIsAdjusting()) {
						int selectedRow = tableInstalaciones.getSelectedRow();
						if (selectedRow != -1) {
							String nombreInstalacion = (String) tableInstalaciones.getValueAt(selectedRow, 1);
							getTxtInstalacionElegida().setText(nombreInstalacion);
							comprobarBotonContinuar();
						} else {
							getTxtInstalacionElegida().setText("Ninguna instalacion seleccionada");
						}
					}
				}
			});

		}
		return tableInstalaciones;
	}

	private JLabel getLblEquiposDisponibles_1() {
		if (lblEquiposDisponibles == null) {
			lblEquiposDisponibles = new JLabel("Equipos disponibles:");
			lblEquiposDisponibles.setFont(new Font("Arial Black", Font.BOLD, 12));
			lblEquiposDisponibles.setBackground(Color.WHITE);
		}
		return lblEquiposDisponibles;
	}

	private JLabel getLblInstalacionesDisponibles() {
		if (lblInstalacionesDisponibles == null) {
			lblInstalacionesDisponibles = new JLabel("Instalaciones Disponibles:");
			lblInstalacionesDisponibles.setFont(new Font("Arial Black", Font.BOLD, 12));
			lblInstalacionesDisponibles.setBackground(new Color(255, 255, 255));
		}
		return lblInstalacionesDisponibles;
	}

	private JPanel getPanelInstalacionElegida() {
		if (panelInstalacionElegida == null) {
			panelInstalacionElegida = new JPanel();
			panelInstalacionElegida.setBackground(Color.WHITE);
			panelInstalacionElegida.add(getLblInstalacionElegida());
			panelInstalacionElegida.add(getTxtInstalacionElegida());
		}
		return panelInstalacionElegida;
	}

	private JLabel getLblInstalacionElegida() {
		if (lblInstalacionElegida == null) {
			lblInstalacionElegida = new JLabel("Instalacion elegida: ");
			lblInstalacionElegida.setBackground(Color.WHITE);
		}
		return lblInstalacionElegida;
	}

	private JTextField getTxtInstalacionElegida() {
		if (txtInstalacionElegida == null) {
			txtInstalacionElegida = new JTextField();
			txtInstalacionElegida.setFocusable(false);
			txtInstalacionElegida.setText("Ninguna instalacion seleccionada");
			txtInstalacionElegida.setEditable(false);
			txtInstalacionElegida.setColumns(20);
			txtInstalacionElegida.setBackground(Color.WHITE);
		}
		return txtInstalacionElegida;
	}
}
