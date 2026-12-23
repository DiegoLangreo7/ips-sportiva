

package ips.ui;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

import ips.service.EmpleadosService;
import ips.util.Util;

/**
 * Interfaz de usuario que permite ver los empleados existentes y modificarlos o eliminarlos
 * @author David
 *
 */

public class SwingEditarEmpleados extends JDialog {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private int id_empleado;
	
	private EmpleadosService service;
	private JPanel panelPrincipal;
	private JPanel contentPane;
	private JPanel panelEscoger;
	private JScrollPane scrollPane;
	private JTable table;
	private JPanel pnTitulos;
	private JLabel lbEmpleados;
	private JLabel lbDatos;
	private JLabel lbDni;
	private JTextField txDni;
	private JLabel lblNewLabel_1;
	private JLabel lbNombre;
	private JTextField textField_1;
	private JTextField txNombre;
	private JLabel lbApellidos;
	private JTextField txApellido;
	private JLabel lbTelefono;
	private JTextField txTelefono;
	private JLabel lbFecha;
	private JTextField txFecha;
	private JLabel lbSalario;
	private JTextField txSalario;
	private JButton btEliminar;
	private JButton btnActualizar;
	private JPanel panel;
	private JButton btSalir;
	
	
	/**
	 * Create the frame.
	 */
	public SwingEditarEmpleados(EmpleadosService service) {
		setIconImage(Toolkit.getDefaultToolkit().getImage(SwingEditarEmpleados.class.getResource("/ips/img/logoPqn.png")));
		setTitle("Innovazione Progretti Sportiva - Modificar Empleados");
		id_empleado=-1;
		this.service=service;
		setModal(true);
		setBounds(100, 100, 903, 509);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new CardLayout(0, 0));
		contentPane.add(getPanelPrincipal(), "name_1157348123259400");
		contentPane.add(getLblNewLabel_1(), "name_1157850622544400");
		contentPane.add(getTextField_1_1(), "name_1157877627727000");
		
		mostrarEmpleados();
	}
	
	private JPanel getPanelPrincipal() {
		if (panelPrincipal == null) {
			panelPrincipal = new JPanel();
			panelPrincipal.setBackground(Color.WHITE);
			panelPrincipal.setLayout(new BorderLayout(0, 0));
			panelPrincipal.add(getScrollPane(), BorderLayout.WEST);
			panelPrincipal.add(getPanelEscoger(), BorderLayout.CENTER);
			panelPrincipal.add(getPnTitulos(), BorderLayout.NORTH);
			panelPrincipal.add(getPanel(), BorderLayout.SOUTH);
		}
		return panelPrincipal;
	}
	
	private JPanel getPanelEscoger() {
		if (panelEscoger == null) {
			panelEscoger = new JPanel();
			panelEscoger.setBackground(Color.WHITE);
			panelEscoger.setLayout(new GridLayout(0, 2, 5, 20));
			panelEscoger.add(getLbDni());
			panelEscoger.add(getTxDni());
			panelEscoger.add(getLbNombre());
			panelEscoger.add(getTxNombre());
			panelEscoger.add(getLbApellidos());
			panelEscoger.add(getTxApellido());
			panelEscoger.add(getLbTelefono());
			panelEscoger.add(getTxTelefono());
			panelEscoger.add(getLbFecha());
			panelEscoger.add(getTxFecha());
			panelEscoger.add(getLbSalario());
			panelEscoger.add(getTxSalario());
			panelEscoger.add(getBtEliminar());
			panelEscoger.add(getBtnActualizar());
		}
		return panelEscoger;
	}
	private JScrollPane getScrollPane() {
		if (scrollPane == null) {
			scrollPane = new JScrollPane();
			scrollPane.setViewportView(getTable());
		}
		return scrollPane;
	}
	private JTable getTable() {
		if (table == null) {
			table = new JTable();
			table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			table.setBackground(Color.WHITE);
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
	 * Comprueba la fila seleccionada por el usuario y muestra los datos en el formulario
	 * @param event
	 */
	private void comprobarFilaSeleccionada(ListSelectionEvent event) {
		if (!event.getValueIsAdjusting()) {
            int filaSeleccionada = getTable().getSelectedRow();
            if (filaSeleccionada != -1) { 
                int id = Integer.parseInt((String) getTable().getValueAt(filaSeleccionada, 0)); 
                getBtEliminar().setEnabled(true);
        		getBtnActualizar().setEnabled(true);
                mostrarDatos(id);
            }
        }
	}

	/**
	 * Muestra los datos a modificar por el usuario en el formulario
	 * @param dni
	 */
	private void mostrarDatos(int id) {
		
		getBtEliminar().setEnabled(true);
		getBtnActualizar().setEnabled(true);
		
        int filaSeleccionada = getTable().getSelectedRow();
		String dni = (String) table.getValueAt(filaSeleccionada, 1);
		
		id_empleado=id;
		String[] datos = service.obtenerDatosEmpleado(id);
		
		getTxDni().setText(dni);
		getTxDni().setEditable(true);
		
		getTxNombre().setText(datos[0]);
		getTxNombre().setEditable(true);
		
		getTxApellido().setText(datos[1]);
		getTxApellido().setEditable(true);
		
		getTxTelefono().setText(datos[2]);
		getTxTelefono().setEditable(true);
		
		getTxFecha().setText(datos[3]);
		getTxFecha().setEditable(true);
		
		getTxSalario().setText(datos[4]);
		getTxSalario().setEditable(true);
	}

	/**
	 * Muestra los empleados disponibles en la tabla
	 */
	private void mostrarEmpleados() {
		DefaultTableModel model = new DefaultTableModel();
		String[] columnas = new String[] {"ID", "DNI", "Nombre", "Apellido", "Tel\u00E9fono", "Fecha Nacimiento", "Salario"};
		for(String col : columnas) {
			model.addColumn(col);
		}		
		List<String[]> empleados = service.getEmpleados();
		for(String[] empleado : empleados)
			model.addRow(empleado);
		getTable().setModel(model);	
	}
	private JPanel getPnTitulos() {
		if (pnTitulos == null) {
			pnTitulos = new JPanel();
			pnTitulos.setBackground(Color.WHITE);
			pnTitulos.setLayout(new GridLayout(0, 2, 0, 0));
			pnTitulos.add(getLbEmpleados_1());
			pnTitulos.add(getLbEmpleados_1_1());
		}
		return pnTitulos;
	}
	private JLabel getLbEmpleados_1() {
		if (lbEmpleados == null) {
			lbEmpleados = new JLabel("Empleados actuales");
			lbEmpleados.setAlignmentX(Component.CENTER_ALIGNMENT);
			lbEmpleados.setHorizontalAlignment(SwingConstants.CENTER);
			lbEmpleados.setFont(new Font("Arial", Font.BOLD, 14));
		}
		return lbEmpleados;
	}
	private JLabel getLbEmpleados_1_1() {
		if (lbDatos == null) {
			lbDatos = new JLabel("Datos");
			lbDatos.setHorizontalAlignment(SwingConstants.CENTER);
			lbDatos.setFont(new Font("Arial", Font.BOLD, 14));
		}
		return lbDatos;
	}
	private JLabel getLbDni() {
		if (lbDni == null) {
			lbDni = new JLabel("DNI");
			lbDni.setFont(new Font("Arial", Font.PLAIN, 10));
			lbDni.setHorizontalAlignment(SwingConstants.RIGHT);
		}
		return lbDni;
	}
	private JTextField getTxDni() {
		if (txDni == null) {
			txDni = new JTextField();
			txDni.setEditable(false);
			txDni.setHorizontalAlignment(SwingConstants.LEFT);
			txDni.setColumns(10);
		}
		return txDni;
	}
	private JLabel getLblNewLabel_1() {
		if (lblNewLabel_1 == null) {
			lblNewLabel_1 = new JLabel("New label");
		}
		return lblNewLabel_1;
	}
	private JLabel getLbNombre() {
		if (lbNombre == null) {
			lbNombre = new JLabel("Nombre");
			lbNombre.setFont(new Font("Arial", Font.PLAIN, 10));
			lbNombre.setHorizontalAlignment(SwingConstants.RIGHT);
		}
		return lbNombre;
	}
	private JTextField getTextField_1_1() {
		if (textField_1 == null) {
			textField_1 = new JTextField();
			textField_1.setColumns(10);
		}
		return textField_1;
	}
	private JTextField getTxNombre() {
		if (txNombre == null) {
			txNombre = new JTextField();
			txNombre.setEditable(false);
			txNombre.setHorizontalAlignment(SwingConstants.LEFT);
			txNombre.setColumns(10);
		}
		return txNombre;
	}
	private JLabel getLbApellidos() {
		if (lbApellidos == null) {
			lbApellidos = new JLabel("Apellidos");
			lbApellidos.setFont(new Font("Arial", Font.PLAIN, 10));
			lbApellidos.setHorizontalAlignment(SwingConstants.RIGHT);
		}
		return lbApellidos;
	}
	private JTextField getTxApellido() {
		if (txApellido == null) {
			txApellido = new JTextField();
			txApellido.setEditable(false);
			txApellido.setHorizontalAlignment(SwingConstants.LEFT);
			txApellido.setColumns(10);
		}
		return txApellido;
	}
	private JLabel getLbTelefono() {
		if (lbTelefono == null) {
			lbTelefono = new JLabel("Telefono");
			lbTelefono.setFont(new Font("Arial", Font.PLAIN, 10));
			lbTelefono.setHorizontalAlignment(SwingConstants.RIGHT);
		}
		return lbTelefono;
	}
	private JTextField getTxTelefono() {
		if (txTelefono == null) {
			txTelefono = new JTextField();
			txTelefono.setEditable(false);
			txTelefono.setHorizontalAlignment(SwingConstants.LEFT);
			txTelefono.setColumns(10);
		}
		return txTelefono;
	}
	private JLabel getLbFecha() {
		if (lbFecha == null) {
			lbFecha = new JLabel("Fecha Nacimiento");
			lbFecha.setFont(new Font("Arial", Font.PLAIN, 10));
			lbFecha.setHorizontalAlignment(SwingConstants.RIGHT);
		}
		return lbFecha;
	}
	private JTextField getTxFecha() {
		if (txFecha == null) {
			txFecha = new JTextField();
			txFecha.setToolTipText("dd/MM/yyyy");
			txFecha.setEditable(false);
			txFecha.setHorizontalAlignment(SwingConstants.LEFT);
			txFecha.setColumns(10);
		}
		return txFecha;
	}
	private JLabel getLbSalario() {
		if (lbSalario == null) {
			lbSalario = new JLabel("Salario");
			lbSalario.setFont(new Font("Arial", Font.PLAIN, 10));
			lbSalario.setHorizontalAlignment(SwingConstants.RIGHT);
		}
		return lbSalario;
	}
	private JTextField getTxSalario() {
		if (txSalario == null) {
			txSalario = new JTextField();
			txSalario.setEditable(false);
			txSalario.setHorizontalAlignment(SwingConstants.LEFT);
			txSalario.setColumns(10);
		}
		return txSalario;
	}
	private JButton getBtEliminar() {
		if (btEliminar == null) {
			btEliminar = new JButton("Eliminar Empleado");
			btEliminar.setEnabled(false);
			btEliminar.setForeground(Color.WHITE);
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
	
	/**
	 * Elimina al empleado seleccionado
	 */
	private void eliminar() {
		int value = JOptionPane.showConfirmDialog(contentPane, "¿Estás seguro de eliminar al empleado con ID '"+id_empleado+"'?");
		if(value==JOptionPane.OK_OPTION) {
			service.eliminarEmpleado(id_empleado);
			JOptionPane.showMessageDialog(contentPane, "Empleado eliminado correctamente");
			inicializar();
		}
	}
	
	private JButton getBtnActualizar() {
		if (btnActualizar == null) {
			btnActualizar = new JButton("Actualizar");
			btnActualizar.setEnabled(false);
			btnActualizar.setForeground(Color.WHITE);
			btnActualizar.setBackground(new Color(0, 225, 56));
			btnActualizar.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					if(comprobarDatos()) {
						if(service.compruebaDni(getTxDni().getText()))
							actualizar();
						else {
							JOptionPane.showMessageDialog(contentPane, "El DNI ya esta asociado a otro empleado", "Error", JOptionPane.ERROR_MESSAGE);
						}
					}
				}
			});
		}
		return btnActualizar;
	}
	/**
	 * Comprueba que la fecha y el salario tienen un formato correcto
	 */
	private boolean comprobarDatos() {
		if(Util.vacioOBlanco(getTxNombre().getText()) || Util.vacioOBlanco(getTxApellido().getText()) || Util.vacioOBlanco(getTxTelefono().getText()) || Util.vacioOBlanco(getTxFecha().getText()) || Util.vacioOBlanco(getTxSalario().getText()))
		{
			JOptionPane.showMessageDialog(contentPane,"ERROR\nNo puede haber campos vacíos o blancos. Rellene adecuadamente todos los campos");
			return false;
		}
		else if(!Util.fechaCorrecta(getTxFecha().getText())) {
			JOptionPane.showMessageDialog(contentPane,"ERROR\nFormato de fecha incorrecta. Por favor, compruebe que la fecha es correcta y esta en el formato correcto (dd/MM/yyyy)");
			return false;
		}
		else if(Util.vacioOBlanco(getTxDni().getText())) {
			if(Util.compruebaFechaYDni(getTxFecha().getText())) {
				JOptionPane.showMessageDialog(contentPane, "ERROR\nUn empleado mayor de 14 años ha de tener DNI asignado", "ERROR", JOptionPane.ERROR_MESSAGE);
				return false;
			}
		}
		else if(!Util.esNumero(getTxSalario().getText())) {
			JOptionPane.showMessageDialog(contentPane,"ERROR\nFormato de salario incorrecto. Por favor, compruebe que el salario se corresponde a un número correcto");
			return false;
		}
		return true;
	}
	
	/**
	 * Actualiza los campos del empleado
	 */
	private void actualizar() {
		int value = JOptionPane.showConfirmDialog(contentPane, "¿Estás seguro de actualizar los datos del empleado?");
		if(value==JOptionPane.OK_OPTION) {
			String[] datos = new String[6];
			datos[0] = getTxDni().getText();
			datos[1] = getTxNombre().getText();
			datos[2] = getTxApellido().getText();
			datos[3] = getTxTelefono().getText();
			datos[4] = getTxFecha().getText();
			datos[5] = getTxSalario().getText();
			
			service.actualizarEmpleado(datos, id_empleado);
			
			JOptionPane.showMessageDialog(contentPane, "Empleado actualizado correctamente");
			inicializar();
		}
		
		
	}
	
	/**
	 * Inicializa la ventana para volver a usarse
	 */
	private void inicializar() {
		mostrarEmpleados();
		
		getBtnActualizar().setEnabled(false);
		getBtEliminar().setEnabled(false);
		
		getTxDni().setText("");
		getTxDni().setEditable(false);
		
		getTxNombre().setText("");
		getTxNombre().setEditable(false);
		
		getTxApellido().setText("");
		getTxApellido().setEditable(false);
		
		getTxTelefono().setText("");
		getTxTelefono().setEditable(false);
		
		getTxFecha().setText("");
		getTxFecha().setEditable(false);
		
		getTxFecha().setText("");
		getTxFecha().setEditable(false);
		
		getTxSalario().setText("");
		getTxSalario().setEditable(false);
	}
	private JPanel getPanel() {
		if (panel == null) {
			panel = new JPanel();
			panel.setBackground(Color.WHITE);
			panel.setLayout(new BorderLayout(0, 0));
			panel.add(getBtSalir(), BorderLayout.EAST);
		}
		return panel;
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
		if(value==JOptionPane.OK_OPTION)
			dispose();
	}
}
