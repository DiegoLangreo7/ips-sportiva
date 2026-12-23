package ips.ui.horarios;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ScrollPaneConstants;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import ips.service.EmpleadosService;
import ips.ui.sesion.SwingVentanaAministrador;

public class SwingAsignaFranjas extends JFrame {
	
	private static final long serialVersionUID = 1L;

	private EmpleadosService serviceManager;
	
	private JPanel contentPane;
	private JPanel panel;
	private JButton btnCerrar;
	private JButton btnConfirmar;
	private JLabel lblTitulo;

	private JScrollPane scrollPaneJugadores;

	private JTable table;
	private JPanel panel_3;
	private JLabel lblNewLabel;
	private JLabel lblJugador;
	private JLabel labelMedioCom;
	private JTextField textField;

	

	/**
	 * Create the frame.
	 * @param serviceManager 
	 */
	public SwingAsignaFranjas(EmpleadosService serviceManager) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.serviceManager = serviceManager;
		setIconImage(
				Toolkit.getDefaultToolkit().getImage(SwingVentanaAministrador.class.getResource("/ips/img/logo.png")));
		setTitle("Innovazione Progretti Sportiva España : Asignacion de franjas");
		setBounds(100, 100, 972, 681);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JPanel panelEntrenador = new JPanel();
		contentPane.add(panelEntrenador, BorderLayout.CENTER);
		panelEntrenador.setLayout(new BorderLayout(0, 0));
		panelEntrenador.add(getScrollPaneJugadores_1(), BorderLayout.NORTH);
		panelEntrenador.add(getPanel_3_1(), BorderLayout.CENTER);
		contentPane.add(getPanel(), BorderLayout.SOUTH);
		contentPane.add(getLblTitulo(), BorderLayout.NORTH);
		
		cargarEntrevistas();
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
					seleccionarFranja();
				}

			});
			btnConfirmar.setFont(new Font("Tahoma", Font.PLAIN, 25));
		}
		return btnConfirmar;
	}

	private void seleccionarFranja() {
		if(!getTextField_1().getText().isEmpty()) {
			serviceManager.actualizaEntrevistaAsignada(getTextField_1().getText());
			JOptionPane.showMessageDialog(this, "Entrevista asignada", "Operación correcta", JOptionPane.PLAIN_MESSAGE);
			dispose();
		}else {
			JOptionPane.showMessageDialog(this, "Medio de comunicacion vacio", "Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	
	private JLabel getLblTitulo() {
		if (lblTitulo == null) {
			lblTitulo = new JLabel("Asignacion de franjas");
			lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
			lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 18));
		}
		return lblTitulo;
	}

	
	void cargarEntrevistas() {
			DefaultTableModel model = new DefaultTableModel();
			String[] columnas = new String[] { "DNI", "Nombre", "Apellido", "Fecha", "Hora inicio","Hora fin" };
			for (String col : columnas) {
				model.addColumn(col);
			}
			List<String[]> entrevistas = serviceManager.getEntrevistasNoAsignadas();
			if (entrevistas.isEmpty()) {
				JOptionPane.showMessageDialog(this, "No se encontraron entrevistas sin asignar.");
			} else {
			for (String[] entrevista : entrevistas) {
				model.addRow(entrevista);
			}
				getTable().setModel(model);
			}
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
					updateSelectedJugador((String)table.getValueAt(selectedRow, 0), (String)table.getValueAt(selectedRow, 1), (String)table.getValueAt(selectedRow, 2),(String)table.getValueAt(selectedRow, 3),(String)table.getValueAt(selectedRow, 4),(String)table.getValueAt(selectedRow, 5));
					serviceManager.setEntrevistaCurrent((String)table.getValueAt(selectedRow, 0),(String)table.getValueAt(selectedRow, 3));
				}
			});
		}
		return table;
	}
	
	private void updateSelectedJugador(String dni,String nombre, String apellido,String fecha,String hora_i,String hora_f) {
		serviceManager.setSelectedPlayer(dni);
		getLblJugador_1().setText(nombre + " " + apellido + " - DNI: " + dni + ". Fecha: " + fecha + ". Horario: " + hora_i + "-" + hora_f);
		
	}
	private JPanel getPanel_3_1() {
		if (panel_3 == null) {
			panel_3 = new JPanel();
			panel_3.setLayout(new GridLayout(0, 2, 0, 0));
			panel_3.add(getLblNewLabel_1());
			panel_3.add(getLblJugador_1());
			panel_3.add(getLabelMedioCom());
			panel_3.add(getTextField_1());
		}
		return panel_3;
	}
	private JLabel getLblNewLabel_1() {
		if (lblNewLabel == null) {
			lblNewLabel = new JLabel("Jugador Seleccionado: ");
			lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return lblNewLabel;
	}
	private JLabel getLblJugador_1() {
		if (lblJugador == null) {
			lblJugador = new JLabel("-");
			lblJugador.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return lblJugador;
	}
	private JLabel getLabelMedioCom() {
		if (labelMedioCom == null) {
			labelMedioCom = new JLabel("Nombre del medio de comunicacion al que se le asigna: ");
			labelMedioCom.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return labelMedioCom;
	}
	private JTextField getTextField_1() {
		if (textField == null) {
			textField = new JTextField();
			textField.setColumns(10);
		}
		return textField;
	}
}
