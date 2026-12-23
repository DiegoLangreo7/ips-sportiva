package ips.ui.horarios;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.Calendar;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextArea;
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
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;

import com.toedter.calendar.JDateChooser;

import ips.service.EmpleadosService;
import ips.util.Util;

public class SwingJardineros extends JDialog {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private int jardinero_id;
	private int horario_id;
	private int instalacion_id;

	private String dniYNombreEmpleado;
	private String nombreInstalacion;

	private int horaIni;
	private int minIni;
	private int horaFin;
	private int minFin;
	
	private JPanel contentPane;
	private JPanel pnIzquierdo;
	private JPanel pnCentral;
	private JPanel pnDerecho;
	private JLabel lbJardineros;
	private JLabel lbInstalaciones;
	private JScrollPane scrollPane;
	private JScrollPane scrollPane2;
	private JTable tablaJardineros;
	private JTable tablaInstalaciones;
	private JPanel pnNorte;
	private JPanel pnDia2;
	private JPanel pnSur;
	private JLabel lbDia;
	private JLabel lbHorarioSeleccionado;
	private JButton btConfirmar;
	private JButton btSalir;
	private JTextArea txHorario;
	private JDateChooser calendar;
	private EmpleadosService service;
	private JScrollPane scrollPane_1;
	private JPanel pnBotonera;
	private JPanel pnHoras;
	private JPanel pnHorarioInicio;
	private JPanel pnHorarioFin;
	private JPanel pnHorarioInicioSpinner;
	private JPanel pnHorarioInicioTitulo;
	private JPanel pnHorarioFinTitulo;
	private JPanel pnHorarioFinSpinner;
	private JLabel lbHorarioInicio;
	private JLabel lblHorarioFin;
	private JSpinner spHoraInicio;
	private JLabel lbSeparadorInicio;
	private JSpinner spMinInicio;
	private JSpinner spHoraFin;
	private JLabel lbSeparadorFin;
	private JSpinner spMinFin;
	private JButton btActualizarVista;
	private JPanel pnDia;
	private JPanel pnTareas;
	private JLabel lbTareas;
	private JScrollPane scrTareas;
	private JTable tablaTareas;

	/**
	 * Create the frame.
	 */
	public SwingJardineros(EmpleadosService empleadosService) {
		setTitle("Innovazione Progretti Sportiva : Asignar tareas jardineros");
		this.service = empleadosService;
		setIconImage(Toolkit.getDefaultToolkit().getImage(SwingJardineros.class.getResource("/ips/img/logo.png")));
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 1218, 629);
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new GridLayout(0, 3, 20, 10));
		contentPane.add(getPnIzquierdo());
		contentPane.add(getPnCentral());
		contentPane.add(getPnDerecho());

		inicializar();
		configurarTablaJardineros();
	}

	private void inicializar() {
		instalacion_id = -1;
		jardinero_id = -1;
		horario_id = -1;
		dniYNombreEmpleado = null;
		nombreInstalacion = null;

		getCalendar().setEnabled(false);
		getBtConfirmar().setEnabled(false);
		getTxHorario().setText("<Sin horario>");
		getCalendar().setDate(null);
		
		reiniciarTablas();
		activarSpinners(false);
	}

	private void reiniciarTablas() {
		getTablaInstalaciones().setModel(new DefaultTableModel());
		getTablaInstalaciones().setRowSorter(new TableRowSorter<TableModel>());
		getTablaTareas().setModel(new DefaultTableModel());
		getTablaTareas().setRowSorter(new TableRowSorter<TableModel>());
	}

	/**
	 * Activa o desactiva los spinners de los horarios de inicio y fin. Por norma
	 * general, se activarán cuando el usuario seleccione un horario.
	 * 
	 * @param b Booleano que indica si se activan o no.
	 */
	private void activarSpinners(boolean b) {
		getSpHoraFin().setEnabled(b);
		getSpHoraInicio().setEnabled(b);
		getSpMinFin().setEnabled(b);
		getSpMinInicio().setEnabled(b);
	}

	/**
	 * Configura el contenido de la tabla jardineros (añade los jardineros
	 * existentes)
	 */
	private void configurarTablaJardineros() {
		String[] columnas = new String[] { "ID", "DNI", "Nombre", "Apellido", "Tel\u00E9fono", "Fecha Nacimiento",
				"Salario" };

		List<String[]> noticias = service.getJardineros();

		String[][] datos = new String[noticias.size()][];

		for (int i = 0; i < noticias.size(); i++) {
			datos[i] = noticias.get(i);
		}

		DefaultTableModel model = new DefaultTableModel(datos, columnas);
		TableRowSorter<TableModel> sorter = new TableRowSorter<>(model);
		sorter.setComparator(0, (String s1, String s2) -> {
			int num1 = Integer.parseInt(s1);
			int num2 = Integer.parseInt(s2);
			return Integer.compare(num1, num2);
		});

		getTablaJardineros().setModel(model);
		getTablaJardineros().setRowSorter(sorter);
	}

	private JPanel getPnIzquierdo() {
		if (pnIzquierdo == null) {
			pnIzquierdo = new JPanel();
			pnIzquierdo.setBackground(Color.LIGHT_GRAY);
			pnIzquierdo.setLayout(new BorderLayout(20, 0));
			pnIzquierdo.add(getLbJardineros(), BorderLayout.NORTH);
			pnIzquierdo.add(getScrollPane(), BorderLayout.CENTER);
		}
		return pnIzquierdo;
	}

	private JPanel getPnCentral() {
		if (pnCentral == null) {
			pnCentral = new JPanel();
			pnCentral.setBackground(Color.WHITE);
			pnCentral.setLayout(new GridLayout(3, 0, 5, 5));
			pnCentral.add(getPnNorte());
			pnCentral.add(getPnSur());
			pnCentral.add(getPanel_1());
		}
		return pnCentral;
	}

	private JPanel getPnDerecho() {
		if (pnDerecho == null) {
			pnDerecho = new JPanel();
			pnDerecho.setBackground(Color.LIGHT_GRAY);
			pnDerecho.setLayout(new BorderLayout(20, 0));
			pnDerecho.add(getLbInstalaciones(), BorderLayout.NORTH);
			pnDerecho.add(getScrollPane2(), BorderLayout.CENTER);
		}
		return pnDerecho;
	}

	private JLabel getLbJardineros() {
		if (lbJardineros == null) {
			lbJardineros = new JLabel("Jardineros:");
			lbJardineros.setFont(new Font("Arial Black", Font.PLAIN, 20));
		}
		return lbJardineros;
	}

	private JLabel getLbInstalaciones() {
		if (lbInstalaciones == null) {
			lbInstalaciones = new JLabel("Instalaciones disponibles:");
			lbInstalaciones.setFont(new Font("Arial Black", Font.PLAIN, 16));
		}
		return lbInstalaciones;
	}

	private JScrollPane getScrollPane() {
		if (scrollPane == null) {
			scrollPane = new JScrollPane();
			scrollPane.setViewportView(getTablaJardineros());
		}
		return scrollPane;
	}

	private JScrollPane getScrollPane2() {
		if (scrollPane2 == null) {
			scrollPane2 = new JScrollPane();
			scrollPane2.setViewportView(getTablaInstalaciones());
		}
		return scrollPane2;
	}

	private JTable getTablaJardineros() {
		if (tablaJardineros == null) {
			tablaJardineros = new JTable();
			tablaJardineros.setBorder(new LineBorder(new Color(0, 0, 0)));
			tablaJardineros.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			tablaJardineros.setDefaultEditor(Object.class, null);
			tablaJardineros.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
				@Override
				public void valueChanged(ListSelectionEvent event) {
					comprobarFilaJardineros(event);
				}
			});
		}
		return tablaJardineros;
	}

	/**
	 * Comprueba si se ha seleccionado una fila de la tabla jardineros. Si se ha
	 * seleccionado, se guarda el id del jardinero y se desbloquea el JDateChooser
	 * 
	 * @param event Evento que contiene toda la información necesaria.
	 */
	private void comprobarFilaJardineros(ListSelectionEvent event) {
		if (!event.getValueIsAdjusting()) {
			int filaSeleccionada = getTablaJardineros().getSelectedRow();
			if (filaSeleccionada != -1) {
				inicializar();
				int id = Integer.parseInt((String) getTablaJardineros().getValueAt(filaSeleccionada, 0));
				this.dniYNombreEmpleado = ((String) getTablaJardineros().getValueAt(filaSeleccionada, 1)) + " "
						+ ((String) getTablaJardineros().getValueAt(filaSeleccionada, 2));
				this.jardinero_id = id;
				getCalendar().setEnabled(true);
				pintarTareasYaAsignadas();
			}
		}
	}

	private void pintarTareasYaAsignadas() {
		if(jardinero_id<0) {
			return;
		}
		String[] columnas = new String[] { "DNI", "Jardinero", "Instalación", "Hora Inicio", "Hora Fin" };

		List<String[]> tareas = service.findTareasJardinerosById(jardinero_id);

		String[][] datos = new String[tareas.size()][];

		for (int i = 0; i < tareas.size(); i++) {
			datos[i] = tareas.get(i);
		}

		DefaultTableModel model = new DefaultTableModel(datos, columnas);
		TableRowSorter<TableModel> sorter = new TableRowSorter<>(model);
		sorter.setComparator(0, (String s1, String s2) -> {
			int num1 = Integer.parseInt(s1);
			int num2 = Integer.parseInt(s2);
			return Integer.compare(num1, num2);
		});

		getTablaTareas().setModel(model);
		getTablaTareas().setRowSorter(sorter);
	}

	/**
	 * Configura la tabla de instalaciones (pinta las instalaciones disponibles en
	 * el horario seleccionado para el jardinero seleccionado)
	 */
	private void configurarTablaInstalaciones() {
		if (jardinero_id < 0 || horario_id < 0) {
			return;
		}
		String[] columnas = new String[] { "ID", "Nombre" };

		List<String[]> instalaciones = service.getInstalacionesDisponiblesJardineros(jardinero_id, getHorarioInicio(),
				getHorarioFin());

		String[][] datos = new String[instalaciones.size()][];

		for (int i = 0; i < instalaciones.size(); i++) {
			datos[i] = instalaciones.get(i);
		}

		DefaultTableModel model = new DefaultTableModel(datos, columnas);
		TableRowSorter<TableModel> sorter = new TableRowSorter<>(model);
		sorter.setComparator(0, (String s1, String s2) -> {
			int num1 = Integer.parseInt(s1);
			int num2 = Integer.parseInt(s2);
			return Integer.compare(num1, num2);
		});

		getTablaInstalaciones().setModel(model);
		getTablaInstalaciones().setRowSorter(sorter);
	}

	private String getHorarioInicio() {
		int horaIni = (int) getSpHoraInicio().getValue();
		int minIni = (int) getSpMinInicio().getValue();
		
		String hIni = horaIni < 10 ? "0" + horaIni : horaIni+"";
		String mIni = minIni < 10 ? "0" + minIni : minIni+"";
		
		return hIni + ":" + mIni;
	}

	private String getHorarioFin() {
		int horaFin = (int) getSpHoraFin().getValue();
		int minFin = (int) getSpMinFin().getValue();
		
		String hFin = horaFin < 10 ? "0" + horaFin : horaFin+"";
		String mFin = minFin < 10 ? "0" + minFin : minFin+"";
		
		return hFin + ":" + mFin;
	}

	private JTable getTablaInstalaciones() {
		if (tablaInstalaciones == null) {
			tablaInstalaciones = new JTable();
			tablaInstalaciones.setBorder(new LineBorder(new Color(0, 0, 0)));
			tablaInstalaciones.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			tablaInstalaciones.setDefaultEditor(Object.class, null);
			tablaInstalaciones.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
				@Override
				public void valueChanged(ListSelectionEvent event) {
					comprobarFilaInstalaciones(event);
				}
			});
		}
		return tablaInstalaciones;
	}

	private void comprobarFilaInstalaciones(ListSelectionEvent event) {
		if (!event.getValueIsAdjusting()) {
			int filaSeleccionada = getTablaInstalaciones().getSelectedRow();
			if (filaSeleccionada != -1) {
				int id = Integer.parseInt((String) getTablaInstalaciones().getValueAt(filaSeleccionada, 0));
				this.nombreInstalacion = ((String) getTablaInstalaciones().getValueAt(filaSeleccionada, 1));
				this.instalacion_id = id;
				getBtConfirmar().setEnabled(true);
			}
		}
	}

	private JPanel getPnNorte() {
		if (pnNorte == null) {
			pnNorte = new JPanel();
			pnNorte.setBackground(Color.WHITE);
			pnNorte.setLayout(new GridLayout(2, 1, 0, 0));
			pnNorte.add(getPnDia());
			pnNorte.add(getPnDia2());
		}
		return pnNorte;
	}

	private JPanel getPnDia2() {
		if (pnDia2 == null) {
			pnDia2 = new JPanel();
			pnDia2.setBackground(Color.WHITE);
			pnDia2.setLayout(new GridLayout(2, 1, 0, 0));
			pnDia2.add(getLbHorarioSeleccionado());
			pnDia2.add(getScrollPane_1());
		}
		return pnDia2;
	}

	private JPanel getPnSur() {
		if (pnSur == null) {
			pnSur = new JPanel();
			pnSur.setBackground(Color.WHITE);
			pnSur.setLayout(new GridLayout(2, 1, 0, 0));
			pnSur.add(getPnHoras());
			pnSur.add(getPnBotonera());
		}
		return pnSur;
	}

	private JLabel getLbDia() {
		if (lbDia == null) {
			lbDia = new JLabel("Dia:");
			lbDia.setHorizontalAlignment(SwingConstants.CENTER);
			lbDia.setFont(new Font("Arial", Font.BOLD, 15));
		}
		return lbDia;
	}

	private JLabel getLbHorarioSeleccionado() {
		if (lbHorarioSeleccionado == null) {
			lbHorarioSeleccionado = new JLabel("Horario seleccionado:");
			lbHorarioSeleccionado.setHorizontalAlignment(SwingConstants.CENTER);
			lbHorarioSeleccionado.setFont(new Font("Arial", Font.BOLD, 15));
		}
		return lbHorarioSeleccionado;
	}

	private JButton getBtConfirmar() {
		if (btConfirmar == null) {
			btConfirmar = new JButton("Confirmar");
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
		if (horario_id < 0 || instalacion_id < 0 || jardinero_id < 0) {
			return;
		}
		if(!comprobarHorasCorrectas())
		{
			JOptionPane.showMessageDialog(contentPane, "Error en el formato de la hora\nEl horario seleccionado debe de estar entre las "+getHorarioInicio()+" y las "+getHorarioFin(), "Error en formato de hora", JOptionPane.ERROR_MESSAGE);
			return;
		}
		if (service.aniadirTareaAJardinero(jardinero_id, getHorarioInicio(), getHorarioFin(), instalacion_id)) {
			JOptionPane.showMessageDialog(contentPane, "Se le ha realizado la siguiente asignación:\nJardinero: "
					+ dniYNombreEmpleado + "\nHorario: " + getHorarioInicio()+" - "+getHorarioFin()+ "\nInstalacion: " + nombreInstalacion);
			inicializar();
		} else {
			JOptionPane.showMessageDialog(contentPane, "Ha ocurrido un error", "Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	/**
	 * Comprueba que el horario seleccionado por el usuario este dentro del horario laboral del jardinero.
	 * @return true si lo cumple o false en caso contrario
	 */
	private boolean comprobarHorasCorrectas() {
		boolean mIni, mFin;
		boolean hIni = ((int)getSpHoraInicio().getValue())>=horaIni;
		boolean hFin = ((int)getSpHoraFin().getValue())<=horaFin;
		if(((int)getSpHoraInicio().getValue())==horaIni){
			mIni = ((int)getSpMinInicio().getValue())>=minIni;
		} else {
			mIni = true;
		}
		
		if(((int)getSpHoraFin().getValue())==horaFin){
			mFin = ((int)getSpMinFin().getValue())<=minFin;
		} else {
			mFin = true;
		}
		
		return hIni && hFin && mIni && mFin;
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

	private void salir() {
		int value = JOptionPane.showConfirmDialog(contentPane, "¿Está seguro de salir?\nVolverá al menú principal");
		if (value == JOptionPane.OK_OPTION) {
			dispose();
		}
	}

	private JTextArea getTxHorario() {
		if (txHorario == null) {
			txHorario = new JTextArea();
			txHorario.setFont(new Font("Arial", Font.ITALIC, 13));
			txHorario.setMargin(new Insets(20, 150, 0, 0));
			txHorario.setToolTipText("Horario disponible según la fecha seleccionada.");
			txHorario.setText("<Sin horario>");
			txHorario.setEditable(false);
		}
		return txHorario;
	}

	private JDateChooser getCalendar() {
		if (calendar == null) {
			calendar = new JDateChooser();
			calendar.setDateFormatString("yyyy-MM-dd");
			calendar.addPropertyChangeListener(new PropertyChangeListener() {
				@Override
				public void propertyChange(PropertyChangeEvent evt) {
					pintarHorario();
				}
			});
		}
		return calendar;
	}

	private void pintarHorario() {
		if (getCalendar().getDate() == null) {
			return;
		}
		String horario = cambiarFormato(
				service.getHorarioDiario(jardinero_id, Util.deFechaAString(getCalendar().getDate())));
		if (horario == null) {
			String diaSemana = Util.getDiaSemana(getCalendar().getCalendar().get(Calendar.DAY_OF_WEEK));
			String horarioSemanal = cambiarFormato(service.getHorarioSemanal(jardinero_id, diaSemana));
			getTxHorario().setText(horarioSemanal == null ? "<Sin horario>" : horarioSemanal);
		} else {
			getTxHorario().setText(horario);
		}
	}

	private String cambiarFormato(String h) {
		if (h == null) {
			return null;
		}
		StringBuilder str = new StringBuilder();
		String[] horario = h.split(";");
		str.append("ID Horario: ");
		str.append(horario[0]);
		str.append("\n");
		str.append("Hora de inicio: ");
		str.append(horario[1]);
		str.append("\n");
		str.append("Hora de fin: ");
		str.append(horario[2]);

		this.horario_id = Integer.parseInt(horario[0]);
		String[] inicio = horario[1].split(":");
		horaIni = Integer.parseInt(inicio[0]);
		minIni = Integer.parseInt(inicio[1]);

		String[] fin = horario[2].split(":");
		horaFin = Integer.parseInt(fin[0]);
		minFin = Integer.parseInt(fin[1]);
		
		configurarSpinners();
		activarSpinners(true);
		
		return str.toString();
	}

	private void configurarSpinners() {
		getSpHoraInicio().setModel(new SpinnerNumberModel(horaIni, horaIni, horaFin, 1));
        getSpMinInicio().setModel(new SpinnerNumberModel(minIni, 0, 59, 1));
        getSpHoraFin().setModel(new SpinnerNumberModel(horaIni, horaIni, horaFin, 1));
        getSpMinFin().setModel(new SpinnerNumberModel(minIni, 0, 59, 1));
	}

	private JScrollPane getScrollPane_1() {
		if (scrollPane_1 == null) {
			scrollPane_1 = new JScrollPane();
			scrollPane_1.setViewportView(getTxHorario());
		}
		return scrollPane_1;
	}

	private JPanel getPnBotonera() {
		if (pnBotonera == null) {
			pnBotonera = new JPanel();
			FlowLayout flowLayout = (FlowLayout) pnBotonera.getLayout();
			flowLayout.setVgap(30);
			pnBotonera.setBackground(Color.WHITE);
			pnBotonera.add(getBtConfirmar());
			pnBotonera.add(getBtActualizarVista());
			pnBotonera.add(getBtSalir());
		}
		return pnBotonera;
	}

	private JPanel getPnHoras() {
		if (pnHoras == null) {
			pnHoras = new JPanel();
			pnHoras.setBackground(Color.WHITE);
			pnHoras.setLayout(new GridLayout(2, 1, 0, 0));
			pnHoras.add(getPnHorarioInicio());
			pnHoras.add(getPnHorarioFin());
		}
		return pnHoras;
	}

	private JPanel getPnHorarioInicio() {
		if (pnHorarioInicio == null) {
			pnHorarioInicio = new JPanel();
			pnHorarioInicio.setBackground(Color.WHITE);
			pnHorarioInicio.setLayout(new GridLayout(2, 1, 0, 0));
			pnHorarioInicio.add(getPnHorarioInicioTitulo());
			pnHorarioInicio.add(getPnHorarioInicioSpinner());
		}
		return pnHorarioInicio;
	}

	private JPanel getPnHorarioFin() {
		if (pnHorarioFin == null) {
			pnHorarioFin = new JPanel();
			pnHorarioFin.setBackground(Color.WHITE);
			pnHorarioFin.setLayout(new GridLayout(0, 1, 0, 0));
			pnHorarioFin.add(getPnHorarioFinTitulo());
			pnHorarioFin.add(getPnHorarioFinSpinner());
		}
		return pnHorarioFin;
	}

	private JPanel getPnHorarioInicioSpinner() {
		if (pnHorarioInicioSpinner == null) {
			pnHorarioInicioSpinner = new JPanel();
			pnHorarioInicioSpinner.setBackground(Color.WHITE);
			pnHorarioInicioSpinner.add(getSpHoraInicio());
			pnHorarioInicioSpinner.add(getLbSeparadorInicio());
			pnHorarioInicioSpinner.add(getSpMinInicio());
		}
		return pnHorarioInicioSpinner;
	}

	private JPanel getPnHorarioInicioTitulo() {
		if (pnHorarioInicioTitulo == null) {
			pnHorarioInicioTitulo = new JPanel();
			pnHorarioInicioTitulo.setBackground(Color.WHITE);
			pnHorarioInicioTitulo.add(getLbHorarioInicio());
		}
		return pnHorarioInicioTitulo;
	}

	private JPanel getPnHorarioFinTitulo() {
		if (pnHorarioFinTitulo == null) {
			pnHorarioFinTitulo = new JPanel();
			pnHorarioFinTitulo.setBackground(Color.WHITE);
			pnHorarioFinTitulo.add(getLblHorarioFin());
		}
		return pnHorarioFinTitulo;
	}

	private JPanel getPnHorarioFinSpinner() {
		if (pnHorarioFinSpinner == null) {
			pnHorarioFinSpinner = new JPanel();
			pnHorarioFinSpinner.setBackground(Color.WHITE);
			pnHorarioFinSpinner.add(getSpHoraFin());
			pnHorarioFinSpinner.add(getLbSeparadorFin());
			pnHorarioFinSpinner.add(getSpMinFin());
		}
		return pnHorarioFinSpinner;
	}

	private JLabel getLbHorarioInicio() {
		if (lbHorarioInicio == null) {
			lbHorarioInicio = new JLabel("Horario de inicio:");
		}
		return lbHorarioInicio;
	}

	private JLabel getLblHorarioFin() {
		if (lblHorarioFin == null) {
			lblHorarioFin = new JLabel("Horario de fin");
		}
		return lblHorarioFin;
	}

	private JSpinner getSpHoraInicio() {
		if (spHoraInicio == null) {
			spHoraInicio = new JSpinner();
			spHoraInicio.addChangeListener(new ChangeListener() {
				@Override
				public void stateChanged(ChangeEvent e) {
					delimitarHora(e);
					configurarTablaInstalaciones();
				}
			});
			spHoraInicio.setEnabled(false);
		}
		return spHoraInicio;
	}

	/**
	 * Delimita la hora final para que no se pueda coger una anterior a la inicial.
	 * 
	 * @param e
	 */
	public void delimitarHora(ChangeEvent e) {
		int horaInicioSeleccionada = (int) getSpHoraInicio().getValue();
	    int minutoInicioSeleccionado = (int) getSpMinInicio().getValue();
	    int horaFinSeleccionada = (int) getSpHoraFin().getValue();
	    int minutoFinSeleccionado = (int) getSpMinFin().getValue();

	    if (horaInicioSeleccionada == horaFin) {
	    	getSpMinInicio().setModel(new SpinnerNumberModel(minutoInicioSeleccionado, minIni, minFin, 1));
	    } else {
	    	getSpMinInicio().setModel(new SpinnerNumberModel(minutoInicioSeleccionado, minIni, 59, 1));
	    }

	    if (horaInicioSeleccionada > horaFinSeleccionada) {
	    	getSpHoraFin().setValue(horaInicioSeleccionada);
	    	getSpMinFin().setValue(minutoInicioSeleccionado);
	    } else if (horaInicioSeleccionada == horaFinSeleccionada && minutoInicioSeleccionado > minutoFinSeleccionado) {
	    	getSpMinFin().setValue(minutoInicioSeleccionado);
	    }

	    spHoraFin.setModel(new SpinnerNumberModel(horaFinSeleccionada, horaInicioSeleccionada, horaFin, 1));

	    if (horaFinSeleccionada == horaFin) {
	    	getSpMinFin().setModel(new SpinnerNumberModel(minutoFinSeleccionado, 0, minFin, 1));
	    	if(minutoFinSeleccionado>minFin) {
	    		getSpMinFin().setValue(minFin);
	    	}
	    } else if (horaFinSeleccionada == horaInicioSeleccionada) {
	    	getSpMinFin().setModel(new SpinnerNumberModel(minutoFinSeleccionado, minutoInicioSeleccionado, 59, 1));
	    } else {
	    	getSpMinFin().setModel(new SpinnerNumberModel(minutoFinSeleccionado, 0, 59, 1));
	    }
	}
	
	private JLabel getLbSeparadorInicio() {
		if (lbSeparadorInicio == null) {
			lbSeparadorInicio = new JLabel(":");
		}
		return lbSeparadorInicio;
	}

	private JSpinner getSpMinInicio() {
		if (spMinInicio == null) {
			spMinInicio = new JSpinner();
			spMinInicio.setEnabled(false);
			spMinInicio.addChangeListener(new ChangeListener() {
				@Override
				public void stateChanged(ChangeEvent e) {
					delimitarHora(e);
					configurarTablaInstalaciones();
				}
			});
		}
		return spMinInicio;
	}

	private JSpinner getSpHoraFin() {
		if (spHoraFin == null) {
			spHoraFin = new JSpinner();
			spHoraFin.setEnabled(false);
			spHoraFin.addChangeListener(new ChangeListener() {
				@Override
				public void stateChanged(ChangeEvent e) {
					delimitarHora(e);
					configurarTablaInstalaciones();
				}
			});
		}
		return spHoraFin;
	}

	private JLabel getLbSeparadorFin() {
		if (lbSeparadorFin == null) {
			lbSeparadorFin = new JLabel(":");
		}
		return lbSeparadorFin;
	}

	private JSpinner getSpMinFin() {
		if (spMinFin == null) {
			spMinFin = new JSpinner();
			spMinFin.setEnabled(false);
			spMinFin.addChangeListener(new ChangeListener() {
				@Override
				public void stateChanged(ChangeEvent e) {
					delimitarHora(e);
					configurarTablaInstalaciones();
				}
			});
		}
		return spMinFin;
	}

	private JButton getBtActualizarVista() {
		if (btActualizarVista == null) {
			btActualizarVista = new JButton("Actualizar Vista");
			btActualizarVista.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					configurarTablaInstalaciones();
				}
			});
		}
		return btActualizarVista;
	}

	private JPanel getPnDia() {	
		if (pnDia == null) {
			pnDia = new JPanel();
			pnDia.setBackground(Color.WHITE);
			FlowLayout flowLayout = (FlowLayout) pnDia.getLayout();
			flowLayout.setVgap(30);
			pnDia.add(getLbDia());
			pnDia.add(getCalendar());
		}
		return pnDia;
	}

	private JPanel getPanel_1() {
		if (pnTareas == null) {
			pnTareas = new JPanel();
			pnTareas.setBackground(Color.WHITE);
			pnTareas.setLayout(new BorderLayout(0, 0));
			pnTareas.add(getLbTareas(), BorderLayout.NORTH);
			pnTareas.add(getScrTareas(), BorderLayout.CENTER);
		}
		return pnTareas;
	}

	private JLabel getLbTareas() {
		if (lbTareas == null) {
			lbTareas = new JLabel("Tareas ya asignadas al empleado");
			lbTareas.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 16));
			lbTareas.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return lbTareas;
	}

	private JScrollPane getScrTareas() {
		if (scrTareas == null) {
			scrTareas = new JScrollPane();
			scrTareas.setViewportView(getTablaTareas());
		}
		return scrTareas;
	}
	private JTable getTablaTareas() {
		if (tablaTareas == null) {
			tablaTareas = new JTable();
			tablaTareas.setRowSelectionAllowed(false);
		}
		return tablaTareas;
	}
}
