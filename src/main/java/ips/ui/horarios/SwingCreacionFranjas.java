package ips.ui.horarios;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ScrollPaneConstants;
import javax.swing.SpinnerDateModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.table.DefaultTableModel;

import com.toedter.calendar.JCalendar;

import ips.service.EmpleadosService;
import ips.ui.equipos.SwingSeleccionEntrenador;
import ips.ui.sesion.SwingVentanaAministrador;

public class SwingCreacionFranjas extends JFrame {
	
	private static final long serialVersionUID = 1L;

	private EmpleadosService serviceManager;
	
	private JPanel contentPane;
	private JPanel panel;
	private JButton btnCerrar;
	private JButton btnConfirmar;
	private JLabel lblTitulo;
	private JPanel panel_1;
	private JLabel lblHoraInicio;
	private JLabel lblDia;
	private JLabel lblHoraFin;
	private JCalendar calendario;
	private JSpinner spinnerInicio;
	private JSpinner spinnerFinal;

	private SpinnerListener spinnerListener =  new SpinnerListener();
	private JPanel panel_2;
	private JLabel lblEntrenador;
	private JTextField textField;
	private JButton btnSeleccionEntrenador;
	private JScrollPane scrollPaneJugadores;

	private JTable table;
	private JPanel panel_3;
	private JLabel lblNewLabel;
	private JLabel lblJugador;

	

	/**
	 * Create the frame.
	 * @param serviceManager 
	 */
	public SwingCreacionFranjas(EmpleadosService serviceManager) {
		this.serviceManager = serviceManager;
		setIconImage(
				Toolkit.getDefaultToolkit().getImage(SwingVentanaAministrador.class.getResource("/ips/img/logo.png")));
		setTitle("Innovazione Progretti Sportiva España : Creacion de franjas");
		
		setBounds(100, 100, 972, 681);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JPanel panelEntrenador = new JPanel();
		contentPane.add(panelEntrenador, BorderLayout.CENTER);
		panelEntrenador.setLayout(new BorderLayout(0, 0));
		panelEntrenador.add(getPanel_2(), BorderLayout.NORTH);
		panelEntrenador.add(getPanel_3(), BorderLayout.SOUTH);
		panelEntrenador.add(getScrollPaneJugadores_1());
		contentPane.add(getPanel(), BorderLayout.SOUTH);
		contentPane.add(getLblTitulo(), BorderLayout.NORTH);
		contentPane.add(getPanel_1(), BorderLayout.EAST);
		getSpinnerInicio();
		getSpinnerFinal();
	}

	private JPanel getPanel() {
		if (panel == null) {
			panel = new JPanel();
			panel.setLayout(new GridLayout(0, 2, 0, 0));
			panel.add(getBtnCerrar());
			panel.add(getBtnConfirmar());
		}
		return panel;
	}
	private JButton getBtnCerrar() {
		if (btnCerrar == null) {
			btnCerrar = new JButton("Cancelar");
			btnCerrar.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					dispose();
				}
			});
			btnCerrar.setFont(new Font("Tahoma", Font.PLAIN, 25));
		}
		return btnCerrar;
	}
	private JButton getBtnConfirmar() {
		if (btnConfirmar == null) {
			btnConfirmar = new JButton("Confirmar");
			btnConfirmar.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					intentoDeAgregarFranja();
				}

			});
			btnConfirmar.setFont(new Font("Tahoma", Font.PLAIN, 25));
		}
		return btnConfirmar;
	}
	

	private void intentoDeAgregarFranja() {
		if(checkData(getCalendario().getDate(),(Date)getSpinnerInicio().getValue(),(Date)getSpinnerInicio().getValue())) {
			agregarFranja();
			JOptionPane.showMessageDialog(this, "Se ha creado la franja para entrevistas.", "Operacion correcta", JOptionPane.PLAIN_MESSAGE);
			dispose();
		}else {
			JOptionPane.showMessageDialog(this, serviceManager.getCurrentErrorFranjas(), "Error", JOptionPane.ERROR_MESSAGE);
		}
		
		
	}

	private void agregarFranja() {
		serviceManager.agregarFranjaEntrevistas(getCalendario().getDate(),(Date)getSpinnerInicio().getValue(),(Date)getSpinnerFinal().getValue());
		
	}

	private boolean checkData(Date dia, Date horaInicio, Date horaFinal) {
		return serviceManager.checkDataFranjas(dia,horaInicio,horaFinal);
	}

	public void updateTextoEntrenador() {
		getTextField().setText(serviceManager.getEntrenadorSeleccionado());
		
		
	}
	private JLabel getLblTitulo() {
		if (lblTitulo == null) {
			lblTitulo = new JLabel("Creacion Franjas");
			lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
			lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 18));
		}
		return lblTitulo;
	}
	private JPanel getPanel_1() {
	    if (panel_1 == null) {
	        panel_1 = new JPanel();
	        GridBagLayout gbl_panel_1 = new GridBagLayout();
	        gbl_panel_1.columnWidths = new int[]{100, 200}; // Definimos anchos para columnas
	        gbl_panel_1.rowHeights = new int[]{30, 200, 30, 30, 30}; // Alturas para filas
	        gbl_panel_1.columnWeights = new double[]{0.1, 1.0}; // Ajuste de tamaño de columnas
	        gbl_panel_1.rowWeights = new double[]{0.0, 1.0, 0.0, 0.0, 0.0}; // Ajuste de tamaño de filas
	        panel_1.setLayout(gbl_panel_1);

	        // Etiqueta "Seleccione el día"
	        GridBagConstraints gbc_lblDia = new GridBagConstraints();
	        gbc_lblDia.anchor = GridBagConstraints.WEST;
	        gbc_lblDia.gridx = 0;
	        gbc_lblDia.gridy = 0;
	        gbc_lblDia.insets = new java.awt.Insets(10, 10, 10, 10);
	        panel_1.add(getLblDia(), gbc_lblDia);

	        // Calendario
	        GridBagConstraints gbc_calendario = new GridBagConstraints();
	        gbc_calendario.fill = GridBagConstraints.HORIZONTAL;
	        gbc_calendario.gridx = 1;
	        gbc_calendario.gridy = 0;
	        gbc_calendario.insets = new java.awt.Insets(10, 10, 10, 10);
	        panel_1.add(getCalendario(), gbc_calendario);

	        // Etiqueta "Hora Inicio"
	        GridBagConstraints gbc_lblHoraInicio = new GridBagConstraints();
	        gbc_lblHoraInicio.anchor = GridBagConstraints.WEST;
	        gbc_lblHoraInicio.gridx = 0;
	        gbc_lblHoraInicio.gridy = 2;
	        gbc_lblHoraInicio.insets = new java.awt.Insets(10, 10, 10, 10);
	        panel_1.add(getLblHoraInicio(), gbc_lblHoraInicio);

	        // Spinner de Hora Inicio
	        GridBagConstraints gbc_spinnerInicio = new GridBagConstraints();
	        gbc_spinnerInicio.fill = GridBagConstraints.HORIZONTAL;
	        gbc_spinnerInicio.gridx = 1;
	        gbc_spinnerInicio.gridy = 2;
	        gbc_spinnerInicio.insets = new java.awt.Insets(10, 10, 10, 10);
	        panel_1.add(getSpinnerInicio(), gbc_spinnerInicio);

	        // Etiqueta "Hora Fin"
	        GridBagConstraints gbc_lblHoraFin = new GridBagConstraints();
	        gbc_lblHoraFin.anchor = GridBagConstraints.WEST;
	        gbc_lblHoraFin.gridx = 0;
	        gbc_lblHoraFin.gridy = 3;
	        gbc_lblHoraFin.insets = new java.awt.Insets(10, 10, 10, 10);
	        panel_1.add(getLblHoraFin(), gbc_lblHoraFin);

	        // Spinner de Hora Fin
	        GridBagConstraints gbc_spinnerFinal = new GridBagConstraints();
	        gbc_spinnerFinal.fill = GridBagConstraints.HORIZONTAL;
	        gbc_spinnerFinal.gridx = 1;
	        gbc_spinnerFinal.gridy = 3;
	        gbc_spinnerFinal.insets = new java.awt.Insets(10, 10, 10, 10);
	        panel_1.add(getSpinnerFinal(), gbc_spinnerFinal);
	    }
	    return panel_1;
	}
	private JLabel getLblHoraInicio() {
		if (lblHoraInicio == null) {
			lblHoraInicio = new JLabel("Hora Inicio: ");
			lblHoraInicio.setFont(new Font("Tahoma", Font.PLAIN, 15));
			lblHoraInicio.setVerticalAlignment(SwingConstants.BOTTOM);
			lblHoraInicio.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return lblHoraInicio;
	}
	private JLabel getLblDia() {
		if (lblDia == null) {
			lblDia = new JLabel("Seleccione el dia de la franja: ");
			lblDia.setFont(new Font("Tahoma", Font.PLAIN, 15));
			lblDia.setVerticalAlignment(SwingConstants.BOTTOM);
			lblDia.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return lblDia;
	}
	private JLabel getLblHoraFin() {
		if (lblHoraFin == null) {
			lblHoraFin = new JLabel("Hora Final: ");
			lblHoraFin.setFont(new Font("Tahoma", Font.PLAIN, 15));
			lblHoraFin.setVerticalAlignment(SwingConstants.BOTTOM);
			lblHoraFin.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return lblHoraFin;
	}
	
	private JCalendar getCalendario() {
		if (calendario == null) {
			calendario = new JCalendar();
		}
		return calendario;
	}
	private JSpinner getSpinnerInicio() {
		if (spinnerInicio == null) {
			SpinnerDateModel timeModel = new SpinnerDateModel();
	        timeModel.setCalendarField(Calendar.MINUTE); 
	        timeModel.setValue(new Date());
			spinnerInicio = new JSpinner(timeModel);
			spinnerInicio.addChangeListener(spinnerListener);
			JSpinner.DefaultEditor editor = (JSpinner.DefaultEditor) spinnerInicio.getEditor();
            editor.getTextField().setEditable(false);
			JSpinner.DateEditor timeEditor = new JSpinner.DateEditor(spinnerInicio, "HH:mm");
	        spinnerInicio.setEditor(timeEditor);
	        spinnerInicio.setValue(new Date());
			
		}
		return spinnerInicio;
	}
	private JSpinner getSpinnerFinal() {
		if (spinnerFinal == null) {
			SpinnerDateModel timeModel = new SpinnerDateModel();
	        timeModel.setCalendarField(Calendar.MINUTE); 
	        timeModel.setValue(new Date());
			spinnerFinal = new JSpinner(timeModel);
			spinnerFinal.addChangeListener(spinnerListener);
			JSpinner.DefaultEditor editor = (JSpinner.DefaultEditor) spinnerFinal.getEditor();
            editor.getTextField().setEditable(false);
			JSpinner.DateEditor timeEditor = new JSpinner.DateEditor(spinnerFinal, "HH:mm");
	        spinnerFinal.setEditor(timeEditor);
	        spinnerFinal.setValue(new Date());
			
		}
		return spinnerFinal;
	}
	
	private class SpinnerListener implements ChangeListener{

		@Override
		public void stateChanged(ChangeEvent e) {
			validarHoras();
		}
		
	}
	
	private void validarHoras() {
		getSpinnerInicio();
		getSpinnerFinal();
		Date horaInicio = (Date) spinnerInicio.getValue();
		Date horaFinal = (Date) spinnerFinal.getValue();
		if (horaFinal.before(horaInicio)) {
			JOptionPane.showMessageDialog(this, "La hora final no puede ser antes que la hora inicial.");
	 	    spinnerFinal.setValue(horaInicio);  
	 	}
	    
	   
	}
	
	public void cargarJugadores(String entrenadorDNI) {
			DefaultTableModel model = new DefaultTableModel();
			String[] columnas = new String[] { "DNI", "Nombre", "Apellido", "Fecha Nacimiento", "Salario" };
			for (String col : columnas) {
				model.addColumn(col);
			}
			List<String[]> jugadores = serviceManager.getJugadoresDeEntrenador(entrenadorDNI);
			if (jugadores.isEmpty()) {
				JOptionPane.showMessageDialog(this, "No se encontraron jugadores para el entrenador seleccionado.");
			} else {
			for (String[] jugador : jugadores) {
				model.addRow(jugador);
			}
				getTable().setModel(model);
			}
		}
	private JPanel getPanel_2() {
		if (panel_2 == null) {
			panel_2 = new JPanel();
			panel_2.setLayout(new GridLayout(0, 3, 0, 0));
			panel_2.add(getLblEntrenador_1());
			panel_2.add(getTextField());
			panel_2.add(getBtnSeleccionEntrenador_1());
		}
		return panel_2;
	}
	private JLabel getLblEntrenador_1() {
		if (lblEntrenador == null) {
			lblEntrenador = new JLabel("Entrenador Seleccionado:");
			lblEntrenador.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return lblEntrenador;
	}
	private JTextField getTextField() {
		if (textField == null) {
			textField = new JTextField();
			textField.setEditable(false);
			textField.setColumns(10);
		}
		return textField;
	}
	private JButton getBtnSeleccionEntrenador_1() {
		if (btnSeleccionEntrenador == null) {
			btnSeleccionEntrenador = new JButton("Selecciona Entrenador");
			btnSeleccionEntrenador.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					creaVentanaSeleccionEntrenador();
				}
			});
		}
		return btnSeleccionEntrenador;
	}
	
	private void creaVentanaSeleccionEntrenador() {
		SwingSeleccionEntrenador sw = new SwingSeleccionEntrenador(serviceManager,this);
		sw.setVisible(true);
		
	}
	
	private JScrollPane getScrollPaneJugadores_1() {
		if (scrollPaneJugadores == null) {
			scrollPaneJugadores = new JScrollPane();
			scrollPaneJugadores.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
			scrollPaneJugadores.setViewportView(getTable());
		}
		return scrollPaneJugadores;
	}
	
	private JTable getTable() {
		if (table == null) {
			table = new JTable();
			table.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseClicked(MouseEvent e) {
					int selectedRow = table.getSelectedRow();
					updateSelectedJugador((String)table.getValueAt(selectedRow, 0), (String)table.getValueAt(selectedRow, 1), (String)table.getValueAt(selectedRow, 2));
				}
			});
		}
		return table;
	}
	
	private void updateSelectedJugador(String dni,String nombre, String apellido) {
		serviceManager.setSelectedPlayer(dni);
		getLblJugador().setText(nombre + " " + apellido + " - DNI: " + dni);
		
	}
	private JPanel getPanel_3() {
		if (panel_3 == null) {
			panel_3 = new JPanel();
			panel_3.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
			panel_3.add(getLblNewLabel());
			panel_3.add(getLblJugador());
		}
		return panel_3;
	}
	private JLabel getLblNewLabel() {
		if (lblNewLabel == null) {
			lblNewLabel = new JLabel("Jugador Seleccionado: ");
		}
		return lblNewLabel;
	}
	private JLabel getLblJugador() {
		if (lblJugador == null) {
			lblJugador = new JLabel("-");
		}
		return lblJugador;
	}
}
