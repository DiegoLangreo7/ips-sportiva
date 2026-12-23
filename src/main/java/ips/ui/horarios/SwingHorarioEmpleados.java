
package ips.ui.horarios;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.SystemColor;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

import com.toedter.calendar.JDateChooser;

import ips.service.EmpleadosService;
import ips.util.Util;

/**
 * Interfaz de usuario que permite ver los empleados existentes y modificarlos o
 * eliminarlos
 * 
 * @author David
 *
 */

public class SwingHorarioEmpleados extends JDialog {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private int id_empleado;
	private int id_horario_semanal;
	private int id_horario_diario;

	private EmpleadosService service;
	private JPanel panelPrincipal;
	private JPanel contentPane;
	private JPanel panelEscoger;
	private JScrollPane panelTabla;
	private JTable table;
	private JPanel pnTitulos;
	private JLabel lbEmpleados;
	private JLabel lbDatos;
	private JPanel panelSalir;
	private JButton btSalir;
	private JPanel panelHorarioSemanal;
	private JPanel panelEmpleado;
	private JLabel lbHorario;
	private JPanel panelEmpleadoTitulo;
	private JPanel panelEmpleadoDatos;
	private JPanel panelAjusteHorario;
	private JPanel panelLunes;
	private JPanel panelTituloLunes;
	private JLabel lbLunes;
	private JPanel panelDatosLunes;
	private JLabel lbHIniLunes;
	private JTextField txHIniLunes;
	private JLabel lbHFinLunes;
	private JTextField txHFinLunes;
	private JPanel panelMartes;
	private JPanel panelTituloMartes;
	private JLabel lbMartes;
	private JPanel panelDatosMartes;
	private JLabel lbHIniMartes;
	private JTextField txHIniMartes;
	private JLabel lbHFinMartes;
	private JTextField txHFinMartes;
	private JPanel panelMiercoles;
	private JPanel panelTituloMiercoles;
	private JLabel lbMiercoles;
	private JPanel panelDatosMiercoles;
	private JLabel lbHIniMiercoles;
	private JTextField txHIniMiercoles;
	private JLabel lbHFinMiercoles;
	private JTextField txHFinMiercoles;
	private JPanel panelJueves;
	private JPanel panelTituloJueves;
	private JLabel lbJueves;
	private JPanel panelDatosJueves;
	private JLabel lbHIniJueves;
	private JTextField txHIniJueves;
	private JLabel lbHFinJueves;
	private JTextField txHFinJueves;
	private JPanel panelViernes;
	private JPanel panelTituloViernes;
	private JLabel lbViernes;
	private JPanel panelDatosViernes;
	private JLabel lbHIniViernes;
	private JTextField txHIniViernes;
	private JLabel lbHFinViernes;
	private JTextField txHFinViernes;
	private JPanel panelSabado;
	private JPanel panelTituloSabado;
	private JLabel lbSabado;
	private JPanel panelDatosSabado;
	private JLabel lbHIniSabado;
	private JTextField txHIniSabado;
	private JLabel lbHFinSabado;
	private JTextField txHFinSabado;
	private JPanel panelDomingo;
	private JPanel panelTituloDomingo;
	private JLabel lbDomingo;
	private JPanel panelDatosDomingo;
	private JLabel lbHIniDomingo;
	private JTextField txHIniDomingo;
	private JLabel lbHFinDomingo;
	private JTextField txHFinDomingo;
	private JPanel panelBotonera;
	private JLabel lbDatosEmpleadoSeleccionado;
	private JLabel lbDNI;
	private JTextField txApellidos;
	private JLabel lbNombre;
	private JLabel lbApellidos;
	private JTextField txDni;
	private JTextField txNombre;
	private JPanel panelHorarioDiarioSemanal;
	private JPanel panelHoraIniFin;
	private JRadioButton rdHorarioSemanal;
	private JRadioButton rdHorarioDiario;
	private final ButtonGroup buttonGroup = new ButtonGroup();
	private JPanel panelHoraInicio1;
	private JPanel panelHoraFin1;
	private JPanel panelDia1;
	private JLabel lbHoraInicio;
	private JPanel panelHoraInicioTitulo;
	private JPanel panelHoraInicioSpinner;
	private JPanel panelHoraFinTitulo;
	private JPanel panelHoraFinSpinner;
	private JLabel lbHoraFin;
	private JPanel panelDiaTitulo;
	private JPanel panelDiaComboBox;
	private JLabel lbDia;
	private JSpinner spHoraIni;
	private JLabel lb1;
	private JSpinner spMinIni;
	private JSpinner spHoraFin;
	private JLabel lb1_1;
	private JSpinner spMinFin;
	private JButton btReiniciar;
	private JButton btConfirmar;
	private JPanel panelEscogerSouth;
	private JDateChooser dcFecha;
	private JPanel panelHorarioCard;
	private JPanel panelHorarioDiario;
	private CardLayout layoutHorario;
	private JLabel lbDiaDiario;
	private JPanel panelDatosDiaDiario;
	private JLabel lbHIniDiaDiario;
	private JTextField txHIniDiaDiario;
	private JLabel lbHFinDiaDiario;
	private JTextField txHFinDiaDiario;
	private JButton btEliminar;
	private JScrollPane scrollPane;
	private JTextArea txHorariosDiariosDisponibles;
	private JButton btActualizarVista;

	private int totalMinutosSemanal = 0;

	/**
	 * Create the frame.
	 */
	public SwingHorarioEmpleados(EmpleadosService service) {
		setTitle("Innovazione Progretti Sportiva : Añadir Horarios Empleados");
		setIconImage(Toolkit.getDefaultToolkit().getImage(SwingHorarioEmpleados.class.getResource("/ips/img/logo.png")));
		id_empleado = -1;
		id_horario_diario = -1;
		id_horario_semanal = -1;
		this.service = service;
		setModal(true);
		setBounds(100, 100, 1153, 611);
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new CardLayout(0, 0));
		contentPane.add(getPanelPrincipal(), "panelPrincipal");

		mostrarEmpleados();
		activarYDesactivar(true);
		layoutHorario.show(getPanelHorarioCard(), "HorarioDiario");
	}

	private JPanel getPanelPrincipal() {
		if (panelPrincipal == null) {
			panelPrincipal = new JPanel();
			panelPrincipal.setBackground(Color.WHITE);
			panelPrincipal.setLayout(new BorderLayout(0, 0));
			panelPrincipal.add(getPanelTabla(), BorderLayout.WEST);
			panelPrincipal.add(getPanelEscoger(), BorderLayout.CENTER);
			panelPrincipal.add(getPnTitulos(), BorderLayout.NORTH);
			panelPrincipal.add(getPanelSalir(), BorderLayout.SOUTH);
			panelPrincipal.add(getPanelHorarioCard(), BorderLayout.EAST);

		}
		return panelPrincipal;
	}

	private JPanel getPanelEscoger() {
		if (panelEscoger == null) {
			panelEscoger = new JPanel();
			panelEscoger.setBackground(Color.WHITE);
			panelEscoger.setBorder(new LineBorder(new Color(0, 0, 0)));
			panelEscoger.setLayout(new GridLayout(2, 1, 5, 20));
			panelEscoger.add(getPanel_1());
			panelEscoger.add(getPanelEscogerSouth());
		}
		return panelEscoger;
	}

	private JScrollPane getPanelTabla() {
		if (panelTabla == null) {
			panelTabla = new JScrollPane();
			panelTabla.setBackground(Color.WHITE);
			panelTabla.setBorder(new LineBorder(new Color(0, 0, 0)));
			panelTabla.setViewportView(getTable());
		}
		return panelTabla;
	}

	private JTable getTable() {
		if (table == null) {
			table = new JTable();
			table.setBackground(Color.WHITE);
			table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			table.getTableHeader().setReorderingAllowed(false);
			table.setDefaultEditor(Object.class, null);
			table.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
				@Override
				public void valueChanged(ListSelectionEvent event) {
					comprobarFilaSeleccionada(event);
				}
			});
		}
		return table;
	}

	/**
	 * Comprueba la fila seleccionada por el usuario y muestra los datos en el
	 * formulario
	 * 
	 * @param event
	 */
	private void comprobarFilaSeleccionada(ListSelectionEvent event) {
		if (!event.getValueIsAdjusting()) {
			int filaSeleccionada = table.getSelectedRow();
			if (filaSeleccionada != -1) {
				id_empleado = Integer.parseInt((String) table.getValueAt(filaSeleccionada, 0));
				getBtActualizarVista().setEnabled(true);
				mostrarDatos();
			}
		}
	}

	/**
	 * Muestra los datos a modificar por el usuario en el formulario
	 * 
	 * @param dni
	 */
	private void mostrarDatos() {
		int filaSeleccionada = getTable().getSelectedRow();
		id_empleado = Integer.parseInt((String) table.getValueAt(filaSeleccionada, 0));
		String dni = (String) table.getValueAt(filaSeleccionada, 1);
		String nombre = (String) table.getValueAt(filaSeleccionada, 2);
		String apellido = (String) table.getValueAt(filaSeleccionada, 3);

		getTxDni().setText(dni);
		getTxNombre().setText(nombre);
		getTxApellidos().setText(apellido);

		if (getRdHorarioSemanal().isSelected()) {
			mostrarSemanal();
			permitirEditar(true);
		} else {
			mostrarDiario();
		}
		getBtEliminar().setEnabled(true);
	}

	private void permitirEditar(boolean cond) {
		getTxHIniLunes().setEditable(cond);
		getTxHIniMartes().setEditable(cond);
		getTxHIniMiercoles().setEditable(cond);
		getTxHIniJueves().setEditable(cond);
		getTxHIniViernes().setEditable(cond);
		getTxHIniSabado().setEditable(cond);
		getTxHIniDomingo().setEditable(cond);

		getTxHFinLunes().setEditable(cond);
		getTxHFinMartes().setEditable(cond);
		getTxHFinMiercoles().setEditable(cond);
		getTxHFinJueves().setEditable(cond);
		getTxHFinViernes().setEditable(cond);
		getTxHFinSabado().setEditable(cond);
		getTxHFinDomingo().setEditable(cond);
	}

	/**
	 * Muestra los empleados disponibles en la tabla
	 */
	private void mostrarEmpleados() {
		DefaultTableModel model = new DefaultTableModel();
		String[] columnas = new String[] { "ID", "DNI", "Nombre", "Apellido", "Tel\u00E9fono", "Fecha Nacimiento",
				"Salario" };
		for (String col : columnas) {
			model.addColumn(col);
		}

		List<String[]> empleados = service.getEmpleados();

		for (String[] empleado : empleados) {
			model.addRow(empleado);
		}
		getTable().setModel(model);
	}

	private JPanel getPnTitulos() {
		if (pnTitulos == null) {
			pnTitulos = new JPanel();
			pnTitulos.setBackground(Color.WHITE);
			pnTitulos.setLayout(new GridLayout(0, 3, 1, 10));
			pnTitulos.add(getLbEmpleados_1());
			pnTitulos.add(getLbEmpleados_1_1());
			pnTitulos.add(getLbHorario());
		}
		return pnTitulos;
	}

	private JLabel getLbEmpleados_1() {
		if (lbEmpleados == null) {
			lbEmpleados = new JLabel("Empleados");
			lbEmpleados.setAlignmentX(Component.CENTER_ALIGNMENT);
			lbEmpleados.setHorizontalAlignment(SwingConstants.CENTER);
			lbEmpleados.setFont(new Font("Arial", Font.BOLD, 20));
		}
		return lbEmpleados;
	}

	private JLabel getLbEmpleados_1_1() {
		if (lbDatos == null) {
			lbDatos = new JLabel("Datos");
			lbDatos.setHorizontalAlignment(SwingConstants.CENTER);
			lbDatos.setFont(new Font("Arial", Font.BOLD, 20));
		}
		return lbDatos;
	}

	/**
	 * Inicializa la ventana para volver a usarse
	 */
	private void inicializar() {

		getTextArea().setText("Horario:\n" + "Sin horarios");
		getBtActualizarVista().setEnabled(false);
		mostrarEmpleados();

		getBtReiniciar().setEnabled(false);
		getTxDni().setText("");
		getTxNombre().setText("");
		getTxApellidos().setText("");
		getTxHIniLunes().setText("");
		getTxHIniMartes().setText("");
		getTxHIniMiercoles().setText("");
		getTxHIniJueves().setText("");
		getTxHIniViernes().setText("");
		getTxHIniSabado().setText("");
		getTxHIniDomingo().setText("");

		getTxHFinLunes().setText("");
		getTxHFinMartes().setText("");
		getTxHFinMiercoles().setText("");
		getTxHFinJueves().setText("");
		getTxHFinViernes().setText("");
		getTxHFinSabado().setText("");
		getTxHFinDomingo().setText("");

		getLbDiaDiario().setText("Dia seleccionado");
		getTxHIniDiaDiario().setText("");
		getTxHFinDiaDiario().setText("");

		getRdHorarioSemanal().setSelected(true);
		getRdHorarioDiario().setSelected(false);

		getSpHoraIni().setValue(0);
		getSpMinIni().setValue(0);
		getSpHoraFin().setValue(0);
		getSpMinFin().setValue(0);
		getDcFecha().setDate(null);

		activarYDesactivar(false);

		permitirEditar(false);

		layoutHorario.show(getPanelHorarioCard(), "HorarioSemanal");

	}

	private JPanel getPanelSalir() {
		if (panelSalir == null) {
			panelSalir = new JPanel();
			panelSalir.setBackground(Color.WHITE);
			panelSalir.setLayout(new BorderLayout(0, 0));
			panelSalir.add(getBtSalir(), BorderLayout.EAST);
		}
		return panelSalir;
	}

	private JButton getBtSalir() {
		if (btSalir == null) {
			btSalir = new JButton("Salir");
			btSalir.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					salir();
				}
			});
		}
		return btSalir;
	}

	/**
	 * Cierra la ventana para volver a la principal
	 */
	private void salir() {
		int value = JOptionPane.showConfirmDialog(contentPane, "¿Está seguro de salir?\nVolverá al menú principal");
		if (value == JOptionPane.OK_OPTION) {
			dispose();
		}
	}

	private JPanel getPanelHorarioSemanal() {
		if (panelHorarioSemanal == null) {
			panelHorarioSemanal = new JPanel();
			panelHorarioSemanal.setBackground(Color.WHITE);
			panelHorarioSemanal.setBorder(new LineBorder(new Color(0, 0, 0)));
			panelHorarioSemanal.setLayout(new GridLayout(7, 1, 0, 0));
			panelHorarioSemanal.add(getPanelLunes());
			panelHorarioSemanal.add(getPanelMartes());
			panelHorarioSemanal.add(getPanelMiercoles());
			panelHorarioSemanal.add(getPanelJueves());
			panelHorarioSemanal.add(getPanelViernes());
			panelHorarioSemanal.add(getPanelSabado());
			panelHorarioSemanal.add(getPanelDomingo());
		}
		return panelHorarioSemanal;
	}

	private JPanel getPanel_1() {
		if (panelEmpleado == null) {
			panelEmpleado = new JPanel();
			panelEmpleado.setBackground(Color.WHITE);
			panelEmpleado.setLayout(new BorderLayout(0, 0));
			panelEmpleado.add(getPanel_2(), BorderLayout.NORTH);
			panelEmpleado.add(getPanel_1_1());
		}
		return panelEmpleado;
	}

	private JLabel getLbHorario() {
		if (lbHorario == null) {
			lbHorario = new JLabel("Horario");
			lbHorario.setHorizontalAlignment(SwingConstants.CENTER);
			lbHorario.setFont(new Font("Arial", Font.BOLD, 20));
		}
		return lbHorario;
	}

	private JPanel getPanel_2() {
		if (panelEmpleadoTitulo == null) {
			panelEmpleadoTitulo = new JPanel();
			panelEmpleadoTitulo.setBackground(Color.WHITE);
			panelEmpleadoTitulo.add(getLbDatosEmpleadoSeleccionado());
		}
		return panelEmpleadoTitulo;
	}

	private JPanel getPanel_1_1() {
		if (panelEmpleadoDatos == null) {
			panelEmpleadoDatos = new JPanel();
			panelEmpleadoDatos.setBackground(Color.WHITE);
			panelEmpleadoDatos.setLayout(new GridLayout(3, 2, 1, 5));
			panelEmpleadoDatos.add(getLbDNI());
			panelEmpleadoDatos.add(getTxDni());
			panelEmpleadoDatos.add(getLbNombre());
			panelEmpleadoDatos.add(getTxNombre());
			panelEmpleadoDatos.add(getLbApellidos());
			panelEmpleadoDatos.add(getTxApellidos());
		}
		return panelEmpleadoDatos;
	}

	private JPanel getPanel_3() {
		if (panelAjusteHorario == null) {
			panelAjusteHorario = new JPanel();
			panelAjusteHorario.setBackground(Color.WHITE);
			panelAjusteHorario.setLayout(new GridLayout(2, 0, 0, 0));
			panelAjusteHorario.add(getPanelHorarioDiarioSemanal());
			panelAjusteHorario.add(getPanelHoraIniFin());
		}
		return panelAjusteHorario;
	}

	private JPanel getPanelLunes() {
		if (panelLunes == null) {
			panelLunes = new JPanel();
			panelLunes.setBackground(Color.WHITE);
			panelLunes.setLayout(new GridLayout(2, 0, 0, 0));
			panelLunes.add(getPanelTituloLunes());
			panelLunes.add(getPanelDatosLunes_1());
		}
		return panelLunes;
	}

	private JPanel getPanelTituloLunes() {
		if (panelTituloLunes == null) {
			panelTituloLunes = new JPanel();
			panelTituloLunes.setBackground(Color.WHITE);
			panelTituloLunes.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
			panelTituloLunes.add(getLbLunes());
		}
		return panelTituloLunes;
	}

	private JLabel getLbLunes() {
		if (lbLunes == null) {
			lbLunes = new JLabel("Lunes");
			lbLunes.setHorizontalAlignment(SwingConstants.CENTER);
			lbLunes.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 15));
		}
		return lbLunes;
	}

	private JPanel getPanelDatosLunes_1() {
		if (panelDatosLunes == null) {
			panelDatosLunes = new JPanel();
			panelDatosLunes.setBackground(Color.WHITE);
			panelDatosLunes.add(getLbHIniLunes_1());
			panelDatosLunes.add(getTxHIniLunes());
			panelDatosLunes.add(getLbHFinLunes_1());
			panelDatosLunes.add(getTxHFinLunes());
		}
		return panelDatosLunes;
	}

	private JLabel getLbHIniLunes_1() {
		if (lbHIniLunes == null) {
			lbHIniLunes = new JLabel("Hora inicio:");
		}
		return lbHIniLunes;
	}

	private JTextField getTxHIniLunes() {
		if (txHIniLunes == null) {
			txHIniLunes = new JTextField();
			txHIniLunes.setEditable(false);
			txHIniLunes.setColumns(10);
		}
		return txHIniLunes;
	}

	private JLabel getLbHFinLunes_1() {
		if (lbHFinLunes == null) {
			lbHFinLunes = new JLabel("Hora Fin:");
		}
		return lbHFinLunes;
	}

	private JTextField getTxHFinLunes() {
		if (txHFinLunes == null) {
			txHFinLunes = new JTextField();
			txHFinLunes.setEditable(false);
			txHFinLunes.setColumns(10);
		}
		return txHFinLunes;
	}

	private JPanel getPanelMartes() {
		if (panelMartes == null) {
			panelMartes = new JPanel();
			panelMartes.setBackground(Color.WHITE);
			panelMartes.setLayout(new GridLayout(2, 0, 0, 0));
			panelMartes.add(getPanelTituloMartes());
			panelMartes.add(getPanelDatosLunes_1_1());
		}
		return panelMartes;
	}

	private JPanel getPanelTituloMartes() {
		if (panelTituloMartes == null) {
			panelTituloMartes = new JPanel();
			panelTituloMartes.setBackground(Color.WHITE);
			panelTituloMartes.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
			panelTituloMartes.add(getLbMartes());
		}
		return panelTituloMartes;
	}

	private JLabel getLbMartes() {
		if (lbMartes == null) {
			lbMartes = new JLabel("Martes");
			lbMartes.setHorizontalAlignment(SwingConstants.CENTER);
			lbMartes.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 15));
		}
		return lbMartes;
	}

	private JPanel getPanelDatosLunes_1_1() {
		if (panelDatosMartes == null) {
			panelDatosMartes = new JPanel();
			panelDatosMartes.setBackground(Color.WHITE);
			panelDatosMartes.add(getLbHIniLunes_1_1());
			panelDatosMartes.add(getTxHIniMartes());
			panelDatosMartes.add(getLbHFinLunes_1_1());
			panelDatosMartes.add(getTxHFinMartes());
		}
		return panelDatosMartes;
	}

	private JLabel getLbHIniLunes_1_1() {
		if (lbHIniMartes == null) {
			lbHIniMartes = new JLabel("Hora inicio:");
		}
		return lbHIniMartes;
	}

	private JTextField getTxHIniMartes() {
		if (txHIniMartes == null) {
			txHIniMartes = new JTextField();
			txHIniMartes.setEditable(false);
			txHIniMartes.setColumns(10);
		}
		return txHIniMartes;
	}

	private JLabel getLbHFinLunes_1_1() {
		if (lbHFinMartes == null) {
			lbHFinMartes = new JLabel("Hora Fin:");
		}
		return lbHFinMartes;
	}

	private JTextField getTxHFinMartes() {
		if (txHFinMartes == null) {
			txHFinMartes = new JTextField();
			txHFinMartes.setEditable(false);
			txHFinMartes.setColumns(10);
		}
		return txHFinMartes;
	}

	private JPanel getPanelMiercoles() {
		if (panelMiercoles == null) {
			panelMiercoles = new JPanel();
			panelMiercoles.setBackground(Color.WHITE);
			panelMiercoles.setLayout(new GridLayout(2, 0, 0, 0));
			panelMiercoles.add(getPanelTituloMiercoles());
			panelMiercoles.add(getPanelDatosMiercoles());
		}
		return panelMiercoles;
	}

	private JPanel getPanelTituloMiercoles() {
		if (panelTituloMiercoles == null) {
			panelTituloMiercoles = new JPanel();
			panelTituloMiercoles.setBackground(Color.WHITE);
			panelTituloMiercoles.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
			panelTituloMiercoles.add(getLbMiercoles());
		}
		return panelTituloMiercoles;
	}

	private JLabel getLbMiercoles() {
		if (lbMiercoles == null) {
			lbMiercoles = new JLabel("Miercoles");
			lbMiercoles.setHorizontalAlignment(SwingConstants.CENTER);
			lbMiercoles.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 15));
		}
		return lbMiercoles;
	}

	private JPanel getPanelDatosMiercoles() {
		if (panelDatosMiercoles == null) {
			panelDatosMiercoles = new JPanel();
			panelDatosMiercoles.setBackground(Color.WHITE);
			panelDatosMiercoles.add(getLbHIniMiercoles());
			panelDatosMiercoles.add(getTxHIniMiercoles());
			panelDatosMiercoles.add(getLbHFinMiercoles());
			panelDatosMiercoles.add(getTxHFinMiercoles());
		}
		return panelDatosMiercoles;
	}

	private JLabel getLbHIniMiercoles() {
		if (lbHIniMiercoles == null) {
			lbHIniMiercoles = new JLabel("Hora inicio:");
		}
		return lbHIniMiercoles;
	}

	private JTextField getTxHIniMiercoles() {
		if (txHIniMiercoles == null) {
			txHIniMiercoles = new JTextField();
			txHIniMiercoles.setEditable(false);
			txHIniMiercoles.setColumns(10);
		}
		return txHIniMiercoles;
	}

	private JLabel getLbHFinMiercoles() {
		if (lbHFinMiercoles == null) {
			lbHFinMiercoles = new JLabel("Hora Fin:");
		}
		return lbHFinMiercoles;
	}

	private JTextField getTxHFinMiercoles() {
		if (txHFinMiercoles == null) {
			txHFinMiercoles = new JTextField();
			txHFinMiercoles.setEditable(false);
			txHFinMiercoles.setColumns(10);
		}
		return txHFinMiercoles;
	}

	private JPanel getPanelJueves() {
		if (panelJueves == null) {
			panelJueves = new JPanel();
			panelJueves.setBackground(Color.WHITE);
			panelJueves.setLayout(new GridLayout(2, 0, 0, 0));
			panelJueves.add(getPanelTituloJueves());
			panelJueves.add(getPanelDatosLunes_1_2());
		}
		return panelJueves;
	}

	private JPanel getPanelTituloJueves() {
		if (panelTituloJueves == null) {
			panelTituloJueves = new JPanel();
			panelTituloJueves.setBackground(Color.WHITE);
			panelTituloJueves.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
			panelTituloJueves.add(getLbJueves());
		}
		return panelTituloJueves;
	}

	private JLabel getLbJueves() {
		if (lbJueves == null) {
			lbJueves = new JLabel("Jueves");
			lbJueves.setHorizontalAlignment(SwingConstants.CENTER);
			lbJueves.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 15));
		}
		return lbJueves;
	}

	private JPanel getPanelDatosLunes_1_2() {
		if (panelDatosJueves == null) {
			panelDatosJueves = new JPanel();
			panelDatosJueves.setBackground(Color.WHITE);
			panelDatosJueves.add(getLbHIniJueves());
			panelDatosJueves.add(getTxHIniJueves());
			panelDatosJueves.add(getLbHFinLunes_1_2());
			panelDatosJueves.add(getTxHFinJueves());
		}
		return panelDatosJueves;
	}

	private JLabel getLbHIniJueves() {
		if (lbHIniJueves == null) {
			lbHIniJueves = new JLabel("Hora inicio:");
		}
		return lbHIniJueves;
	}

	private JTextField getTxHIniJueves() {
		if (txHIniJueves == null) {
			txHIniJueves = new JTextField();
			txHIniJueves.setEditable(false);
			txHIniJueves.setColumns(10);
		}
		return txHIniJueves;
	}

	private JLabel getLbHFinLunes_1_2() {
		if (lbHFinJueves == null) {
			lbHFinJueves = new JLabel("Hora Fin:");
		}
		return lbHFinJueves;
	}

	private JTextField getTxHFinJueves() {
		if (txHFinJueves == null) {
			txHFinJueves = new JTextField();
			txHFinJueves.setEditable(false);
			txHFinJueves.setColumns(10);
		}
		return txHFinJueves;
	}

	private JPanel getPanelViernes() {
		if (panelViernes == null) {
			panelViernes = new JPanel();
			panelViernes.setBackground(Color.WHITE);
			panelViernes.setLayout(new GridLayout(2, 0, 0, 0));
			panelViernes.add(getPanelTituloViernes());
			panelViernes.add(getPanelDatosViernes());
		}
		return panelViernes;
	}

	private JPanel getPanelTituloViernes() {
		if (panelTituloViernes == null) {
			panelTituloViernes = new JPanel();
			panelTituloViernes.setBackground(Color.WHITE);
			panelTituloViernes.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
			panelTituloViernes.add(getLbViernes());
		}
		return panelTituloViernes;
	}

	private JLabel getLbViernes() {
		if (lbViernes == null) {
			lbViernes = new JLabel("Viernes");
			lbViernes.setHorizontalAlignment(SwingConstants.CENTER);
			lbViernes.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 15));
		}
		return lbViernes;
	}

	private JPanel getPanelDatosViernes() {
		if (panelDatosViernes == null) {
			panelDatosViernes = new JPanel();
			panelDatosViernes.setBackground(Color.WHITE);
			panelDatosViernes.add(getLbHIniViernes());
			panelDatosViernes.add(getTxHIniViernes());
			panelDatosViernes.add(getLbHFinViernes());
			panelDatosViernes.add(getTxHFinViernes());
		}
		return panelDatosViernes;
	}

	private JLabel getLbHIniViernes() {
		if (lbHIniViernes == null) {
			lbHIniViernes = new JLabel("Hora inicio:");
		}
		return lbHIniViernes;
	}

	private JTextField getTxHIniViernes() {
		if (txHIniViernes == null) {
			txHIniViernes = new JTextField();
			txHIniViernes.setEditable(false);
			txHIniViernes.setColumns(10);
		}
		return txHIniViernes;
	}

	private JLabel getLbHFinViernes() {
		if (lbHFinViernes == null) {
			lbHFinViernes = new JLabel("Hora Fin:");
		}
		return lbHFinViernes;
	}

	private JTextField getTxHFinViernes() {
		if (txHFinViernes == null) {
			txHFinViernes = new JTextField();
			txHFinViernes.setEditable(false);
			txHFinViernes.setColumns(10);
		}
		return txHFinViernes;
	}

	private JPanel getPanelSabado() {
		if (panelSabado == null) {
			panelSabado = new JPanel();
			panelSabado.setBackground(Color.WHITE);
			panelSabado.setLayout(new GridLayout(2, 0, 0, 0));
			panelSabado.add(getPanelTituloSabado());
			panelSabado.add(getPanelDatosSabado());
		}
		return panelSabado;
	}

	private JPanel getPanelTituloSabado() {
		if (panelTituloSabado == null) {
			panelTituloSabado = new JPanel();
			panelTituloSabado.setBackground(Color.WHITE);
			panelTituloSabado.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
			panelTituloSabado.add(getLbSabado());
		}
		return panelTituloSabado;
	}

	private JLabel getLbSabado() {
		if (lbSabado == null) {
			lbSabado = new JLabel("Sábado");
			lbSabado.setHorizontalAlignment(SwingConstants.CENTER);
			lbSabado.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 15));
		}
		return lbSabado;
	}

	private JPanel getPanelDatosSabado() {
		if (panelDatosSabado == null) {
			panelDatosSabado = new JPanel();
			panelDatosSabado.setBackground(Color.WHITE);
			panelDatosSabado.add(getLbHIniSabado());
			panelDatosSabado.add(getTxHIniSabado());
			panelDatosSabado.add(getLbHFinSabado());
			panelDatosSabado.add(getTxHFinSabado());
		}
		return panelDatosSabado;
	}

	private JLabel getLbHIniSabado() {
		if (lbHIniSabado == null) {
			lbHIniSabado = new JLabel("Hora inicio:");
		}
		return lbHIniSabado;
	}

	private JTextField getTxHIniSabado() {
		if (txHIniSabado == null) {
			txHIniSabado = new JTextField();
			txHIniSabado.setEditable(false);
			txHIniSabado.setColumns(10);
		}
		return txHIniSabado;
	}

	private JLabel getLbHFinSabado() {
		if (lbHFinSabado == null) {
			lbHFinSabado = new JLabel("Hora Fin:");
		}
		return lbHFinSabado;
	}

	private JTextField getTxHFinSabado() {
		if (txHFinSabado == null) {
			txHFinSabado = new JTextField();
			txHFinSabado.setEditable(false);
			txHFinSabado.setColumns(10);
		}
		return txHFinSabado;
	}

	private JPanel getPanelDomingo() {
		if (panelDomingo == null) {
			panelDomingo = new JPanel();
			panelDomingo.setBackground(Color.WHITE);
			panelDomingo.setLayout(new GridLayout(2, 0, 0, 0));
			panelDomingo.add(getPanelTituloDomingo());
			panelDomingo.add(getPanelDatosLunes_1_3());
		}
		return panelDomingo;
	}

	private JPanel getPanelTituloDomingo() {
		if (panelTituloDomingo == null) {
			panelTituloDomingo = new JPanel();
			panelTituloDomingo.setBackground(Color.WHITE);
			panelTituloDomingo.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
			panelTituloDomingo.add(getLbDomingo());
		}
		return panelTituloDomingo;
	}

	private JLabel getLbDomingo() {
		if (lbDomingo == null) {
			lbDomingo = new JLabel("Domingo");
			lbDomingo.setHorizontalAlignment(SwingConstants.CENTER);
			lbDomingo.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 15));
		}
		return lbDomingo;
	}

	private JPanel getPanelDatosLunes_1_3() {
		if (panelDatosDomingo == null) {
			panelDatosDomingo = new JPanel();
			panelDatosDomingo.setBackground(Color.WHITE);
			panelDatosDomingo.add(getLbHIniLunes_1_2());
			panelDatosDomingo.add(getTxHIniDomingo());
			panelDatosDomingo.add(getLbHFinLunes_1_3());
			panelDatosDomingo.add(getTxHFinDomingo());
		}
		return panelDatosDomingo;
	}

	private JLabel getLbHIniLunes_1_2() {
		if (lbHIniDomingo == null) {
			lbHIniDomingo = new JLabel("Hora inicio:");
		}
		return lbHIniDomingo;
	}

	private JTextField getTxHIniDomingo() {
		if (txHIniDomingo == null) {
			txHIniDomingo = new JTextField();
			txHIniDomingo.setEditable(false);
			txHIniDomingo.setColumns(10);
		}
		return txHIniDomingo;
	}

	private JLabel getLbHFinLunes_1_3() {
		if (lbHFinDomingo == null) {
			lbHFinDomingo = new JLabel("Hora Fin:");
		}
		return lbHFinDomingo;
	}

	private JTextField getTxHFinDomingo() {
		if (txHFinDomingo == null) {
			txHFinDomingo = new JTextField();
			txHFinDomingo.setEditable(false);
			txHFinDomingo.setColumns(10);
		}
		return txHFinDomingo;
	}

	private JPanel getPanelBotonera() {
		if (panelBotonera == null) {
			panelBotonera = new JPanel();
			panelBotonera.setBackground(Color.WHITE);
			panelBotonera.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
			panelBotonera.add(getBtEliminar());
			panelBotonera.add(getBtReiniciar());
			panelBotonera.add(getBtConfirmar());
		}
		return panelBotonera;
	}

	private JLabel getLbDatosEmpleadoSeleccionado() {
		if (lbDatosEmpleadoSeleccionado == null) {
			lbDatosEmpleadoSeleccionado = new JLabel("Datos del empleado seleccionado:  ");
			lbDatosEmpleadoSeleccionado.setHorizontalAlignment(SwingConstants.LEFT);
			lbDatosEmpleadoSeleccionado.setFont(new Font("Arial", Font.ITALIC, 13));
		}
		return lbDatosEmpleadoSeleccionado;
	}

	private JLabel getLbDNI() {
		if (lbDNI == null) {
			lbDNI = new JLabel("DNI:");
			lbDNI.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return lbDNI;
	}

	private JTextField getTxApellidos() {
		if (txApellidos == null) {
			txApellidos = new JTextField();
			txApellidos.setBorder(new LineBorder(Color.GRAY));
			txApellidos.setEditable(false);
			txApellidos.setColumns(10);
		}
		return txApellidos;
	}

	private JLabel getLbNombre() {
		if (lbNombre == null) {
			lbNombre = new JLabel("Nombre:");
			lbNombre.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return lbNombre;
	}

	private JLabel getLbApellidos() {
		if (lbApellidos == null) {
			lbApellidos = new JLabel("Apellidos:");
			lbApellidos.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return lbApellidos;
	}

	private JTextField getTxDni() {
		if (txDni == null) {
			txDni = new JTextField();
			txDni.setBorder(new LineBorder(Color.GRAY));
			txDni.setEditable(false);
			txDni.setColumns(10);
		}
		return txDni;
	}

	private JTextField getTxNombre() {
		if (txNombre == null) {
			txNombre = new JTextField();
			txNombre.setBorder(new LineBorder(Color.GRAY));
			txNombre.setEditable(false);
			txNombre.setColumns(10);
		}
		return txNombre;
	}

	private JPanel getPanelHorarioDiarioSemanal() {
		if (panelHorarioDiarioSemanal == null) {
			panelHorarioDiarioSemanal = new JPanel();
			panelHorarioDiarioSemanal.setBackground(Color.WHITE);
			FlowLayout flowLayout = (FlowLayout) panelHorarioDiarioSemanal.getLayout();
			flowLayout.setVgap(20);
			flowLayout.setHgap(10);
			panelHorarioDiarioSemanal.add(getRdHorarioDiario());
			panelHorarioDiarioSemanal.add(getRdHorarioSemanal());
		}
		return panelHorarioDiarioSemanal;
	}

	private JPanel getPanelHoraIniFin() {
		if (panelHoraIniFin == null) {
			panelHoraIniFin = new JPanel();
			panelHoraIniFin.setBackground(Color.WHITE);
			panelHoraIniFin.setLayout(new GridLayout(0, 3, 0, 0));
			panelHoraIniFin.add(getPanelHoraInicio1());
			panelHoraIniFin.add(getPanel_1_2());
			panelHoraIniFin.add(getPanelDia1());
		}
		return panelHoraIniFin;
	}

	private JRadioButton getRdHorarioSemanal() {
		if (rdHorarioSemanal == null) {
			rdHorarioSemanal = new JRadioButton("Horario Semanal");
			rdHorarioSemanal.setBackground(Color.WHITE);
			rdHorarioSemanal.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					activarYDesactivar(false);
					layoutHorario.show(getPanelHorarioCard(), "HorarioSemanal");
				}
			});
			rdHorarioSemanal.setSelected(true);
			buttonGroup.add(rdHorarioSemanal);
		}
		return rdHorarioSemanal;
	}

	private void mostrarSemanal() {
		reiniciarTextArea();
		permitirEditar(true);
		List<List<String>> horarioSemanal = service.getHorarioSemanal(id_empleado);

		List<String> hLunes = horarioSemanal.get(0);
		List<String> hMartes = horarioSemanal.get(1);
		List<String> hMiercoles = horarioSemanal.get(2);
		List<String> hJueves = horarioSemanal.get(3);
		List<String> hViernes = horarioSemanal.get(4);
		List<String> hSabado = horarioSemanal.get(5);
		List<String> hDomingo = horarioSemanal.get(6);

		getTxHIniLunes().setText(hLunes.get(0));
		getTxHIniMartes().setText(hMartes.get(0));
		getTxHIniMiercoles().setText(hMiercoles.get(0));
		getTxHIniJueves().setText(hJueves.get(0));
		getTxHIniViernes().setText(hViernes.get(0));
		getTxHIniSabado().setText(hSabado.get(0));
		getTxHIniDomingo().setText(hDomingo.get(0));

		getTxHFinLunes().setText(hLunes.get(1));
		getTxHFinMartes().setText(hMartes.get(1));
		getTxHFinMiercoles().setText(hMiercoles.get(1));
		getTxHFinJueves().setText(hJueves.get(1));
		getTxHFinViernes().setText(hViernes.get(1));
		getTxHFinSabado().setText(hSabado.get(1));
		getTxHFinDomingo().setText(hDomingo.get(1));
	}

	private void reiniciarTextArea() {
		getTextArea().setText("Horarios disponibles:\n" + "Sin horarios");
	}

	private void mostrarDiario() {

		mostrarSemanal();
		List<List<String>> horarioDiario = service.getHorarioDiario(id_empleado);
		if (!horarioDiario.isEmpty()) {
			pintarHorarioDiario(horarioDiario);
		} else {
			getLbDiaDiario().setText("Dia seleccionado");
			getTxHIniDiaDiario().setText("");
			getTxHFinDiaDiario().setText("");
			reiniciarTextArea();
		}
	}

	private void pintarHorarioDiario(List<List<String>> horarioDiario) {
		StringBuilder str = new StringBuilder();
		for (List<String> horario : horarioDiario) {
			for (int i = 0; i < horario.size(); i++) {
				if (i != horario.size() - 1) {
					str.append(horario.get(i) + " ");
				}
			}
			str.append("\n");
		}
		mostrarHorarioDiarioTextArea(str.toString());
		for (List<String> horario : horarioDiario) {
			Date fechaDate = Util.deStringAFecha(horario.get(2));
			if (Util.compareDates(fechaDate, getDcFecha().getDate())) {
				id_horario_diario = Integer.parseInt(horario.get(3));
				getTxHIniDiaDiario().setText(horario.get(0));
				getTxHFinDiaDiario().setText(horario.get(1));
				getLbDiaDiario().setText(horario.get(2));
				return;
			}
		}
		getLbDiaDiario().setText("Dia seleccionado");
		getTxHIniDiaDiario().setText("");
		getTxHFinDiaDiario().setText("");
	}

	private void mostrarHorarioDiarioTextArea(String horario) {
		getTextArea().setText("Horarios disponibles:\n" + horario);
	}

	private JRadioButton getRdHorarioDiario() {
		if (rdHorarioDiario == null) {
			rdHorarioDiario = new JRadioButton("Horario Diario");
			rdHorarioDiario.setBackground(Color.WHITE);
			rdHorarioDiario.setSelected(true);
			rdHorarioDiario.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					activarYDesactivar(true);
					layoutHorario.show(getPanelHorarioCard(), "HorarioDiario");
				}

			});
			buttonGroup.add(rdHorarioDiario);
		}
		return rdHorarioDiario;
	}

	private void activarYDesactivar(boolean cond) {
		getDcFecha().setVisible(cond);
		getPanelHoraIniFin().setVisible(cond);
		getBtActualizarVista().setVisible(cond);
		getBtEliminar().setVisible(cond);

		if (cond) {
			((GridLayout) (getPanelHoraIniFin().getLayout())).setColumns(3);
		} else {
			((GridLayout) (getPanelHoraIniFin().getLayout())).setColumns(2);
		}

	}

	private JPanel getPanelHoraInicio1() {
		if (panelHoraInicio1 == null) {
			panelHoraInicio1 = new JPanel();
			panelHoraInicio1.setBackground(Color.WHITE);
			panelHoraInicio1.setLayout(new GridLayout(2, 0, 0, 0));
			panelHoraInicio1.add(getPanelHoraInicioTitulo());
			panelHoraInicio1.add(getPanel_1_3());
		}
		return panelHoraInicio1;
	}

	private JPanel getPanel_1_2() {
		if (panelHoraFin1 == null) {
			panelHoraFin1 = new JPanel();
			panelHoraFin1.setBackground(Color.WHITE);
			panelHoraFin1.setLayout(new GridLayout(2, 0, 0, 0));
			panelHoraFin1.add(getPanelHoraFinTitulo());
			panelHoraFin1.add(getPanel_2_2());
		}
		return panelHoraFin1;
	}

	private JPanel getPanelDia1() {
		if (panelDia1 == null) {
			panelDia1 = new JPanel();
			panelDia1.setLayout(new GridLayout(2, 0, 0, 0));
			panelDia1.add(getPanelDiaTitulo());
			panelDia1.add(getPanel_1_4());
		}
		return panelDia1;
	}

	private JLabel getLbHoraInicio() {
		if (lbHoraInicio == null) {
			lbHoraInicio = new JLabel("Hora de inicio:");
		}
		return lbHoraInicio;
	}

	private JPanel getPanelHoraInicioTitulo() {
		if (panelHoraInicioTitulo == null) {
			panelHoraInicioTitulo = new JPanel();
			panelHoraInicioTitulo.setBackground(Color.WHITE);
			panelHoraInicioTitulo.add(getLbHoraInicio());
		}
		return panelHoraInicioTitulo;
	}

	private JPanel getPanel_1_3() {
		if (panelHoraInicioSpinner == null) {
			panelHoraInicioSpinner = new JPanel();
			panelHoraInicioSpinner.setBackground(Color.WHITE);
			panelHoraInicioSpinner.add(getSpHoraIni());
			panelHoraInicioSpinner.add(getLb1());
			panelHoraInicioSpinner.add(getSpMinIni());
		}
		return panelHoraInicioSpinner;
	}

	private JPanel getPanelHoraFinTitulo() {
		if (panelHoraFinTitulo == null) {
			panelHoraFinTitulo = new JPanel();
			panelHoraFinTitulo.setBackground(Color.WHITE);
			panelHoraFinTitulo.add(getLbHoraFin());
		}
		return panelHoraFinTitulo;
	}

	private JPanel getPanel_2_2() {
		if (panelHoraFinSpinner == null) {
			panelHoraFinSpinner = new JPanel();
			panelHoraFinSpinner.setBackground(Color.WHITE);
			panelHoraFinSpinner.add(getSpHoraFin());
			panelHoraFinSpinner.add(getLb1_1());
			panelHoraFinSpinner.add(getSpMinFin());
		}
		return panelHoraFinSpinner;
	}

	private JLabel getLbHoraFin() {
		if (lbHoraFin == null) {
			lbHoraFin = new JLabel("Hora de Fin:");
		}
		return lbHoraFin;
	}

	private JPanel getPanelDiaTitulo() {
		if (panelDiaTitulo == null) {
			panelDiaTitulo = new JPanel();
			panelDiaTitulo.setBackground(Color.WHITE);
			panelDiaTitulo.add(getLbDia());
		}
		return panelDiaTitulo;
	}

	private JPanel getPanel_1_4() {
		if (panelDiaComboBox == null) {
			panelDiaComboBox = new JPanel();
			panelDiaComboBox.setBackground(Color.WHITE);
			panelDiaComboBox.add(getDcFecha());
			panelDiaComboBox.add(getBtActualizarVista());
		}
		return panelDiaComboBox;
	}

	private JLabel getLbDia() {
		if (lbDia == null) {
			lbDia = new JLabel("Dia:");
		}
		return lbDia;
	}

	private JSpinner getSpHoraIni() {
		if (spHoraIni == null) {
			spHoraIni = new JSpinner();
			spHoraIni.addChangeListener(new ChangeListener() {
				@Override
				public void stateChanged(ChangeEvent e) {
					delimitarHora(e);
				}
			});
			spHoraIni.setModel(new SpinnerNumberModel(0, 0, 23, 1));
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
			spMinIni.addChangeListener(new ChangeListener() {
				@Override
				public void stateChanged(ChangeEvent e) {
					delimitarHora(e);
				}
			});
			spMinIni.setModel(new SpinnerNumberModel(0, 0, 59, 1));
		}
		return spMinIni;
	}

	private JSpinner getSpHoraFin() {
		if (spHoraFin == null) {
			spHoraFin = new JSpinner();
			spHoraFin.addChangeListener(new ChangeListener() {
				@Override
				public void stateChanged(ChangeEvent e) {
					delimitarHora(e);
				}
			});
			spHoraFin.setModel(new SpinnerNumberModel(0, 0, 23, 1));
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
			spMinFin.addChangeListener(new ChangeListener() {
				@Override
				public void stateChanged(ChangeEvent e) {
					delimitarHora(e);
				}
			});
			spMinFin.setModel(new SpinnerNumberModel(0, 0, 59, 1));
		}
		return spMinFin;
	}

	/**
	 * Valida las horas para poder añadir el horario. No puede superar las 8 horas
	 * diarias ni las 40 horas semanales. Si existe un problema, se lo comunicamos
	 * al usuario mediante un JOptionPane
	 * 
	 * @return true si son correctas o false en caso contrario
	 */
	private boolean validarHoras() {
		totalMinutosSemanal = 0;
		
		if (getRdHorarioDiario().isSelected()) {
			if(getDcFecha().getDate() == null) {
				JOptionPane.showMessageDialog(contentPane, "ERROR\nSeleccione una fecha para continuar", "ERROR", JOptionPane.ERROR_MESSAGE);
			}
			int horaIniDiario = (Integer) getSpHoraIni().getValue();
			int minIniDiario = (Integer) getSpMinIni().getValue();
			int horaFinDiario = (Integer) getSpHoraFin().getValue();
			int minFinDiario = (Integer) getSpMinFin().getValue();

			int totalMinIni = (horaIniDiario * 60) + minIniDiario;
			int totalMinFin = (horaFinDiario * 60) + minFinDiario;

			int diferenciaMinutosDiarios = totalMinFin - totalMinIni;

			if (!(diferenciaMinutosDiarios <= 480 && diferenciaMinutosDiarios >= 0)) {
				JOptionPane.showMessageDialog(contentPane,
						"Las horas seleccionadas no pueden superar las 8 horas diarias\nPor favor, modifique su horario",
						"ERROR", JOptionPane.ERROR_MESSAGE);
				return false;
			}
		}

		if (!validarHoraSemanalUsuario()) {
			return false;
		}
		if (!(totalMinutosSemanal <= 2400 && totalMinutosSemanal >= 0)) {
			JOptionPane.showMessageDialog(contentPane,
					"El total de horas semanales no puede superar las 40 horas\nPor favor, modifique su horario",
					"ERROR", JOptionPane.ERROR_MESSAGE);
			return false;
		}

		totalMinutosSemanal = 0;
		
		if (!validarHoraSemanalYDiario()) {
			return false;
		}
		if (!(totalMinutosSemanal <= 2400 && totalMinutosSemanal >= 0)) {
			JOptionPane.showMessageDialog(contentPane,
					"El total de horas semanales no puede superar las 40 horas\nPor favor, modifique su horario",
					"ERROR", JOptionPane.ERROR_MESSAGE);
			return false;
		}
		
		return true;

	}
	
	public int convertirStringADiaSemana(String f) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate fecha = LocalDate.parse(f, formatter);
        switch (fecha.getDayOfWeek()) {
            case MONDAY:    return Calendar.MONDAY;
            case TUESDAY:   return Calendar.TUESDAY;
            case WEDNESDAY: return Calendar.WEDNESDAY;
            case THURSDAY:  return Calendar.THURSDAY;
            case FRIDAY:    return Calendar.FRIDAY;
            case SATURDAY:  return Calendar.SATURDAY;
            case SUNDAY:    return Calendar.SUNDAY;
            default:        throw new IllegalArgumentException("Día de la semana no válido");
        }
    }

	/**
	 * Valida que todas las horas introducidas por el usuario en horario semanal no
	 * superen las 8 horas diarias
	 * 
	 * @return true si lo cumplen o false en caso contrario
	 */
	private boolean validarHoraSemanalUsuario() {

		String iniLunes = getTxHIniLunes().getText();
		String iniMartes = getTxHIniMartes().getText();
		String iniMiercoles = getTxHIniMiercoles().getText();
		String iniJueves = getTxHIniJueves().getText();
		String iniViernes = getTxHIniViernes().getText();
		String iniSabado = getTxHIniSabado().getText();
		String iniDomingo = getTxHIniDomingo().getText();

		String finLunes = getTxHFinLunes().getText();
		String finMartes = getTxHFinMartes().getText();
		String finMiercoles = getTxHFinMiercoles().getText();
		String finJueves = getTxHFinJueves().getText();
		String finViernes = getTxHFinViernes().getText();
		String finSabado = getTxHFinSabado().getText();
		String finDomingo = getTxHFinDomingo().getText();

		boolean result = validarHoraSemanal(iniLunes, finLunes) && validarHoraSemanal(iniMartes, finMartes)
				&& validarHoraSemanal(iniMiercoles, finMiercoles) && validarHoraSemanal(iniJueves, finJueves)
				&& validarHoraSemanal(iniViernes, finViernes) && validarHoraSemanal(iniSabado, finSabado)
				&& validarHoraSemanal(iniDomingo, finDomingo);
		if (!result) {
			JOptionPane.showMessageDialog(contentPane,
					"Las horas seleccionadas no pueden superar las 8 horas diarias\nPor favor, modifique su horario",
					"ERROR", JOptionPane.ERROR_MESSAGE);
		}
		return result;

	}
	
	private boolean validarHoraSemanalYDiario() {
		
		List<List<String>> horariosDiarios = service.getHorarioDiario(id_empleado);
		
		String iniLunes = getTxHIniLunes().getText();
		String iniMartes = getTxHIniMartes().getText();
		String iniMiercoles = getTxHIniMiercoles().getText();
		String iniJueves = getTxHIniJueves().getText();
		String iniViernes = getTxHIniViernes().getText();
		String iniSabado = getTxHIniSabado().getText();
		String iniDomingo = getTxHIniDomingo().getText();

		String finLunes = getTxHFinLunes().getText();
		String finMartes = getTxHFinMartes().getText();
		String finMiercoles = getTxHFinMiercoles().getText();
		String finJueves = getTxHFinJueves().getText();
		String finViernes = getTxHFinViernes().getText();
		String finSabado = getTxHFinSabado().getText();
		String finDomingo = getTxHFinDomingo().getText();

		boolean result = validarSemanaYDiaEspecificos(Calendar.MONDAY, iniLunes, finLunes, horariosDiarios) && validarSemanaYDiaEspecificos(Calendar.TUESDAY, iniMartes, finMartes, horariosDiarios)
				&& validarSemanaYDiaEspecificos(Calendar.WEDNESDAY, iniMiercoles, finMiercoles, horariosDiarios) && validarSemanaYDiaEspecificos(Calendar.THURSDAY, iniJueves, finJueves, horariosDiarios)
				&& validarSemanaYDiaEspecificos(Calendar.FRIDAY, iniViernes, finViernes, horariosDiarios) && validarSemanaYDiaEspecificos(Calendar.SATURDAY, iniSabado, finSabado, horariosDiarios)
				&& validarSemanaYDiaEspecificos(Calendar.SUNDAY, iniDomingo, finDomingo, horariosDiarios);
		if (!result) {
			JOptionPane.showMessageDialog(contentPane,
					"Las horas seleccionadas no pueden superar las 8 horas diarias\nPor favor, modifique su horario",
					"ERROR", JOptionPane.ERROR_MESSAGE);
		}
		return result;

	}

	private boolean validarSemanaYDiaEspecificos(int diaSemana, String horaIniSemanal, String horaFinSemanal, List<List<String>> horariosDiarios) {
		List<String> horarioSeleccionado = new ArrayList<>();
		
		for(List<String> horario : horariosDiarios) {
			if(convertirStringADiaSemana(horario.get(2))==diaSemana) {
				horarioSeleccionado=horario;
				break;
			}
		}
		
		if(!horarioSeleccionado.isEmpty()) {
			try {
				String[] partesIni = horarioSeleccionado.get(0).split(":");
				int horaIni = Integer.parseInt(partesIni[0]);
				int minIni = Integer.parseInt(partesIni[1]);

				String[] partesFin = horarioSeleccionado.get(1).split(":");
				int horaFin = Integer.parseInt(partesFin[0]);
				int minFin = Integer.parseInt(partesFin[1]);

				int totalMinIni = (horaIni * 60) + minIni;
				int totalMinFin = (horaFin * 60) + minFin;

				int diferenciaMinutos = totalMinFin - totalMinIni;
				if (!(diferenciaMinutos <= 480 && diferenciaMinutos >= 0)) {
					return false;
				}
				totalMinutosSemanal += diferenciaMinutos;
				return true;
			} catch (NumberFormatException e) {
				return true;
			}
		}
		else {
			try {
				String[] partesIni = horaIniSemanal.split(":");
				int horaIni = Integer.parseInt(partesIni[0]);
				int minIni = Integer.parseInt(partesIni[1]);
	
				String[] partesFin = horaFinSemanal.split(":");
				int horaFin = Integer.parseInt(partesFin[0]);
				int minFin = Integer.parseInt(partesFin[1]);
	
				int totalMinIni = (horaIni * 60) + minIni;
				int totalMinFin = (horaFin * 60) + minFin;
	
				int diferenciaMinutos = totalMinFin - totalMinIni;
				if (!(diferenciaMinutos <= 480 && diferenciaMinutos >= 0)) {
					return false;
				}
				totalMinutosSemanal += diferenciaMinutos;
				return true;
			} catch (NumberFormatException e) {
				return true;
			}
		}
	}

	private boolean validarHoraSemanal(String horaIniSemanal, String horaFinSemanal) {
		try {
			String[] partesIni = horaIniSemanal.split(":");
			int horaIni = Integer.parseInt(partesIni[0]);
			int minIni = Integer.parseInt(partesIni[1]);

			String[] partesFin = horaFinSemanal.split(":");
			int horaFin = Integer.parseInt(partesFin[0]);
			int minFin = Integer.parseInt(partesFin[1]);

			int totalMinIni = (horaIni * 60) + minIni;
			int totalMinFin = (horaFin * 60) + minFin;

			int diferenciaMinutos = totalMinFin - totalMinIni;
			if (!(diferenciaMinutos <= 480 && diferenciaMinutos >= 0)) {
				return false;
			}
			totalMinutosSemanal += diferenciaMinutos;
			return true;
		} catch (NumberFormatException e) {
			return true;
		}
	}

	/**
	 * Delimita la hora final para que no se pueda coger una anterior a la inicial.
	 * 
	 * @param e
	 */
	public void delimitarHora(ChangeEvent e) {
		int horaIni = (int) spHoraIni.getValue();
		int minIni = (int) spMinIni.getValue();

		int horaFin = (int) spHoraFin.getValue();
		int minFin = (int) spMinFin.getValue();

		if (horaFin < horaIni || (horaFin == horaIni && minFin < minIni)) {
			spHoraFin.setValue(horaIni);
			spMinFin.setValue(minIni + 1);
		}

		if (horaIni == horaFin) {
			((SpinnerNumberModel) spMinFin.getModel()).setMinimum(minIni);
		} else {
			((SpinnerNumberModel) spMinFin.getModel()).setMinimum(0);
		}
	}

	private JButton getBtReiniciar() {
		if (btReiniciar == null) {
			btReiniciar = new JButton("Reiniciar");
			btReiniciar.setBackground(Color.YELLOW);
			btReiniciar.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					reiniciar();
				}
			});
		}
		return btReiniciar;
	}

	private JButton getBtConfirmar() {
		if (btConfirmar == null) {
			btConfirmar = new JButton("Confirmar");
			btConfirmar.setForeground(new Color(255, 255, 255));
			btConfirmar.setBackground(new Color(0, 225, 56));
			btConfirmar.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					confirmar();
				}
			});
		}
		return btConfirmar;
	}

	private void confirmar() {
		if (getRdHorarioDiario().isSelected()) {
			if (validarHoras() && validarEmpleado()) {
				if (getDcFecha().getDate() != null) {
					anadirHorario();
				} else {
					JOptionPane.showMessageDialog(contentPane, "Error\nSeleccione una fecha disponible",
							"Error al confirmar", JOptionPane.ERROR_MESSAGE);
				}
			}

		} else if (comprobarFormatoValido()) {
			if (validarHoras()) {
				anadirHorario();
			}
		}
	}

	private boolean comprobarFormatoValido() {
		String hIniLunes = getTxHIniLunes().getText();
		String hIniMartes = getTxHIniMartes().getText();
		String hIniMiercoles = getTxHIniMiercoles().getText();
		String hIniJueves = getTxHIniJueves().getText();
		String hIniViernes = getTxHIniViernes().getText();
		String hIniSabado = getTxHIniSabado().getText();
		String hIniDomingo = getTxHIniDomingo().getText();

		String hFinLunes = getTxHFinLunes().getText();
		String hFinMartes = getTxHFinMartes().getText();
		String hFinMiercoles = getTxHFinMiercoles().getText();
		String hFinJueves = getTxHFinJueves().getText();
		String hFinViernes = getTxHFinViernes().getText();
		String hFinSabado = getTxHFinSabado().getText();
		String hFinDomingo = getTxHFinDomingo().getText();

		boolean horas = Util.esHoraValida(hIniLunes, hFinLunes) && Util.esHoraValida(hIniMartes, hFinMartes)
				&& Util.esHoraValida(hIniMiercoles, hFinMiercoles) && Util.esHoraValida(hIniJueves, hFinJueves)
				&& Util.esHoraValida(hIniViernes, hFinViernes) && Util.esHoraValida(hIniSabado, hFinSabado)
				&& Util.esHoraValida(hIniDomingo, hFinDomingo);

		if (!horas) {
			JOptionPane.showMessageDialog(contentPane,
					"ERROR\nFormato de hora incorrecto. Escriba la hora en formato HH:mm\nSi no quiere asignar horario, deje el campo en blanco",
					"ERROR", JOptionPane.ERROR_MESSAGE);
			return false;
		}

		boolean horasCorrectas = Util.esAnterior(hIniLunes, hFinLunes) && Util.esAnterior(hIniMartes, hFinMartes)
				&& Util.esAnterior(hIniMiercoles, hFinMiercoles) && Util.esAnterior(hIniJueves, hFinJueves)
				&& Util.esAnterior(hIniViernes, hFinViernes) && Util.esAnterior(hIniSabado, hFinSabado)
				&& Util.esAnterior(hIniDomingo, hFinDomingo);

		if (!horasCorrectas) {
			JOptionPane.showMessageDialog(contentPane,
					"ERROR\nFormato de hora incorrecto. La hora inicial ha de ser anterior a la final", "ERROR",
					JOptionPane.ERROR_MESSAGE);
			return false;
		}
		return true;
	}

	private boolean validarEmpleado() {
		if (id_empleado <= 0) {
			JOptionPane.showMessageDialog(contentPane, "Error\nSeleccione un empleado para añadirle un horario",
					"Error al confirmar", JOptionPane.ERROR_MESSAGE);
			return false;
		}
		return true;
	}

	/**
	 * Añade el horario indicado
	 */
	private void anadirHorario() {
		String min_inicio = (((Integer) getSpMinIni().getValue() >= 10) ? getSpMinIni().getValue() + ""
				: "0" + getSpMinIni().getValue());
		String h_inicio = getSpHoraIni().getValue() + ":" + min_inicio;

		String min_fin = (((Integer) getSpMinFin().getValue() >= 10) ? getSpMinFin().getValue() + ""
				: "0" + getSpMinFin().getValue());
		String h_fin = getSpHoraFin().getValue() + ":" + min_fin;

		boolean result;

		if (getRdHorarioDiario().isSelected()) {
			result = service.aniadirHorarioDiario(id_empleado, h_inicio, h_fin,
					Util.deFechaAString(getDcFecha().getDate()));
		} else {
			result = aniadirHorariosSemanales();
		}
		if (result) {
			JOptionPane.showMessageDialog(contentPane, "Horario añadido con éxito");
			inicializar();
		} else {
			JOptionPane.showMessageDialog(contentPane, "No se ha añadido ningún horario");
		}
	}

	private boolean aniadirHorariosSemanales() {

		boolean lunes = false, martes = false, miercoles = false, jueves = false, viernes = false, sabado = false,
				domingo = false;

		String hIniLunes = getTxHIniLunes().getText();
		String hIniMartes = getTxHIniMartes().getText();
		String hIniMiercoles = getTxHIniMiercoles().getText();
		String hIniJueves = getTxHIniJueves().getText();
		String hIniViernes = getTxHIniViernes().getText();
		String hIniSabado = getTxHIniSabado().getText();
		String hIniDomingo = getTxHIniDomingo().getText();

		String hFinLunes = getTxHFinLunes().getText();
		String hFinMartes = getTxHFinMartes().getText();
		String hFinMiercoles = getTxHFinMiercoles().getText();
		String hFinJueves = getTxHFinJueves().getText();
		String hFinViernes = getTxHFinViernes().getText();
		String hFinSabado = getTxHFinSabado().getText();
		String hFinDomingo = getTxHFinDomingo().getText();

		if (!comprobarValidez(hIniLunes, hFinLunes)) {
			lunes = service.aniadirHorarioSemanal(id_empleado, hIniLunes, hFinLunes, "Lunes");
		} else {
			service.eliminarHorario("Lunes", id_empleado);
		}
		
		if (!comprobarValidez(hIniMartes, hFinMartes)) {
			martes = service.aniadirHorarioSemanal(id_empleado, hIniMartes, hFinMartes, "Martes");
		} else {
			service.eliminarHorario("Martes", id_empleado);
		}
		
		if (!comprobarValidez(hIniMiercoles, hFinMiercoles)) {
			miercoles = service.aniadirHorarioSemanal(id_empleado, hIniMiercoles, hFinMiercoles, "Miercoles");
		} else {
			service.eliminarHorario("Miercoles", id_empleado);
		}

		if (!comprobarValidez(hIniJueves, hFinJueves)) {
			jueves = service.aniadirHorarioSemanal(id_empleado, hIniJueves, hFinJueves, "Jueves");
		} else {
			service.eliminarHorario("Jueves", id_empleado);
		}

		if (!comprobarValidez(hIniViernes, hFinViernes)) {
			viernes = service.aniadirHorarioSemanal(id_empleado, hIniViernes, hFinViernes, "Viernes");
		} else {
			service.eliminarHorario("Viernes", id_empleado);
		}

		if (!comprobarValidez(hIniSabado, hFinSabado)) {
			sabado = service.aniadirHorarioSemanal(id_empleado, hIniSabado, hFinSabado, "Sabado");
		} else {
			service.eliminarHorario("Sabado", id_empleado);
		}

		if (!comprobarValidez(hIniDomingo, hFinDomingo)) {
			domingo = service.aniadirHorarioSemanal(id_empleado, hIniDomingo, hFinDomingo, "Domingo");
		} else {
			service.eliminarHorario("Domingo", id_empleado);
		}

		return (lunes || martes || miercoles || jueves || viernes || sabado || domingo);
	}

	private boolean comprobarValidez(String hIni, String hFin) {
		return (Util.vacioOBlanco(hIni) && Util.vacioOBlanco(hFin));
	}

	private JDateChooser getDcFecha() {
		if (dcFecha == null) {
			dcFecha = new JDateChooser();
			dcFecha.setDateFormatString("yyyy-MM-dd");
			dcFecha.setVisible(false);
			dcFecha.setMinSelectableDate(Date.from(Instant.now()));
		}
		return dcFecha;
	}

	private JPanel getPanelEscogerSouth() {
		if (panelEscogerSouth == null) {
			panelEscogerSouth = new JPanel();
			panelEscogerSouth.setBackground(Color.WHITE);
			panelEscogerSouth.setLayout(new BorderLayout(0, 0));
			panelEscogerSouth.add(getPanel_3(), BorderLayout.CENTER);
			panelEscogerSouth.add(getPanelBotonera(), BorderLayout.SOUTH);
		}
		return panelEscogerSouth;
	}

	private JPanel getPanelHorarioCard() {
		if (panelHorarioCard == null) {
			panelHorarioCard = new JPanel();
			panelHorarioCard.setBackground(Color.WHITE);
			layoutHorario = new CardLayout(0, 0);
			panelHorarioCard.setLayout(layoutHorario);
			panelHorarioCard.add(getPanelHorarioSemanal(), "HorarioSemanal");
			panelHorarioCard.add(getPanelHorarioDiario(), "HorarioDiario");
		}
		return panelHorarioCard;
	}

	private JPanel getPanelHorarioDiario() {
		if (panelHorarioDiario == null) {
			panelHorarioDiario = new JPanel();
			panelHorarioDiario.setBackground(Color.WHITE);
			panelHorarioDiario.setBorder(new LineBorder(new Color(0, 0, 0)));
			panelHorarioDiario.setLayout(new GridLayout(3, 1, 0, 0));
			panelHorarioDiario.add(getLbDiaDiario());
			panelHorarioDiario.add(getPanelDatosDiaDiario());
			panelHorarioDiario.add(getScrollPane());
		}
		return panelHorarioDiario;
	}

	private JLabel getLbDiaDiario() {
		if (lbDiaDiario == null) {
			lbDiaDiario = new JLabel("Dia seleccionado");
			lbDiaDiario.setBackground(Color.WHITE);
			lbDiaDiario.setHorizontalAlignment(SwingConstants.CENTER);
			lbDiaDiario.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 15));
		}
		return lbDiaDiario;
	}

	private JPanel getPanelDatosDiaDiario() {
		if (panelDatosDiaDiario == null) {
			panelDatosDiaDiario = new JPanel();
			panelDatosDiaDiario.setBackground(Color.WHITE);
			panelDatosDiaDiario.add(getLbHIniDiaDiario());
			panelDatosDiaDiario.add(getTxHIniDiaDiario());
			panelDatosDiaDiario.add(getLbHFinDiaDiario());
			panelDatosDiaDiario.add(getTxHFinDiaDiario());
		}
		return panelDatosDiaDiario;
	}

	private JLabel getLbHIniDiaDiario() {
		if (lbHIniDiaDiario == null) {
			lbHIniDiaDiario = new JLabel("Hora inicio:");
		}
		return lbHIniDiaDiario;
	}

	private JTextField getTxHIniDiaDiario() {
		if (txHIniDiaDiario == null) {
			txHIniDiaDiario = new JTextField();
			txHIniDiaDiario.setEditable(false);
			txHIniDiaDiario.setColumns(10);
		}
		return txHIniDiaDiario;
	}

	private JLabel getLbHFinDiaDiario() {
		if (lbHFinDiaDiario == null) {
			lbHFinDiaDiario = new JLabel("Hora Fin:");
		}
		return lbHFinDiaDiario;
	}

	private JTextField getTxHFinDiaDiario() {
		if (txHFinDiaDiario == null) {
			txHFinDiaDiario = new JTextField();
			txHFinDiaDiario.setEditable(false);
			txHFinDiaDiario.setColumns(10);
		}
		return txHFinDiaDiario;
	}

	private JButton getBtEliminar() {
		if (btEliminar == null) {
			btEliminar = new JButton("Eliminar");
			btEliminar.setEnabled(false);
			btEliminar.setForeground(new Color(255, 255, 255));
			btEliminar.setBackground(new Color(255, 68, 68));
			btEliminar.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					eliminar();
				}
			});
		}
		return btEliminar;
	}

	private void eliminar() {
		int value = JOptionPane.showConfirmDialog(contentPane,
				"¿Estás seguro de eliminar el horario?\nSe eliminará definitivamente", "Eliminar",
				JOptionPane.WARNING_MESSAGE);
		if (value == JOptionPane.OK_OPTION) {
			eliminarHorario();
		}
	}

	private void eliminarHorario() {
		boolean result;

		if (getRdHorarioDiario().isSelected()) {
			if (id_horario_diario <= 0) {
				JOptionPane.showMessageDialog(contentPane, "Error al eliminar\nNo ha seleccionado ningún horario",
						"Error al eliminar", JOptionPane.ERROR_MESSAGE);
				return;
			}
			result = service.eliminarHorario(id_horario_diario, id_empleado);
		} else {
			if (id_horario_semanal <= 0) {
				JOptionPane.showMessageDialog(contentPane, "Error al eliminar\nNo ha seleccionado ningún horario",
						"Error al eliminar", JOptionPane.ERROR_MESSAGE);
				return;
			}
			result = service.eliminarHorario(id_horario_semanal, id_empleado);
		}
		if (result) {
			JOptionPane.showMessageDialog(contentPane, "Horario eliminado correctamente");
			inicializar();
		} else {
			JOptionPane.showMessageDialog(contentPane, "Ha ocurrido un error", "Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void reiniciar() {
		int value = JOptionPane.showConfirmDialog(contentPane,
				"¿Estás seguro de reiniciar?\nSe perderán los datos que no se hayan guardado", "Reiniciar",
				JOptionPane.WARNING_MESSAGE);
		if (value == JOptionPane.OK_OPTION) {
			inicializar();
		}
	}

	private JScrollPane getScrollPane() {
		if (scrollPane == null) {
			scrollPane = new JScrollPane();
			scrollPane.setViewportView(getTextArea());
		}
		return scrollPane;
	}

	private JTextArea getTextArea() {
		if (txHorariosDiariosDisponibles == null) {
			txHorariosDiariosDisponibles = new JTextArea();
			txHorariosDiariosDisponibles.setFont(new Font("Monospaced", Font.BOLD, 18));
			txHorariosDiariosDisponibles.setBackground(SystemColor.menu);
			txHorariosDiariosDisponibles.setBorder(new LineBorder(new Color(0, 0, 0)));
			txHorariosDiariosDisponibles.setEditable(false);
		}
		return txHorariosDiariosDisponibles;
	}

	private JButton getBtActualizarVista() {
		if (btActualizarVista == null) {
			btActualizarVista = new JButton("Actualizar Vista");
			btActualizarVista.setForeground(Color.WHITE);
			btActualizarVista.setBackground(Color.GRAY);
			btActualizarVista.setEnabled(false);
			btActualizarVista.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					mostrarDatos();
				}
			});
		}
		return btActualizarVista;
	}
}
