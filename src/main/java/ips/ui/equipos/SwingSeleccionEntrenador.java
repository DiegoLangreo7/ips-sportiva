package ips.ui.equipos;


import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import ips.service.EmpleadosService;
import ips.ui.horarios.SwingCreacionFranjas;

import java.awt.Dialog.ModalExclusionType;
import java.util.List;
import java.awt.BorderLayout;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.GridLayout;
import javax.swing.JTextField;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class SwingSeleccionEntrenador extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblSeleccioneEnt;
	private JPanel panel;
	private JButton btnCerrar;
	private JButton btnConfirmar;
	private JPanel panel_1;
	private JPanel panel_2;
	private JLabel lblSeleccionado;
	private JTextField tfEntrenador;
	private JScrollPane scrollPane;
	private JTable table;
	EmpleadosService serviceManager;
	SwingCreacionFranjas swingCreacionFranjas;
	
	private boolean seleccionado = false;
	



	/**
	 * Create the frame.
	 * @param swingCreacionFranjas 
	 */
	public SwingSeleccionEntrenador(EmpleadosService serviceManager, SwingCreacionFranjas swingCreacionFranjas) {
		this.serviceManager = serviceManager;
		this.swingCreacionFranjas = swingCreacionFranjas;
		setTitle("Seleccion de Entrenador");
		setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 797, 440);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		contentPane.add(getLblSeleccioneEnt(), BorderLayout.NORTH);
		contentPane.add(getPanel(), BorderLayout.SOUTH);
		contentPane.add(getPanel_1(), BorderLayout.CENTER);
		
		cargarEntrenadores();
		repaint();
	}

	

	private JLabel getLblSeleccioneEnt() {
		if (lblSeleccioneEnt == null) {
			lblSeleccioneEnt = new JLabel("Seleccione entrenador:");
			lblSeleccioneEnt.setFont(new Font("Tahoma", Font.PLAIN, 39));
			lblSeleccioneEnt.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return lblSeleccioneEnt;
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
				public void actionPerformed(ActionEvent e) {
					updateSelectedEntrenador(null,null,null);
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
				public void actionPerformed(ActionEvent e) {
					if(seleccionado) {
						swingCreacionFranjas.updateTextoEntrenador();
						swingCreacionFranjas.cargarJugadores(serviceManager.getEntrenadorSeleccionadoDni());
						swingCreacionFranjas.repaint();
						swingCreacionFranjas.revalidate();
						dispose();
					}else {
						JOptionPane.showMessageDialog(null,"Debe seleccionar un entrenador para confirmar.","Error", JOptionPane.ERROR_MESSAGE);
					}
					
				}
			});
			btnConfirmar.setFont(new Font("Tahoma", Font.PLAIN, 25));
		}
		return btnConfirmar;
	}
	private JPanel getPanel_1() {
		if (panel_1 == null) {
			panel_1 = new JPanel();
			panel_1.setLayout(new BorderLayout(0, 0));
			panel_1.add(getPanel_2(), BorderLayout.SOUTH);
			panel_1.add(getScrollPane(), BorderLayout.CENTER);
		}
		return panel_1;
	}
	private JPanel getPanel_2() {
		if (panel_2 == null) {
			panel_2 = new JPanel();
			panel_2.setLayout(new GridLayout(0, 2, 0, 0));
			panel_2.add(getLblSeleccionado());
			panel_2.add(getTfEntrenador());
		}
		return panel_2;
	}
	private JLabel getLblSeleccionado() {
		if (lblSeleccionado == null) {
			lblSeleccionado = new JLabel("Entrenador:");
			lblSeleccionado.setHorizontalAlignment(SwingConstants.CENTER);
			lblSeleccionado.setFont(new Font("Tahoma", Font.PLAIN, 22));
		}
		return lblSeleccionado;
	}
	private JTextField getTfEntrenador() {
		if (tfEntrenador == null) {
			tfEntrenador = new JTextField();
			tfEntrenador.setEditable(false);
			tfEntrenador.setHorizontalAlignment(SwingConstants.CENTER);
			tfEntrenador.setColumns(10);
		}
		return tfEntrenador;
	}
	private JScrollPane getScrollPane() {
		if (scrollPane == null) {
			scrollPane = new JScrollPane();
			scrollPane.setViewportView(getTable());
			}
		return scrollPane;
	}


	private void cargarEntrenadores() {
		DefaultTableModel model = new DefaultTableModel();
		String[] columnas = new String[] { "DNI", "Nombre", "Apellido"};
		for (String col : columnas) {
			model.addColumn(col);
		}
		List<String[]> entrenadores = serviceManager.getEntrenadores();
		for (String[] entrenador : entrenadores) 
			model.addRow(entrenador);
		getTable().setModel(model);
	}
	
	private JTable getTable() {
		if (table == null) {
			table = new JTable();
			table.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseClicked(MouseEvent e) {
					int selectedRow = table.getSelectedRow();
					updateSelectedEntrenador((String)table.getValueAt(selectedRow, 0), (String)table.getValueAt(selectedRow, 1), (String)table.getValueAt(selectedRow, 2));
				}
			});
		}
		return table;
	}
	
	private void updateSelectedEntrenador(String dni,String nombre, String apellido) {
		seleccionado = true;
		serviceManager.setSelectedTrainer(dni,nombre,apellido);
		getTfEntrenador().setText(nombre + " " + apellido + " - DNI: " + dni);
	}
}
