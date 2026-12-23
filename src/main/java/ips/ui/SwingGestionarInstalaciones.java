
package ips.ui;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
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
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;

import com.toedter.calendar.JDateChooser;

import ips.service.CredencialesService;
import ips.service.EmpleadosService;
import ips.service.FacturaService;
import ips.ui.sesion.SwingVentanaAministrador;
import net.miginfocom.swing.MigLayout;

public class SwingGestionarInstalaciones extends JDialog {

	/**
	 * 
	 */
	private EmpleadosService service;
	private int importe;
	private boolean campoElegido;
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private CardLayout layout;
	private JPanel panelPrincipal;
	private JScrollPane panelTabla;
	private JTable tableHorariosRegistrados;
	private JPanel panelDatos;
	private JPanel panelCabecera;
	private JLabel lblHorariosRegistrados;
	private JButton btnContinuar;
	private JPanel panelDatosReservante;
	private JButton btnAtras;
	private JDateChooser dcFechaInicio;
	private JLabel lblSelecionarDiaReserva;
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
	private JButton btnAnadirReserva;
	private JLabel lblSeleccionarInstalacion;
	private JComboBox<String> cbInstalaciones;
	private JTextField txtNombreReservante;
	private JLabel lblNombreReservante;
	private JTextField txtTarjeta;
	private JLabel lblTarjeta;
	private JLabel lblImporte;
	private JTextField txtImporte;
	private JLabel lblDatosDiaReserva;
	private JLabel lblDatosReservante;
	private JButton btnsalir;
	private CredencialesService credenciales;

	/**
	 * Create the frame.
	 * 
	 * @param serviceManager
	 */
	public SwingGestionarInstalaciones(EmpleadosService serviceManager, CredencialesService cred) {
		this.credenciales = cred;
		this.service = serviceManager;
		setBounds(100, 100, 1000, 350);
		setMinimumSize(new Dimension(1100, 300));
		setIconImage(Toolkit.getDefaultToolkit().getImage(SwingVentanaAministrador.class.getResource("/ips/img/logo.png")));
		setTitle("Innovazione Progretti Sportiva España : Menu "+credenciales.getUsuarioActual().getUsername()+" : Gestion de reserva de instalaciones");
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
		cargarInstalaciones();
		campoElegido = false;
	}

	/////////////////////////////////////////////////////////////////////////////

	private void cargarInstalaciones() {
		List<String> instalaciones = service.obtenerInstalaciones();
		cbInstalaciones.removeAllItems();

		for (String instalacion : instalaciones) {
			cbInstalaciones.addItem(instalacion);
		}
	}

	private void configurarSpinners() {
		spHoraIni.addChangeListener(e -> actualizarHoraFin());
		spMinIni.addChangeListener(e -> actualizarHoraFin());
	}

	private void actualizarHoraFin() {
		int horaIni = (Integer) spHoraIni.getValue();
		int minIni = (Integer) spMinIni.getValue();

		int nuevaHoraFin = horaIni;
		int nuevosMinFin = minIni + 60;

		if (nuevosMinFin >= 60) {
			nuevaHoraFin++;
			nuevosMinFin -= 60;
		}

		getSpHoraFin().setModel(new SpinnerNumberModel(nuevaHoraFin, nuevaHoraFin, 21, 1));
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

	/**
	 * Comprueba que los campos esten correctos en la seccion de datos de la reserva
	 * 
	 * @return
	 */
	private boolean comprobarCampos() {
		if (getDcFechaInicio().getDate() == null) {
			JOptionPane.showMessageDialog(contentPane, "No se ha seleccionado la fecha de la reserva", "Error",
					JOptionPane.ERROR_MESSAGE);
			return false;
		}
		if (getCbInstalaciones().getSelectedItem() == null) {
			JOptionPane.showMessageDialog(contentPane, "No se ha seleccionado una instalacion", "Error",
					JOptionPane.ERROR_MESSAGE);
		}
		return true;
	}

	/**
	 * Comprueba que el dia elegido y a la hora elegida no haya ningun compromiso
	 * con ningun equipo.
	 * 
	 * @return
	 */
	private boolean comprobarFecha() {
		int horaIni = (Integer) getSpHoraIni().getValue();
		int minIni = (Integer) getSpMinIni().getValue();
		int horaFin = (Integer) getSpHoraFin().getValue();
		int minFin = (Integer) getSpMinFin().getValue();
		Date date = getDcFechaInicio().getDate();
		String datosDia = obtenerDatosDelDia(date);
		if (service.comprobarFecha(datosDia, horaIni, minIni, horaFin, minFin,
				getCbInstalaciones().getSelectedItem().toString().split("[\\[\\]]")[1])) {
			JOptionPane.showMessageDialog(contentPane, "Se puede reservar el dia y hora seleccionados.", "Información",
					JOptionPane.INFORMATION_MESSAGE);
			return true;
		} else {
			JOptionPane.showMessageDialog(contentPane,
					"No se puede reservar el dia y hora elegidos puesto que esta ocupado.", "Error",
					JOptionPane.ERROR_MESSAGE);
			return false;
		}
	}

	/**
	 * Revisa los datos del horario, y en caso de ser correctos procede a pedir los
	 * datos del reservante
	 */
	private void confirmarHorario() {
		setTitle("Innovazione Progretti Sportiva España : Gestion de reserva de instalaciones : Datos del reservante");
		getPanelDatosReservante().setVisible(true);
		setBounds(100, 100, 1400, 350);
		calcularImporte();
		deshabilitarDatos();
	}

	/**
	 * Calcula el importe a pagar por el usuario de la reserva y lo muestra en un
	 * txt field
	 */
	private void calcularImporte() {
		int importe = calcularHoras() * 50;
		getTxtImporte().setText(importe + " €");
		this.importe = importe;
	}

	/**
	 * Calcula las horas para proceder a calcular el importe.
	 * 
	 * @return
	 */
	public int calcularHoras() {
		int minutosInicio = (Integer) getSpHoraIni().getValue() * 60 + (Integer) getSpMinIni().getValue();
		int minutosFin = (Integer) getSpHoraFin().getValue() * 60 + (Integer) getSpMinFin().getValue();
		int diferenciaMinutos = minutosFin - minutosInicio;
		int horasDiferencia = diferenciaMinutos / 60;
		return horasDiferencia;
	}

	/**
	 * Deshabilita los datos del panel de horario para no poder ser modificado
	 * mientras pide los datos del reservante.
	 */
	private void deshabilitarDatos() {
		getDcFechaInicio().setEnabled(false);
		getSpHoraIni().setEnabled(false);
		getSpMinIni().setEnabled(false);
		getSpHoraFin().setEnabled(false);
		getSpMinFin().setEnabled(false);
		getCbInstalaciones().setEnabled(false);
		getBtnContinuar().setEnabled(false);
	}

	/**
	 * Vuelve a habilitar el panel de datos del horario para su modificacion.
	 */
	private void habilitarDatos() {
		getDcFechaInicio().setEnabled(true);
		getSpHoraIni().setEnabled(true);
		getSpMinIni().setEnabled(true);
		getSpHoraFin().setEnabled(true);
		getSpMinFin().setEnabled(true);
		getCbInstalaciones().setEnabled(true);
		getBtnContinuar().setEnabled(true);
		getTxtNombreReservante().setText("");
		getTxtTarjeta().setText("");
	}

	/**
	 * Revisa los datos del usuario
	 * 
	 * @return
	 */
	private boolean comprobarFinalizacion() {
		if (getTxtNombreReservante().getText().isBlank()) {
			JOptionPane.showMessageDialog(contentPane, "Debe añadirse un nombre para la reserva", "Error",
					JOptionPane.ERROR_MESSAGE);
			return false;
		}
		if (getTxtTarjeta().getText().isBlank()) {
			JOptionPane.showMessageDialog(contentPane, "Debe añadirse un numero de tarjeta para la reserva", "Error",
					JOptionPane.ERROR_MESSAGE);
			return false;
		}
		try {
			Integer.parseInt(getTxtTarjeta().getText());
			return true;
		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(contentPane, "El numero de la tarjeta debe ser un numero", "Error",
					JOptionPane.ERROR_MESSAGE);
			return false;
		}
	}

	/**
	 * En caso de estar todos los datos bien introducidos, formaliza la reserva.
	 */
	public void finalizarReserva() {
		String[] parts = getCbInstalaciones().getSelectedItem().toString().split("\\[|\\]|,");
		String idInstalacion = parts[1].trim();
		if (service.registrarHorariorReserva(Integer.parseInt(idInstalacion), getTxtNombreReservante().getText(),
				Integer.parseInt(getTxtTarjeta().getText()),
				String.format("%02d:%02d", getSpHoraIni().getValue(), getSpMinIni().getValue()),
				String.format("%02d:%02d", getSpHoraFin().getValue(), getSpMinFin().getValue()),
				this.obtenerDatosDelDia(getDcFechaInicio().getDate()))) {
			FacturaService fs = new FacturaService();
			fs.finalizarReserva(importe);
			JOptionPane.showMessageDialog(contentPane, "Se ha añadido la reserva con exito", "Información",
					JOptionPane.INFORMATION_MESSAGE);
			this.dispose();
		}
	}

	//////////////////////////////////////////////////////////////////////////////

	private JPanel getPanelPrincipal() {
		if (panelPrincipal == null) {
			panelPrincipal = new JPanel();
			panelPrincipal.setBackground(Color.WHITE);
			panelPrincipal.setLayout(new BorderLayout(0, 0));
			panelPrincipal.add(getPanelTabla(), BorderLayout.WEST);
			getPanelTabla().setPreferredSize(new Dimension(600, 100));
			panelPrincipal.add(getPanelDatos(), BorderLayout.CENTER);
			panelPrincipal.add(getPanelCabecera(), BorderLayout.NORTH);
			panelPrincipal.add(getPanelDatosReservante(), BorderLayout.EAST);
		}
		return panelPrincipal;
	}

	private JScrollPane getPanelTabla() {
		if (panelTabla == null) {
			panelTabla = new JScrollPane();
			panelTabla.setBorder(new LineBorder(new Color(0, 0, 0)));
			panelTabla.setViewportView(getTableHorariosRegistrados());
		}
		return panelTabla;
	}

	private JTable getTableHorariosRegistrados() {
		if (tableHorariosRegistrados == null) {
			tableHorariosRegistrados = new JTable();
			tableHorariosRegistrados.setEnabled(false);
			tableHorariosRegistrados.setBackground(Color.WHITE);
			tableHorariosRegistrados.getTableHeader().setReorderingAllowed(false);
			tableHorariosRegistrados.setDefaultEditor(Object.class, null);
		}
		return tableHorariosRegistrados;
	}

	private void mostrarHorarios() {
		DefaultTableModel model = new DefaultTableModel();
		String[] columnas = new String[] { "Hora inicio", "Hora final", "Dia", "Propietario", "Instalacion"};
		for (String col : columnas) {
			model.addColumn(col);
		}
		List<String[]> horarios = service.getHorariosInstalaciones();
		for (String[] horario : horarios) {
			model.addRow(horario);
		}
		getTableHorariosRegistrados().setModel(model);
	}

	private JPanel getPanelDatos() {
		if (panelDatos == null) {
			panelDatos = new JPanel();
			panelDatos.setBackground(Color.WHITE);
			panelDatos.setLayout(new MigLayout("", "[grow][][grow][grow]",
					"[][][grow][][grow][grow][][][][][][][][][][][][][][][][][][]"));
			panelDatos.add(getLblDatosDiaReserva(), "cell 1 0");
			panelDatos.add(getLblSelecionarDiaReserva(), "cell 1 3,alignx trailing,growy");
			panelDatos.add(getDcFechaInicio(), "cell 2 3,grow");
			panelDatos.add(getLblSeleccionarHoraInicio(), "cell 1 4,alignx trailing,growy");
			panelDatos.add(getPanelHoraInicioSpinner(), "cell 2 4,growx,aligny center");
			panelDatos.add(getLblSeleccionarHoraFinal(), "cell 1 5,alignx trailing,growy");
			panelDatos.add(getPanelHoraFinSpinner(), "cell 2 5,growx,aligny center");
			panelDatos.add(getLblSeleccionarInstalacion(), "cell 1 6,alignx trailing,growy");
			panelDatos.add(getCbInstalaciones(), "cell 2 6,growx");
			panelDatos.add(getBtnsalir(), "cell 1 23,grow");
			panelDatos.add(getBtnContinuar(), "cell 2 23");
		}
		return panelDatos;
	}

	private JPanel getPanelCabecera() {
		if (panelCabecera == null) {
			panelCabecera = new JPanel();
			panelCabecera.setBackground(Color.WHITE);
			panelCabecera.setLayout(new BorderLayout(0, 0));
			panelCabecera.add(getLblHorariosRegistrados(), BorderLayout.WEST);
		}
		return panelCabecera;
	}

	private JLabel getLblHorariosRegistrados() {
		if (lblHorariosRegistrados == null) {
			lblHorariosRegistrados = new JLabel("Horarios registrados:");
			lblHorariosRegistrados.setLabelFor(getTableHorariosRegistrados());
			lblHorariosRegistrados.setFont(new Font("Arial Black", Font.BOLD, 12));
			lblHorariosRegistrados.setBackground(Color.WHITE);
		}
		return lblHorariosRegistrados;
	}

	private JButton getBtnContinuar() {
		if (btnContinuar == null) {
			btnContinuar = new JButton("Comprobar y añadir horario");
			btnContinuar.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					if (comprobarCampos() && comprobarFecha()) {
						confirmarHorario();
					}
				}
			});
		}
		return btnContinuar;
	}

	private JPanel getPanelDatosReservante() {
		if (panelDatosReservante == null) {
			panelDatosReservante = new JPanel();
			panelDatosReservante.setBorder(new LineBorder(new Color(0, 0, 0)));
			panelDatosReservante.setBackground(Color.WHITE);
			panelDatosReservante.setLayout(new MigLayout("", "[grow][grow][grow]",
					"[][][grow][][grow][grow][][][][][][][][][][][][][][][][][][]"));
			panelDatosReservante.add(getLblDatosReservante(), "cell 0 0");
			panelDatosReservante.add(getLblNombreReservante(), "cell 0 3,alignx trailing,growy");
			panelDatosReservante.add(getTxtNombreReservante(), "cell 1 3,growx,aligny center");
			panelDatosReservante.add(getLblTarjeta(), "cell 0 4,alignx trailing,aligny baseline");
			panelDatosReservante.add(getTxtTarjeta(), "cell 1 4,growx,aligny center");
			panelDatosReservante.add(getLblImporte(), "cell 0 5,alignx trailing,aligny baseline");
			panelDatosReservante.add(getTxtImporte(), "cell 1 5,growx,aligny center");
			panelDatosReservante.add(getBtnAtras(), "cell 0 23");
			panelDatosReservante.add(getBtnAnadirReserva(), "cell 1 23");
			panelDatosReservante.setVisible(false);
		}
		return panelDatosReservante;
	}

	private JButton getBtnAtras() {
		if (btnAtras == null) {
			btnAtras = new JButton("Atras");
			btnAtras.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					habilitarDatos();
					setTitle("Innovazione Progretti Sportiva España : Gestion de reserva de instalaciones");
					getPanelDatosReservante().setVisible(false);
					setBounds(100, 100, 1000, 350);
				}
			});
		}
		return btnAtras;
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

							getSpHoraIni().setModel(new SpinnerNumberModel(hora, hora, 21, 1));
							getSpMinIni().setModel(new SpinnerNumberModel(minutos, minutos, 59, 1));
							actualizarHoraFin();
							
						} else {
							getSpHoraIni().setModel(new SpinnerNumberModel(8, 8, 21, 1));
							getSpMinIni().setModel(new SpinnerNumberModel(0, 0, 59, 1));
							actualizarHoraFin();
						}

						if (campoElegido) {
			                actualizaListaHorariosMixta();
			            } else {
			                actualizaListaHorariosFecha();
			            }
					}
				}
			});

			dcFechaInicio.setDateFormatString("dd/MM/yyyy");
			dcFechaInicio.setMinSelectableDate(new java.util.Date());
		}
		return dcFechaInicio;
	}


	private void actualizaListaHorariosCampo() {
		String datosInstalacion = getCbInstalaciones().getSelectedItem().toString().split("[\\[\\]]")[1];
		DefaultTableModel model = new DefaultTableModel();
		String[] columnas = new String[] { "Hora inicio", "Hora final", "Dia", "Equipo", "Instalacion" };
		for (String col : columnas) {
			model.addColumn(col);
		}
		List<String[]> horarios = service.getHorariosInstalacionesCampo(datosInstalacion);
		for (String[] horario : horarios) {
			model.addRow(horario);
		}
		getTableHorariosRegistrados().setModel(model);
	}

	private void actualizaListaHorariosFecha() {
		Date selectedDate = dcFechaInicio.getDate();
		
		if (selectedDate != null) {
			String datosDelDia = obtenerDatosDelDia(selectedDate);

			DefaultTableModel model = new DefaultTableModel();
			String[] columnas = new String[] { "Hora inicio", "Hora final", "Dia", "Equipo", "Instalacion" };
			for (String col : columnas) {
				model.addColumn(col);
			}
			List<String[]> horarios = service.getHorariosInstalacionesFecha(datosDelDia);
			for (String[] horario : horarios) {
				model.addRow(horario);
			}
			getTableHorariosRegistrados().setModel(model);
		}
	}

	private void actualizaListaHorariosMixta() {
		Date selectedDate = dcFechaInicio.getDate();
		if (selectedDate != null) {
			String datosDelDia = obtenerDatosDelDia(selectedDate);
			String datosInstalacion = getCbInstalaciones().getSelectedItem().toString().split("[\\[\\]]")[1];
			DefaultTableModel model = new DefaultTableModel();
			String[] columnas = new String[] { "Hora inicio", "Hora final", "Dia", "Equipo", "Instalacion" };
			for (String col : columnas) {
				model.addColumn(col);
			}
			List<String[]> horarios = service.getHorariosInstalacionesMixta(datosDelDia, datosInstalacion);
			for (String[] horario : horarios) {
				model.addRow(horario);
			}
			getTableHorariosRegistrados().setModel(model);
		}
	}

	private String obtenerDatosDelDia(Date fecha) {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		return sdf.format(fecha);
	}

	private JLabel getLblSelecionarDiaReserva() {
		if (lblSelecionarDiaReserva == null) {
			lblSelecionarDiaReserva = new JLabel("Seleciona el dia de la reserva:");
			lblSelecionarDiaReserva.setLabelFor(getDcFechaInicio());
		}
		return lblSelecionarDiaReserva;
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
			spHoraIni.setBackground(Color.WHITE);
			spHoraIni.setModel(new SpinnerNumberModel(8, 8, 21, 1));
			JSpinner.DefaultEditor editor = (JSpinner.DefaultEditor) spHoraIni.getEditor();
            editor.getTextField().setEditable(false);
            spHoraIni.setEditor(editor);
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
			spMinIni.setBackground(Color.WHITE);
			spMinIni.setModel(new SpinnerNumberModel(0, 0, 59, 1));
			JSpinner.DefaultEditor editor = (JSpinner.DefaultEditor) spMinIni.getEditor();
            editor.getTextField().setEditable(false);
            spMinIni.setEditor(editor);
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
			spHoraFin.setBackground(Color.WHITE);
			spHoraFin.setModel(new SpinnerNumberModel(9, 9, 21, 1));
			JSpinner.DefaultEditor editor = (JSpinner.DefaultEditor) spHoraFin.getEditor();
            editor.getTextField().setEditable(false);
            spHoraFin.setEditor(editor);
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
			spMinFin.setBackground(Color.WHITE);
			spMinFin.setModel(new SpinnerNumberModel(0, 0, 59, 1));	
			JSpinner.DefaultEditor editor = (JSpinner.DefaultEditor) spMinFin.getEditor();
            editor.getTextField().setEditable(false);
            spMinFin.setEditor(editor);
		}
		return spMinFin;
	}

	private JButton getBtnAnadirReserva() {
		if (btnAnadirReserva == null) {
			btnAnadirReserva = new JButton("Añadir Reserva");
			btnAnadirReserva.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					if (comprobarFinalizacion()) {
						finalizarReserva();
					}
				}
			});
		}
		return btnAnadirReserva;
	}

	private JLabel getLblSeleccionarInstalacion() {
		if (lblSeleccionarInstalacion == null) {
			lblSeleccionarInstalacion = new JLabel("Seleccionar Instalacion:");
		}
		return lblSeleccionarInstalacion;
	}

	private JComboBox<String> getCbInstalaciones() {
		if (cbInstalaciones == null) {
			cbInstalaciones = new JComboBox<>();
			cbInstalaciones.setBackground(Color.WHITE);
			cbInstalaciones.addActionListener(e -> {
				this.campoElegido = true;
				if (getDcFechaInicio().getDate() == null) {
					actualizaListaHorariosCampo();
				} else {
					actualizaListaHorariosMixta();
				}
			});
		}
		return cbInstalaciones;
	}

	private JTextField getTxtNombreReservante() {
		if (txtNombreReservante == null) {
			txtNombreReservante = new JTextField();
			txtNombreReservante.setColumns(10);
		}
		return txtNombreReservante;
	}

	private JLabel getLblNombreReservante() {
		if (lblNombreReservante == null) {
			lblNombreReservante = new JLabel("Nombre del usuario: ");
			lblNombreReservante.setLabelFor(getTxtNombreReservante());
		}
		return lblNombreReservante;
	}

	private JTextField getTxtTarjeta() {
		if (txtTarjeta == null) {
			txtTarjeta = new JTextField();
			txtTarjeta.setColumns(10);
		}
		return txtTarjeta;
	}

	private JLabel getLblTarjeta() {
		if (lblTarjeta == null) {
			lblTarjeta = new JLabel("Numero de tarjeta:");
			lblTarjeta.setLabelFor(getTxtTarjeta());
		}
		return lblTarjeta;
	}

	private JLabel getLblImporte() {
		if (lblImporte == null) {
			lblImporte = new JLabel("Importe a pagar:");
		}
		return lblImporte;
	}

	private JTextField getTxtImporte() {
		if (txtImporte == null) {
			txtImporte = new JTextField();
			txtImporte.setFocusable(false);
			txtImporte.setFocusTraversalKeysEnabled(false);
			txtImporte.setBackground(Color.WHITE);
			txtImporte.setEditable(false);
			txtImporte.setColumns(10);
		}
		return txtImporte;
	}

	private JLabel getLblDatosDiaReserva() {
		if (lblDatosDiaReserva == null) {
			lblDatosDiaReserva = new JLabel("Dia de la reserva:");
			lblDatosDiaReserva.setFont(new Font("Arial Black", Font.BOLD, 12));
		}
		return lblDatosDiaReserva;
	}

	private JLabel getLblDatosReservante() {
		if (lblDatosReservante == null) {
			lblDatosReservante = new JLabel("Datos del usuario:");
			lblDatosReservante.setFont(new Font("Arial Black", Font.BOLD, 12));
		}
		return lblDatosReservante;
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
}
