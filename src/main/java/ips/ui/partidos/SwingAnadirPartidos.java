
package ips.ui.partidos;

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
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import com.toedter.calendar.JDateChooser;

import ips.service.CredencialesService;
import ips.service.EmpleadosService;
import ips.ui.sesion.SwingVentanaAministrador;
import net.miginfocom.swing.MigLayout;

public class SwingAnadirPartidos extends JDialog {

	/**
	 * 
	 */
	private EmpleadosService service;
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private CardLayout layout;
	private JPanel panelPrincipal;
	private JPanel panelDatos;
	private JDateChooser dcFechaInicio;
	private JLabel lblSelecionarDiaPartido;
	private JPanel panelHoraInicioSpinner;
	private JSpinner spHoraIni;
	private JLabel lb1;
	private JSpinner spMinIni;
	private JLabel lblHoraInicio;
	private JLabel lblHoraFinal;
	private JPanel panelHoraFinSpinner;
	private JSpinner spHoraFin;
	private JLabel lb1_1;
	private JSpinner spMinFin;
	private JPanel panelEquipos;
	private JScrollPane panelTablaEquipos;
	private JTable tableEquipos;
	private JPanel panelEquipoElegido;
	private JLabel lblEquipoElegido;
	private JTextField txtEquipoElegido;
	private JLabel lblEquiposDisponibles;
	private JLabel lblNombreVisitante;
	private JTextField txtNombreVisitante;
	private JPanel panelDatosYBotones;
	private JLabel lblDatosPartido;
	private JPanel panelBotones;
	private JButton btnContinuar;
	private JButton btnsalir;
	private JLabel lblPartidoImportante;
	private JPanel panelBotonesSINO;
	private JRadioButton rbEsImportanteSi;
	private JRadioButton rbEsImportanteNo;
	private final ButtonGroup buttonGroup = new ButtonGroup();
	private JButton btImportarPartidos;
	private CredencialesService credenciales;

	/**
	 * Create the frame.
	 * 
	 * @param serviceManager
	 */
	public SwingAnadirPartidos(EmpleadosService serviceManager, CredencialesService cred) {
		this.credenciales = cred;
		this.service = serviceManager;
		setBounds(100, 100, 931, 350);
		setMinimumSize(new Dimension(900, 300));
		setIconImage(
				Toolkit.getDefaultToolkit().getImage(SwingVentanaAministrador.class.getResource("/ips/img/logo.png")));
		setTitle("Innovazione Progretti Sportiva España : Menu "+credenciales.getUsuarioActual().getUsername()+" : Añadir partidos");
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
		actualizarHoraFin();
		this.rellenaEquiposDisponibles();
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

	private void configurarSpinners() {
		spHoraIni.addChangeListener(e -> actualizarHoraFin());
		spMinIni.addChangeListener(e -> actualizarHoraFin());
	}

	private void actualizarHoraFin() {
	    int horaIni = (Integer) spHoraIni.getValue();
	    int minIni = (Integer) spMinIni.getValue();

	    int totalMinutos = 120;

	    int totalMin = minIni + totalMinutos;
	    int nuevaHoraFin = horaIni + totalMin / 60; 
	    int nuevosMinFin = totalMin % 60; 

	    if (nuevaHoraFin >= 24) {
	        nuevaHoraFin -= 24; 
	    }

	    getSpHoraFin().setModel(new SpinnerNumberModel(nuevaHoraFin, 0, 23, 1));
	    JSpinner.DefaultEditor editor1 = (JSpinner.DefaultEditor) getSpHoraFin().getEditor();
	    editor1.getTextField().setEditable(false);
	    getSpHoraFin().setEditor(editor1);

	    getSpMinFin().setModel(new SpinnerNumberModel(nuevosMinFin, 0, 59, 1));
	    JSpinner.DefaultEditor editor2 = (JSpinner.DefaultEditor) getSpMinFin().getEditor();
	    editor2.getTextField().setEditable(false);
	    getSpMinFin().setEditor(editor2);
	}


	private void finalizarPartido() {
		int id_equipo = Integer
				.parseInt(getTableEquipos().getValueAt(getTableEquipos().getSelectedRow(), 0).toString());
		String nombreEquipoVisitante = getTxtNombreVisitante().getText();
		String fechaEntrenamiento = obtenerDatosDelDia(dcFechaInicio.getDate());
		String horaInicio = String.format("%02d:%02d", getSpHoraIni().getValue(), getSpMinIni().getValue());
		String horaFinal = String.format("%02d:%02d", getSpHoraFin().getValue(), getSpMinFin().getValue());
		boolean importante = getRbEsImportanteSi().isSelected() ? true : false;
		boolean result = this.service.registrarPartido(id_equipo, nombreEquipoVisitante, fechaEntrenamiento, horaInicio,
				horaFinal, importante);
		if (result) {
			JOptionPane.showMessageDialog(contentPane, "¡El partido se ha registrado con exito!", "Aviso",
					JOptionPane.INFORMATION_MESSAGE);
			this.dispose();
		} else {
			JOptionPane.showMessageDialog(contentPane, "No se ha podido registrar el partido", "Error",
					JOptionPane.ERROR_MESSAGE);
		}

	}

	/**
	 * Comprueba si hay un equipo y una instalacion seleccionada para formalizar el
	 * entrenamiento.
	 */
	private void comprobarBotonContinuar() {
		if (getTableEquipos().getSelectedRow() != -1 && !getTxtNombreVisitante().getText().isEmpty()
				&& getDcFechaInicio().getDate() != null) {
			getBtnContinuar().setEnabled(true);
		} else {
			getBtnContinuar().setEnabled(false);
		}
	}

	//////////////////////////////////////////////////////////////////////////////

	private JPanel getPanelPrincipal() {
		if (panelPrincipal == null) {
			panelPrincipal = new JPanel();
			panelPrincipal.setBackground(Color.WHITE);
			panelPrincipal.setLayout(new BorderLayout(0, 0));
			panelPrincipal.add(getPanelEquipos(), BorderLayout.WEST);
			panelPrincipal.add(getPanelDatosYBotones(), BorderLayout.EAST);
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
			panelDatos.setLayout(new MigLayout("", "[grow][grow][grow][grow]",
					"[][][grow][][grow][grow][][][][][][][grow][grow][][][][][][][][][][][][]"));
			panelDatos.add(getLblSelecionarDiaPartido(), "cell 1 0,grow");
			panelDatos.add(getDcFechaInicio(), "cell 1 1,grow");
			panelDatos.add(getLblHoraInicio(), "cell 1 2,grow");
			panelDatos.add(getPanelHoraInicioSpinner(), "cell 1 3,growx,aligny center");
			panelDatos.add(getLblHoraFinal(), "cell 1 4,grow");
			panelDatos.add(getPanelHoraFinSpinner(), "cell 1 5,growx,aligny center");
			panelDatos.add(getLblNombreVisitante(), "cell 1 6");
			panelDatos.add(getTxtNombreVisitante(), "cell 1 7,growx");
			panelDatos.add(getLblPartidoImportante(), "cell 1 8,grow");
			panelDatos.add(getPanelBotonesSINO(), "cell 1 9,grow");
		}
		return panelDatos;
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
							getSpHoraIni().setModel(new SpinnerNumberModel(8, 0, 23, 1));
							getSpMinIni().setModel(new SpinnerNumberModel(0, 0, 59, 1));
							actualizarHoraFin();
						}

						comprobarBotonContinuar();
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

	private JLabel getLblSelecionarDiaPartido() {
		if (lblSelecionarDiaPartido == null) {
			lblSelecionarDiaPartido = new JLabel("Seleccione el dia del partido:");
			lblSelecionarDiaPartido.setHorizontalAlignment(SwingConstants.CENTER);
			lblSelecionarDiaPartido.setLabelFor(getDcFechaInicio());
		}
		return lblSelecionarDiaPartido;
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
			spHoraIni.setModel(new SpinnerNumberModel(8, 0, 23, 1));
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
			spMinIni.setModel(new SpinnerNumberModel(0, 0, 59, 1));
			JSpinner.DefaultEditor editor = (JSpinner.DefaultEditor) spMinIni.getEditor();
			editor.getTextField().setEditable(false);
			spMinIni.setEditor(editor);
		}
		return spMinIni;
	}

	private JLabel getLblHoraInicio() {
		if (lblHoraInicio == null) {
			lblHoraInicio = new JLabel("Selecciona la hora de inicio del partido:");
			lblHoraInicio.setHorizontalAlignment(SwingConstants.CENTER);
			lblHoraInicio.setLabelFor(getPanelHoraInicioSpinner());
		}
		return lblHoraInicio;
	}

	private JLabel getLblHoraFinal() {
		if (lblHoraFinal == null) {
			lblHoraFinal = new JLabel("Hora final estimada del partido:");
			lblHoraFinal.setHorizontalAlignment(SwingConstants.CENTER);
			lblHoraFinal.setLabelFor(getPanelHoraFinSpinner());
		}
		return lblHoraFinal;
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
			spHoraFin.setEnabled(false);
			spHoraFin.setFocusable(false);
			spHoraFin.setModel(new SpinnerNumberModel(9, 0, 23, 1));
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
			spMinFin.setEnabled(false);
			spMinFin.setFocusable(false);
			spMinFin.setModel(new SpinnerNumberModel(0, 0, 59, 1));
			JSpinner.DefaultEditor editor = (JSpinner.DefaultEditor) spMinFin.getEditor();
			editor.getTextField().setEditable(false);
			spMinFin.setEditor(editor);
		}
		return spMinFin;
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

	private JLabel getLblEquiposDisponibles_1() {
		if (lblEquiposDisponibles == null) {
			lblEquiposDisponibles = new JLabel("Equipos locales disponibles:");
			lblEquiposDisponibles.setFont(new Font("Arial Black", Font.BOLD, 12));
			lblEquiposDisponibles.setBackground(Color.WHITE);
		}
		return lblEquiposDisponibles;
	}

	private JLabel getLblNombreVisitante() {
		if (lblNombreVisitante == null) {
			lblNombreVisitante = new JLabel("Introduzca el nombre del equipo rival:");
			lblNombreVisitante.setLabelFor(getTxtNombreVisitante());
			lblNombreVisitante.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return lblNombreVisitante;
	}

	private JTextField getTxtNombreVisitante() {
	    if (txtNombreVisitante == null) {
	        txtNombreVisitante = new JTextField();
	        txtNombreVisitante.getDocument().addDocumentListener(new DocumentListener() {
	            @Override
				public void insertUpdate(DocumentEvent e) {
	                comprobarBotonContinuar();
	            }
	            @Override
				public void removeUpdate(DocumentEvent e) {
	                comprobarBotonContinuar();
	            }
	            @Override
				public void changedUpdate(DocumentEvent e) {
	                comprobarBotonContinuar();
	            }
	        });
	        txtNombreVisitante.setHorizontalAlignment(SwingConstants.CENTER);
	        txtNombreVisitante.setColumns(10);
	    }
	    return txtNombreVisitante;
	}


	private JPanel getPanelDatosYBotones() {
		if (panelDatosYBotones == null) {
			panelDatosYBotones = new JPanel();
			panelDatosYBotones.setBackground(Color.WHITE);
			panelDatosYBotones.setLayout(new BorderLayout(0, 0));
			panelDatosYBotones.add(getPanelDatos(), BorderLayout.CENTER);
			panelDatosYBotones.add(getLblDiaEntramiento_1(), BorderLayout.NORTH);
			panelDatosYBotones.add(getPanelBotones(), BorderLayout.SOUTH);
		}
		return panelDatosYBotones;
	}

	private JLabel getLblDiaEntramiento_1() {
		if (lblDatosPartido == null) {
			lblDatosPartido = new JLabel("Datos del partido:");
			lblDatosPartido.setBackground(Color.WHITE);
			lblDatosPartido.setFont(new Font("Arial Black", Font.BOLD, 12));
		}
		return lblDatosPartido;
	}

	private JPanel getPanelBotones() {
		if (panelBotones == null) {
			panelBotones = new JPanel();
			panelBotones.setBackground(Color.WHITE);
			panelBotones.add(getBtnsalir());
			panelBotones.add(getBtnContinuar());
			panelBotones.add(getBtImportarPartidos());
		}
		return panelBotones;
	}

	private JButton getBtnContinuar() {
		if (btnContinuar == null) {
			btnContinuar = new JButton("Agregar partido");
			btnContinuar.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					finalizarPartido();
				}
			});
			btnContinuar.setEnabled(false);
		}
		return btnContinuar;
	}

	private JButton getBtnsalir() {
		if (btnsalir == null) {
			btnsalir = new JButton("Salir");
			btnsalir.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					dispose();
				}
			});
		}
		return btnsalir;
	}

	private JLabel getLblPartidoImportante() {
		if (lblPartidoImportante == null) {
			lblPartidoImportante = new JLabel("¿Es partido importante?");
			lblPartidoImportante.setLabelFor(getPanelBotonesSINO());
			lblPartidoImportante.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return lblPartidoImportante;
	}

	private JPanel getPanelBotonesSINO() {
		if (panelBotonesSINO == null) {
			panelBotonesSINO = new JPanel();
			panelBotonesSINO.setBackground(Color.WHITE);
			panelBotonesSINO.add(getRbEsImportanteSi());
			panelBotonesSINO.add(getRbEsImportanteNo());
		}
		return panelBotonesSINO;
	}

	private JRadioButton getRbEsImportanteSi() {
		if (rbEsImportanteSi == null) {
			rbEsImportanteSi = new JRadioButton("Si");
			rbEsImportanteSi.setSelected(true);
			rbEsImportanteSi.setBackground(Color.WHITE);
			buttonGroup.add(rbEsImportanteSi);
		}
		return rbEsImportanteSi;
	}

	private JRadioButton getRbEsImportanteNo() {
		if (rbEsImportanteNo == null) {
			rbEsImportanteNo = new JRadioButton("No");
			rbEsImportanteNo.setBackground(Color.WHITE);
			buttonGroup.add(rbEsImportanteNo);
		}
		return rbEsImportanteNo;
	}
	private JButton getBtImportarPartidos() {
		if (btImportarPartidos == null) {
			btImportarPartidos = new JButton("Importar");
			btImportarPartidos.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					importarPartidos();
				}
			});
		}
		return btImportarPartidos;
	}
	
	private void importarPartidos() {
		int value = JOptionPane.showConfirmDialog(contentPane, "¿Estás seguro de importar partidos desde un archivo externo?\nLos datos no añadidos se perderán");
		if(value==JOptionPane.OK_OPTION) {
			SwingImportarPartidos sw = new SwingImportarPartidos();
			sw.setVisible(true);
			dispose();
		}
	}
}
