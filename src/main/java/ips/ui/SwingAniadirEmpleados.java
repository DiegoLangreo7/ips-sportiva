
package ips.ui;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.Instant;
import java.util.Date;

import javax.swing.ButtonGroup;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import com.toedter.calendar.JDateChooser;

import ips.service.CredencialesService;
import ips.service.EmpleadosService;
import ips.util.Util;

public class SwingAniadirEmpleados extends JDialog {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lbNombre;
	private JTextField txNombre;
	private JLabel lbApellidos;
	private JTextField txApellidos;
	private JLabel lbDni;
	private JTextField txDni;
	private JLabel lbTlf;
	private JTextField txTlf;
	private JLabel lbDatosPersonales;
	private JLabel lbDatosProfesionales;
	private JLabel lbFecha;
	private JLabel lbEmpleadoDeportivo;
	private JButton btAniadir;
	private JPanel panel1;
	private JRadioButton rbSiEsDeportivo;
	private JRadioButton rbNoEsDeportivo;
	private final ButtonGroup buttonGroup = new ButtonGroup();
	private EmpleadosService serviceManager;
	private JLabel lblAiiiTontorrons;
	private JLabel label_1;
	private JLabel label_2;
	private JLabel label_4;
	private JLabel label_5;
	private JLabel lblBb;
	private JLabel label_7;
	private JLabel lblElEs;
	private JLabel label_9;
	private JLabel lblMuyMaduraPara;
	private JLabel lblMamitalinda;
	private JLabel lblEyyyyy;
	private JLabel lblAprendeAUsar;
	private JLabel label_14;
	private JLabel label_15;
	private JLabel label_16;
	private JLabel label_17;
	private JLabel label_18;
	private JLabel lblYolosoe;
	private JLabel label_23;
	private JLabel label_24;
	private JLabel label_25;
	private JLabel label_26;
	private JLabel label_27;
	private JLabel label_28;
	private JLabel label_31;
	private JLabel lbPuesto;
	private JComboBox<String> cbPosicion;
	private JLabel lbSalario;
	private JTextField txSalario;
	private JButton btSalir;
	private JDateChooser dcFecha;
	CredencialesService service;
	private JTextField txtNombreUsuario;
	private JLabel lblNombreUsuario;
	private JLabel lblContrasena;
	private JPasswordField txtContrasena;

	/**
	 * Create the frame.
	 * 
	 * @param service
	 * 
	 * @param serviceManager
	 */
	public SwingAniadirEmpleados(CredencialesService service, EmpleadosService serviceManager) {
		setIconImage(Toolkit.getDefaultToolkit().getImage(SwingAniadirEmpleados.class.getResource("/ips/img/logo.png")));
		setTitle("Innovazione Progretti Sportiva España : Menu "+service.getUsuarioActual().getUsername()+" : Añadir empleados");
		this.serviceManager = serviceManager;
		this.service = service;
		setBounds(100, 100, 725, 331);
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		this.setModal(true);
		contentPane.setLayout(new GridLayout(1, 2, 0, 0));
		contentPane.add(getPanel1());

		mostrarPuestos();
	}

	private JLabel getLbNombre() {
		if (lbNombre == null) {
			lbNombre = new JLabel("Nombre: ");
			lbNombre.setFont(new Font("Arial", Font.PLAIN, 10));
		}
		return lbNombre;
	}

	private JTextField getTxNombre() {
		if (txNombre == null) {
			txNombre = new JTextField();
			txNombre.setColumns(10);
		}
		return txNombre;
	}

	private JLabel getLbApellidos() {
		if (lbApellidos == null) {
			lbApellidos = new JLabel("Apellidos:");
			lbApellidos.setFont(new Font("Arial", Font.PLAIN, 10));
		}
		return lbApellidos;
	}

	private JTextField getTxApellidos() {
		if (txApellidos == null) {
			txApellidos = new JTextField();
			txApellidos.setColumns(10);
		}
		return txApellidos;
	}

	private JLabel getLbDni() {
		if (lbDni == null) {
			lbDni = new JLabel("DNI:");
			lbDni.setFont(new Font("Arial", Font.PLAIN, 10));
		}
		return lbDni;
	}

	private JTextField getTxDni() {
		if (txDni == null) {
			txDni = new JTextField();
			txDni.setColumns(10);
		}
		return txDni;
	}

	private JLabel getLbTlf() {
		if (lbTlf == null) {
			lbTlf = new JLabel("Teléfono");
			lbTlf.setFont(new Font("Arial", Font.PLAIN, 10));
		}
		return lbTlf;
	}

	private JTextField getTxTlf() {
		if (txTlf == null) {
			txTlf = new JTextField();
			txTlf.setColumns(10);
		}
		return txTlf;
	}

	private JLabel getLbDatosPersonales() {
		if (lbDatosPersonales == null) {
			lbDatosPersonales = new JLabel("Datos Personales");
			lbDatosPersonales.setFont(new Font("Arial Black", Font.BOLD, 12));
		}
		return lbDatosPersonales;
	}

	private JLabel getLbDatosProfesionales() {
		if (lbDatosProfesionales == null) {
			lbDatosProfesionales = new JLabel("Datos Profesionales");
			lbDatosProfesionales.setFont(new Font("Arial Black", Font.BOLD, 12));
		}
		return lbDatosProfesionales;
	}

	private JLabel getLbFecha() {
		if (lbFecha == null) {
			lbFecha = new JLabel("Fecha Nacimiento");
			lbFecha.setFont(new Font("Arial", Font.PLAIN, 10));
		}
		return lbFecha;
	}

	private JDateChooser getDcFecha() {
		if (dcFecha == null) {
			dcFecha = new JDateChooser();
			dcFecha.setDateFormatString("dd/MM/yyyy");
			dcFecha.setVisible(true);
			dcFecha.setMaxSelectableDate(Date.from(Instant.now()));
		}
		return dcFecha;
	}

	private JLabel getLbEmpleadoDeportivo() {
		if (lbEmpleadoDeportivo == null) {
			lbEmpleadoDeportivo = new JLabel("Es empleado deportivo");
			lbEmpleadoDeportivo.setFont(new Font("Arial", Font.PLAIN, 10));
		}
		return lbEmpleadoDeportivo;
	}

	private JButton getBtAniadir() {
		if (btAniadir == null) {
			btAniadir = new JButton("Añadir");
			btAniadir.setForeground(Color.WHITE);
			btAniadir.setBackground(new Color(0, 225, 56));
			btAniadir.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					aniadir();
				}

			});
		}
		return btAniadir;
	}

	private void aniadir() {
		if (comprobarCampos() && comprobarCredenciales()) {
			if (serviceManager.compruebaDni(getTxDni().getText())) {
				anadirEmpleado();
			} else {
				JOptionPane.showMessageDialog(contentPane, "El DNI ya esta asociado a otro empleado", "Error",
						JOptionPane.ERROR_MESSAGE);
			}
		}
	}

	private boolean comprobarCredenciales() {
		String nombreUsuario = getTxtNombreUsuario().getText().trim();
		String contrasena = new String(getTxtContrasena().getPassword()).trim();
		if (nombreUsuario.isEmpty()) {
			JOptionPane.showMessageDialog(contentPane, "El campo de nombre de usuario no puede estar vacío.", "Error",
					JOptionPane.ERROR_MESSAGE);
			return false;
		} else if (contrasena.isEmpty()) {
			JOptionPane.showMessageDialog(contentPane, "El campo de contraseña no puede estar vacío.", "Error",
					JOptionPane.ERROR_MESSAGE);
			return false;
		} else if (service.verificar(nombreUsuario)) {
			JOptionPane.showMessageDialog(contentPane, "El usuario ya esta en uso.", "Error",
					JOptionPane.ERROR_MESSAGE);
			return false;
		} else {
			return true;
		}
	}

	private void anadirEmpleado() {
		if (serviceManager.crearYAniadirEmpleado(service,
				getTxtNombreUsuario().getText().trim(),
				new String(getTxtContrasena().getPassword()).trim(),
				getTxDni().getText(), getTxNombre().getText(),
				getTxApellidos().getText(),
				getTxTlf().getText(),
				Util.deFechaAString(getDcFecha().getDate()),
				(String) getCbPosicion().getSelectedItem(),
				Integer.parseInt(getTxSalario().getText()),
				getRbSiEsDeportivo().isSelected())) {
			JOptionPane.showMessageDialog(contentPane, "¡Añadido con éxito!");
			dispose();
		} else {
			JOptionPane.showMessageDialog(contentPane, "ERROR\nNo se ha podido añadir el empleado");
		}
	}

	/**
	 * Después de que el usuario haya rellenado el primer formulario, añade al combo
	 * box de puestos de trabajo los puestos disponibles, dependiendo de si el
	 * usuario haya selecciona la opcion deportivo o no.
	 */
	private void activarPuestosTrabajo(boolean esDeportivo) {
		getCbPosicion().removeAllItems();
		getCbPosicion().setModel(new DefaultComboBoxModel<>(serviceManager.getPuestosTrabajo(esDeportivo)));
	}

	private JPanel getPanel1() {
		if (panel1 == null) {
			panel1 = new JPanel();
			panel1.setBackground(Color.WHITE);
			panel1.setLayout(new GridLayout(0, 4, 0, 0));
			panel1.add(getLabel_9());
			panel1.add(getLbDatosPersonales());
			panel1.add(getLabel_4());
			panel1.add(getLabel_1());
			panel1.add(getLabel_17());
			panel1.add(getLbNombre());
			panel1.add(getTxNombre());
			panel1.add(getLblAprendeAUsar());
			panel1.add(getLabel_18());
			panel1.add(getLbApellidos());
			panel1.add(getTxApellidos());
			panel1.add(getLblEyyyyy());
			panel1.add(getLabel_16());
			panel1.add(getLbDni());
			panel1.add(getTxDni());
			panel1.add(getLblMuyMaduraPara());
			panel1.add(getLabel_15());
			panel1.add(getLbTlf());
			panel1.add(getTxTlf());
			panel1.add(getLblElEs());
			panel1.add(getLabel_31());
			panel1.add(getLbFecha());
			panel1.add(getDcFecha());
			panel1.add(getLblAiiiTontorrons());
			panel1.add(getLabel_2());
			panel1.add(getLbEmpleadoDeportivo());
			panel1.add(getRbSiEsDeportivo());
			panel1.add(getRbNoEsDeportivo());
			panel1.add(getLabel_28());
			panel1.add(getLbDatosProfesionales());
			panel1.add(getLabel_5());
			panel1.add(getLblBb());
			panel1.add(getLabel_7());
			panel1.add(getLbPuesto());
			panel1.add(getCbPosicion());
			panel1.add(getLblMamitalinda());
			panel1.add(getLabel_14());
			panel1.add(getLabel_32_1());
			panel1.add(getTxSalario());
			panel1.add(getLblYolosoe());
			panel1.add(getLabel_25());
			panel1.add(getLblNombreUsuario());
			panel1.add(getTxtNombreUsuario());
			panel1.add(getLabel_26());
			panel1.add(getLabel_27());
			panel1.add(getLblContrasena());
			panel1.add(getTxtContrasena());
			panel1.add(getLabel_23());
			panel1.add(getLabel_24());
			panel1.add(getBtSalir());
			panel1.add(getBtAniadir());
		}
		return panel1;
	}

	/**
	 * Comprueba que el salario es correcto (es un numero)
	 * 
	 * @return
	 */
	private boolean salarioCorrecto() {
		try {
			Double.parseDouble(getTxSalario().getText());
			return true;
		} catch (NumberFormatException e) {
			return false;
		}
	}

	/**
	 * Comprueba que todos los campos de la seccion de datos personales están
	 * rellenados, comprueba la que fecha es correcta y comprueba que esta
	 * selecciondo si es deportivo o no.
	 * 
	 * @return true si lo cumple todo o false en caso contrario
	 */
	private boolean comprobarCampos() {
		if (getRbSiEsDeportivo().isSelected() || getRbNoEsDeportivo().isSelected()) {
			if (!camposBlancos()) {
				if (!telefonoEsNumero()) {
					JOptionPane.showMessageDialog(contentPane, "Error\nEl teléfono debe ser un número", "Error",
							JOptionPane.ERROR_MESSAGE);
					return false;
				}
				if (!salarioCorrecto()) {
					JOptionPane.showMessageDialog(getPanel1(), "ERROR\nEl salario ha de ser un número", "ERROR",
							JOptionPane.ERROR_MESSAGE);
					return false;
				}
				if (Util.vacioOBlanco(getTxDni().getText())) {
					if (Util.compruebaFechaYDni(Util.deFechaAString(getDcFecha().getDate()))) {
						JOptionPane.showMessageDialog(getPanel1(),
								"ERROR\nUn empleado mayor de 14 años ha de tener DNI asignado", "ERROR",
								JOptionPane.ERROR_MESSAGE);
						return false;
					}
				}
				if (Util.fechaCorrecta(Util.deFechaAString(getDcFecha().getDate()))) {
					if (getRbNoEsDeportivo().isSelected()
							&& !Util.esMayorDeEdad(Util.deStringAFecha(Util.deFechaAString(getDcFecha().getDate())))) {
						JOptionPane.showMessageDialog(getPanel1(),
								"ERROR\nUn empleado no deportivo debe ser mayor de edad", "ERROR",
								JOptionPane.ERROR_MESSAGE);
						return false;
					} else {
						return true;
					}
				} else {
					JOptionPane.showMessageDialog(getPanel1(),
							"ERROR\nCompruebe el formato de fecha y que el año no supere al actual");
					return false;
				}

			}
		}
		JOptionPane.showMessageDialog(getPanel1(), "ERROR\nRellene todos los datos correctamente");
		return false;
	}

	private boolean telefonoEsNumero() {
		try {
			Integer.parseInt(getTxTlf().getText());
			return true;
		} catch (NumberFormatException e) {
			return false;
		}
	}

	private boolean camposBlancos() {
		return (Util.vacioOBlanco(getTxNombre().getText()) || Util.vacioOBlanco(getTxApellidos().getText())
				|| Util.vacioOBlanco(getTxTlf().getText()) || getDcFecha().getDate() == null
				|| getCbPosicion().getSelectedItem() == null) || Util.vacioOBlanco(getTxSalario().getText());
	}

	private JRadioButton getRbSiEsDeportivo() {
		if (rbSiEsDeportivo == null) {
			rbSiEsDeportivo = new JRadioButton("Si");
			rbSiEsDeportivo.setSelected(true);
			rbSiEsDeportivo.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					mostrarPuestos();
				}

			});
			rbSiEsDeportivo.setFont(new Font("Arial", Font.PLAIN, 10));
			rbSiEsDeportivo.setBackground(Color.WHITE);
			buttonGroup.add(rbSiEsDeportivo);
		}
		return rbSiEsDeportivo;
	}

	private void mostrarPuestos() {
		activarPuestosTrabajo(getRbSiEsDeportivo().isSelected());
	}

	private JRadioButton getRbNoEsDeportivo() {
		if (rbNoEsDeportivo == null) {
			rbNoEsDeportivo = new JRadioButton("No");
			rbNoEsDeportivo.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					mostrarPuestos();
				}
			});
			rbNoEsDeportivo.setFont(new Font("Arial", Font.PLAIN, 10));
			rbNoEsDeportivo.setBackground(Color.WHITE);
			buttonGroup.add(rbNoEsDeportivo);
		}
		return rbNoEsDeportivo;
	}

	private JLabel getLblAiiiTontorrons() {
		if (lblAiiiTontorrons == null) {
			lblAiiiTontorrons = new JLabel("");
		}
		return lblAiiiTontorrons;
	}

	private JLabel getLabel_1() {
		if (label_1 == null) {
			label_1 = new JLabel("");
		}
		return label_1;
	}

	private JLabel getLabel_2() {
		if (label_2 == null) {
			label_2 = new JLabel("");
		}
		return label_2;
	}

	private JLabel getLabel_4() {
		if (label_4 == null) {
			label_4 = new JLabel("");
		}
		return label_4;
	}

	private JLabel getLabel_5() {
		if (label_5 == null) {
			label_5 = new JLabel("");
		}
		return label_5;
	}

	private JLabel getLblBb() {
		if (lblBb == null) {
			lblBb = new JLabel("");
		}
		return lblBb;
	}

	private JLabel getLabel_7() {
		if (label_7 == null) {
			label_7 = new JLabel("");
		}
		return label_7;
	}

	private JLabel getLblElEs() {
		if (lblElEs == null) {
			lblElEs = new JLabel("");
		}
		return lblElEs;
	}

	private JLabel getLabel_9() {
		if (label_9 == null) {
			label_9 = new JLabel("");
		}
		return label_9;
	}

	private JLabel getLblMuyMaduraPara() {
		if (lblMuyMaduraPara == null) {
			lblMuyMaduraPara = new JLabel("");
		}
		return lblMuyMaduraPara;
	}

	private JLabel getLblMamitalinda() {
		if (lblMamitalinda == null) {
			lblMamitalinda = new JLabel("");
		}
		return lblMamitalinda;
	}

	private JLabel getLblEyyyyy() {
		if (lblEyyyyy == null) {
			lblEyyyyy = new JLabel("");
		}
		return lblEyyyyy;
	}

	private JLabel getLblAprendeAUsar() {
		if (lblAprendeAUsar == null) {
			lblAprendeAUsar = new JLabel("");
		}
		return lblAprendeAUsar;
	}

	private JLabel getLabel_14() {
		if (label_14 == null) {
			label_14 = new JLabel("");
		}
		return label_14;
	}

	private JLabel getLabel_15() {
		if (label_15 == null) {
			label_15 = new JLabel("");
		}
		return label_15;
	}

	private JLabel getLabel_16() {
		if (label_16 == null) {
			label_16 = new JLabel("");
		}
		return label_16;
	}

	private JLabel getLabel_17() {
		if (label_17 == null) {
			label_17 = new JLabel("");
		}
		return label_17;
	}

	private JLabel getLabel_18() {
		if (label_18 == null) {
			label_18 = new JLabel("");
		}
		return label_18;
	}

	private JLabel getLblYolosoe() {
		if (lblYolosoe == null) {
			lblYolosoe = new JLabel("");
		}
		return lblYolosoe;
	}

	private JLabel getLabel_23() {
		if (label_23 == null) {
			label_23 = new JLabel("");
		}
		return label_23;
	}

	private JLabel getLabel_24() {
		if (label_24 == null) {
			label_24 = new JLabel("");
		}
		return label_24;
	}

	private JLabel getLabel_25() {
		if (label_25 == null) {
			label_25 = new JLabel("");
		}
		return label_25;
	}

	private JLabel getLabel_26() {
		if (label_26 == null) {
			label_26 = new JLabel("");
		}
		return label_26;
	}

	private JLabel getLabel_27() {
		if (label_27 == null) {
			label_27 = new JLabel("");
		}
		return label_27;
	}

	private JLabel getLabel_28() {
		if (label_28 == null) {
			label_28 = new JLabel("");
		}
		return label_28;
	}

	private JLabel getLabel_31() {
		if (label_31 == null) {
			label_31 = new JLabel("");
		}
		return label_31;
	}

	private JLabel getLbPuesto() {
		if (lbPuesto == null) {
			lbPuesto = new JLabel("Puesto de trabajo:");
			lbPuesto.setFont(new Font("Arial", Font.PLAIN, 10));
		}
		return lbPuesto;
	}

	private JComboBox<String> getCbPosicion() {
		if (cbPosicion == null) {
			cbPosicion = new JComboBox<String>();
		}
		return cbPosicion;
	}

	private JLabel getLabel_32_1() {
		if (lbSalario == null) {
			lbSalario = new JLabel("Salario:");
			lbSalario.setFont(new Font("Arial", Font.PLAIN, 10));
		}
		return lbSalario;
	}

	private JTextField getTxSalario() {
		if (txSalario == null) {
			txSalario = new JTextField();
			txSalario.setColumns(10);
		}
		return txSalario;
	}

	private JButton getBtSalir() {
		if (btSalir == null) {
			btSalir = new JButton("Salir");
			btSalir.setForeground(Color.WHITE);
			btSalir.setBackground(new Color(255, 68, 68));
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
		int value = JOptionPane.showConfirmDialog(contentPane,
				"¿Estás seguro de salir?\nSe perderán todos los datos no guardados");
		if (value == JOptionPane.OK_OPTION) {
			dispose();
		}

	}

	private JLabel getLblNombreUsuario() {
		if (lblNombreUsuario == null) {
			lblNombreUsuario = new JLabel("Nombre de usuario:");
			lblNombreUsuario.setLabelFor(getTxtNombreUsuario());
		}
		return lblNombreUsuario;
	}

	private JTextField getTxtNombreUsuario() {
		if (txtNombreUsuario == null) {
			txtNombreUsuario = new JTextField();
			txtNombreUsuario.setColumns(10);
		}
		return txtNombreUsuario;
	}

	private JLabel getLblContrasena() {
		if (lblContrasena == null) {
			lblContrasena = new JLabel("Contraseña");
			lblContrasena.setLabelFor(getTxtContrasena());
		}
		return lblContrasena;
	}

	private JPasswordField getTxtContrasena() {
		if (txtContrasena == null) {
			txtContrasena = new JPasswordField();
			txtContrasena.setColumns(10);
		}
		return txtContrasena;
	}
}
