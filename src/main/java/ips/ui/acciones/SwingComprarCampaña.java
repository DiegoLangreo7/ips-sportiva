package ips.ui.acciones;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.border.EmptyBorder;

import ips.service.AccionesService;
import ips.service.CampañaService;
import ips.service.CredencialesService;
import ips.service.FacturaService;
import ips.service.UsuariosService;
import ips.ui.sesion.SwingVentanaAministrador;

public class SwingComprarCampaña extends JDialog {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JPanel ventanaRegistro;
	private JPanel panel_5;
	private JLabel lblTlVentanaRegistro;
	private JPanel panelCentral2;
	private JPanel panel_6;
	private JLabel lblNombre;
	private JTextField tfNombre;
	private JPanel panel_7;
	private JLabel lblApellido;
	private JTextField tfApellido;
	private JPanel panel_8;
	private JLabel lblDni;
	private JTextField tfDni;
	private JPanel panel_9;
	private JPanel panel_10;
	private JPanel panel_11;
	private JPanel panel_12;
	private JButton btnConfirmar;
	private JPanel ventanaCompra;
	private JPanel panelTl;
	private JLabel lblTitulo;
	private JPanel panelCompraCampaña;
	private JPanel panel_6_1;
	private JLabel lblFase;
	private JLabel lblFaseAct;
	private JPanel panel_7_1;
	private JLabel lblNumAcciones;
	private JSpinner spinner;
	private JPanel panel_3_1;
	private JLabel lblAccionesDisp;
	private JLabel lblAccionesDispReales;
	private JPanel panel_8_1;
	private CampañaService campañaService;
	private AccionesService accionesService;
	private UsuariosService userService;
	private FacturaService facturaService;
	private JPanel panel_15;
	private JPanel panel_16;
	private JPanel panel_17;
	private JPanel panel_18;
	private JLabel lblUsuario;
	private JLabel lblContraseña;
	private JTextField txtUsuario;
	private JPasswordField passwordField;
	private CredencialesService credencialesService;
	private JPanel panel;
	private JPanel panel_1;
	private JButton btnConfirmarComprar;
	private JButton btnSalir2_1;
	private JButton btnCancelar;

	/**
	 * Create the frame.
	 * @param service 
	 */
	public SwingComprarCampaña(CredencialesService service, UsuariosService loginService, CampañaService campañaService, AccionesService accionesService,
			FacturaService facturaService) {
		this.facturaService = facturaService;
		this.userService = loginService;
		this.accionesService = accionesService;
		this.campañaService = campañaService;
		this.credencialesService = service;
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 400);
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setLocationRelativeTo(null);
		setModal(true);
		setContentPane(contentPane);
		contentPane.setLayout(new CardLayout(0, 0));
		contentPane.add(getVentanaCompra(), "ventanaCompra");
		contentPane.add(getVentanaRegistro(), "ventanaRegistro");

		comprobarUsuario();
		
		setIconImage(
				Toolkit.getDefaultToolkit().getImage(SwingVentanaAministrador.class.getResource("/ips/img/logo.png")));
		setTitle("Innovazione Progretti Sportiva España : Acceso Campañas Acciones");
	}
	
	private void comprobarUsuario() {
		if (existeCampaña()) {
			if (credencialesService.getUsuarioActual() != null) {
				accionesService.setAccionista(credencialesService.getUsuarioActual().getUsuarioId());
				if (accionesService.getEstado() == 1 && campañaService.getFase() == 1) {
					JOptionPane.showMessageDialog(null, "Como has vendido todas tus acciones tienes que esperar a la fase 2\nLa fase actual es: " + campañaService.getFase(), "Info", JOptionPane.INFORMATION_MESSAGE);
				} else {
					actualizarVista();
					this.setVisible(true);
				}
			}  else if(campañaService.getFase() != 3) {
				JOptionPane.showMessageDialog(null, "Para poder comprar acciones de campañas tienes que esperar a la fase 3\nLa fase actual es: " + campañaService.getFase(), "Info", JOptionPane.INFORMATION_MESSAGE);
			} else {
				actualizarVista();
				this.setVisible(true);
			}
			
		} else {
			JOptionPane.showMessageDialog(null, "No hay ninguna campaña activa", "Info", JOptionPane.INFORMATION_MESSAGE);
		}
	}

	public void cambioComprar() {
		CardLayout cl = (CardLayout) (contentPane.getLayout());
	    cl.show(contentPane, "ventanaCompra");
	    actualizarVista();
	    getBtnConfirmarComprar().setEnabled(true);
	}
	
	
	private void actualizarVista() {
		getLblFaseAct().setText(""+campañaService.getFase());
		getLblAccionesDispReales().setText(""+campañaService.getAccionesDisponibles());
	}
	 
	
	private boolean existeCampaña() {
		return campañaService.existeCampaña();
	}
	private JPanel getVentanaRegistro() {
		if (ventanaRegistro == null) {
			ventanaRegistro = new JPanel();
			ventanaRegistro.setLayout(new BorderLayout(0, 0));
			ventanaRegistro.add(getPanel_5(), BorderLayout.NORTH);
			ventanaRegistro.add(getPanelCentral2(), BorderLayout.CENTER);
			ventanaRegistro.add(getPanel_12(), BorderLayout.SOUTH);
		}
		return ventanaRegistro;
	}
	private JPanel getPanel_5() {
		if (panel_5 == null) {
			panel_5 = new JPanel();
			panel_5.setBackground(Color.WHITE);
			panel_5.add(getLblTlVentanaRegistro());
		}
		return panel_5;
	}
	private JLabel getLblTlVentanaRegistro() {
		if (lblTlVentanaRegistro == null) {
			lblTlVentanaRegistro = new JLabel("Registro de usuarios");
			lblTlVentanaRegistro.setFont(new Font("Tahoma", Font.PLAIN, 24));
		}
		return lblTlVentanaRegistro;
	}
	private JPanel getPanelCentral2() {
		if (panelCentral2 == null) {
			panelCentral2 = new JPanel();
			panelCentral2.setBackground(Color.WHITE);
			panelCentral2.setLayout(new GridLayout(6, 2, 0, 0));
			panelCentral2.add(getPanel_6());
			panelCentral2.add(getPanel_7());
			panelCentral2.add(getPanel_8());
			panelCentral2.add(getPanel_9());
			panelCentral2.add(getPanel_10());
			panelCentral2.add(getPanel_11());
			panelCentral2.add(getPanel_15());
			panelCentral2.add(getPanel_16());
			panelCentral2.add(getPanel_17());
			panelCentral2.add(getPanel_18());
		}
		return panelCentral2;
	}
	private JPanel getPanel_6() {
		if (panel_6 == null) {
			panel_6 = new JPanel();
			panel_6.setBackground(Color.WHITE);
			panel_6.setLayout(new FlowLayout(FlowLayout.RIGHT, 5, 20));
			panel_6.add(getLblNombre());
		}
		return panel_6;
	}
	private JLabel getLblNombre() {
		if (lblNombre == null) {
			lblNombre = new JLabel("Nombre:");
			lblNombre.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblNombre;
	}
	private JTextField getTfNombre() {
		if (tfNombre == null) {
			tfNombre = new JTextField();
			tfNombre.setColumns(10);
		}
		return tfNombre;
	}
	private JPanel getPanel_7() {
		if (panel_7 == null) {
			panel_7 = new JPanel();
			panel_7.setBackground(Color.WHITE);
			FlowLayout flowLayout = (FlowLayout) panel_7.getLayout();
			flowLayout.setAlignment(FlowLayout.LEFT);
			flowLayout.setVgap(20);
			panel_7.add(getTfNombre());
		}
		return panel_7;
	}
	private JLabel getLblApellido() {
		if (lblApellido == null) {
			lblApellido = new JLabel("Apellido:");
			lblApellido.setPreferredSize(new Dimension(49, 13));
			lblApellido.setSize(new Dimension(49, 40));
			lblApellido.setMaximumSize(new Dimension(49, 13));
			lblApellido.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblApellido;
	}
	private JTextField getTfApellido() {
		if (tfApellido == null) {
			tfApellido = new JTextField();
			tfApellido.setColumns(10);
		}
		return tfApellido;
	}
	private JPanel getPanel_8() {
		if (panel_8 == null) {
			panel_8 = new JPanel();
			panel_8.setBackground(Color.WHITE);
			FlowLayout flowLayout = (FlowLayout) panel_8.getLayout();
			flowLayout.setVgap(20);
			flowLayout.setAlignment(FlowLayout.RIGHT);
			panel_8.add(getLblApellido());
		}
		return panel_8;
	}
	private JLabel getLblDni() {
		if (lblDni == null) {
			lblDni = new JLabel("Dni:");
			lblDni.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblDni;
	}
	private JTextField getTfDni() {
		if (tfDni == null) {
			tfDni = new JTextField();
			tfDni.setColumns(10);
		}
		return tfDni;
	}
	private JPanel getPanel_9() {
		if (panel_9 == null) {
			panel_9 = new JPanel();
			panel_9.setBackground(Color.WHITE);
			FlowLayout flowLayout = (FlowLayout) panel_9.getLayout();
			flowLayout.setVgap(20);
			flowLayout.setAlignment(FlowLayout.LEFT);
			panel_9.add(getTfApellido());
		}
		return panel_9;
	}
	private JPanel getPanel_10() {
		if (panel_10 == null) {
			panel_10 = new JPanel();
			panel_10.setBackground(Color.WHITE);
			FlowLayout flowLayout = (FlowLayout) panel_10.getLayout();
			flowLayout.setVgap(20);
			flowLayout.setAlignment(FlowLayout.RIGHT);
			panel_10.add(getLblDni());
		}
		return panel_10;
	}
	private JPanel getPanel_11() {
		if (panel_11 == null) {
			panel_11 = new JPanel();
			panel_11.setBackground(Color.WHITE);
			FlowLayout flowLayout = (FlowLayout) panel_11.getLayout();
			flowLayout.setVgap(20);
			flowLayout.setAlignment(FlowLayout.LEFT);
			panel_11.add(getTfDni());
		}
		return panel_11;
	}
	private JPanel getPanel_12() {
		if (panel_12 == null) {
			panel_12 = new JPanel();
			panel_12.setBackground(Color.WHITE);
			FlowLayout flowLayout = (FlowLayout) panel_12.getLayout();
			flowLayout.setAlignment(FlowLayout.RIGHT);
			panel_12.add(getBtnConfirmar());
			panel_12.add(getBtnCancelar());
		}
		return panel_12;
	}
	private JButton getBtnConfirmar() {
		if (btnConfirmar == null) {
			btnConfirmar = new JButton("Confirmar");
			btnConfirmar.addActionListener(new ActionListener() {
				@Override 
				public void actionPerformed(ActionEvent e) {
					registro();
					comprar();
				}
			});
			btnConfirmar.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnConfirmar;
	}
	
	private void registro() {
		if (camposCorrectos()) {
			int id = userService.insertarUsuario(getTfDni().getText(), getTfNombre().getText(),
					getTfApellido().getText());
			credencialesService.registro(id, getTxtUsuario().getText(), 
					new String(this.getPasswordField_1().getPassword()).trim(), "Accionista");
			credencialesService.inicioSesion(getTxtUsuario().getText(), 
					new String(this.getPasswordField_1().getPassword()).trim());
			accionesService.registrarAccionista(id);
			cambioComprar();
		}
	}
	
	private boolean camposCorrectos() {
		if (getTfNombre().getText().isBlank() || getTfApellido().getText().isBlank() || 
				getTfDni().getText().isBlank() || getTxtUsuario().getText().isBlank() 
				|| new String(this.getPasswordField_1().getPassword()).trim().isBlank()) {
			JOptionPane.showMessageDialog(null, "Alguno de los campos está vacío", "error", JOptionPane.ERROR_MESSAGE);
			return false;
		}
		if(credencialesService.verificar(getTxtUsuario().getText())) {
			JOptionPane.showMessageDialog(null, "El usuario ya esta en uso.", "error", JOptionPane.ERROR_MESSAGE);
			return false;
		}
		return true;
	}
	private JPanel getVentanaCompra() {
		if (ventanaCompra == null) {
			ventanaCompra = new JPanel();
			ventanaCompra.setBackground(Color.WHITE);
			ventanaCompra.setLayout(new BorderLayout(0, 0));
			ventanaCompra.add(getPanelTl(), BorderLayout.NORTH);
			ventanaCompra.add(getPanelCompraCampaña(), BorderLayout.CENTER);
			ventanaCompra.add(getPanel_8_1(), BorderLayout.SOUTH);
		}
		return ventanaCompra;
	}
	private JPanel getPanelTl() {
		if (panelTl == null) {
			panelTl = new JPanel();
			panelTl.setBackground(Color.WHITE);
			panelTl.add(getLblTitulo());
		}
		return panelTl;
	}
	private JLabel getLblTitulo() {
		if (lblTitulo == null) {
			lblTitulo = new JLabel("Campaña");
			lblTitulo.setFont(new Font("Tahoma", Font.PLAIN, 24));
		}
		return lblTitulo;
	}
	private JPanel getPanelCompraCampaña() {
		if (panelCompraCampaña == null) {
			panelCompraCampaña = new JPanel();
			panelCompraCampaña.setBackground(Color.WHITE);
			panelCompraCampaña.setLayout(new GridLayout(3, 1, 0, 0));
			panelCompraCampaña.add(getPanel_6_1());
			panelCompraCampaña.add(getPanel_7_1());
			panelCompraCampaña.add(getPanel_3_1());
		}
		return panelCompraCampaña;
	}
	private JPanel getPanel_6_1() {
		if (panel_6_1 == null) {
			panel_6_1 = new JPanel();
			panel_6_1.setBackground(Color.WHITE);
			panel_6_1.add(getLblFase());
			panel_6_1.add(getLblFaseAct());
		}
		return panel_6_1;
	}
	private JLabel getLblFase() {
		if (lblFase == null) {
			lblFase = new JLabel("Fase:");
			lblFase.setFont(new Font("Tahoma", Font.PLAIN, 16));
		}
		return lblFase;
	}
	private JLabel getLblFaseAct() {
		if (lblFaseAct == null) {
			lblFaseAct = new JLabel("1");
			lblFaseAct.setFont(new Font("Tahoma", Font.PLAIN, 16));
		}
		return lblFaseAct;
	}
	private JPanel getPanel_7_1() {
		if (panel_7_1 == null) {
			panel_7_1 = new JPanel();
			panel_7_1.setBackground(Color.WHITE);
			panel_7_1.add(getLblNumAcciones());
			panel_7_1.add(getSpinner());
		}
		return panel_7_1;
	}
	private JLabel getLblNumAcciones() {
		if (lblNumAcciones == null) {
			lblNumAcciones = new JLabel("Número de acciones");
			lblNumAcciones.setFont(new Font("Tahoma", Font.PLAIN, 16));
		}
		return lblNumAcciones;
	}
	private JSpinner getSpinner() {
		if (spinner == null) {
			spinner = new JSpinner();
			spinner.setModel(new SpinnerNumberModel(Integer.valueOf(1), Integer.valueOf(1), null, Integer.valueOf(1)));
			spinner.setPreferredSize(new Dimension(50, 20));
		}
		return spinner;
	}
	private JPanel getPanel_3_1() {
		if (panel_3_1 == null) {
			panel_3_1 = new JPanel();
			panel_3_1.setBackground(Color.WHITE);
			panel_3_1.add(getLblAccionesDisp());
			panel_3_1.add(getLblAccionesDispReales());
		}
		return panel_3_1;
	}
	private JLabel getLblAccionesDisp() {
		if (lblAccionesDisp == null) {
			lblAccionesDisp = new JLabel("Acciones Disponibles:");
			lblAccionesDisp.setFont(new Font("Tahoma", Font.PLAIN, 16));
		}
		return lblAccionesDisp;
	}
	private JLabel getLblAccionesDispReales() {
		if (lblAccionesDispReales == null) {
			lblAccionesDispReales = new JLabel("0");
			lblAccionesDispReales.setFont(new Font("Tahoma", Font.PLAIN, 16));
		}
		return lblAccionesDispReales;
	}
	private JPanel getPanel_8_1() {
		if (panel_8_1 == null) {
			panel_8_1 = new JPanel();
			panel_8_1.setLayout(new GridLayout(0, 2, 0, 0));
			panel_8_1.add(getPanel_19());
			panel_8_1.add(getPanel_1_1());
		}
		return panel_8_1;
	}

	
	public boolean comprobarCampo(String cadena) {
		return !cadena.isBlank() && cadena.matches("\\d+");
	}
	
	private JPanel getPanel_15() {
		if (panel_15 == null) {
			panel_15 = new JPanel();
			panel_15.setBackground(Color.WHITE);
			FlowLayout flowLayout = (FlowLayout) panel_15.getLayout();
			flowLayout.setVgap(20);
			flowLayout.setAlignment(FlowLayout.RIGHT);
			panel_15.add(getLblUsuario());
		}
		return panel_15;
		
		
	}
	private JPanel getPanel_16() {
		if (panel_16 == null) {
			panel_16 = new JPanel();
			panel_16.setBackground(Color.WHITE);
			FlowLayout flowLayout = (FlowLayout) panel_16.getLayout();
			flowLayout.setVgap(20);
			flowLayout.setAlignment(FlowLayout.LEFT);
			panel_16.add(getTxtUsuario());
		}
		return panel_16;
	}
	private JPanel getPanel_17() {
		if (panel_17 == null) {
			panel_17 = new JPanel();
			panel_17.setBackground(Color.WHITE);
			FlowLayout flowLayout = (FlowLayout) panel_17.getLayout();
			flowLayout.setVgap(20);
			flowLayout.setAlignment(FlowLayout.RIGHT);
			panel_17.add(getLblContraseña());
		}
		return panel_17;
	}
	private JPanel getPanel_18() {
		if (panel_18 == null) {
			panel_18 = new JPanel();
			panel_18.setBackground(Color.WHITE);
			FlowLayout flowLayout = (FlowLayout) panel_18.getLayout();
			flowLayout.setVgap(20);
			flowLayout.setAlignment(FlowLayout.LEFT);
			panel_18.add(getPasswordField_1());
		}
		return panel_18;
	}
	private JLabel getLblUsuario() {
		if (lblUsuario == null) {
			lblUsuario = new JLabel("Usuario:");
			lblUsuario.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblUsuario;
	}
	private JLabel getLblContraseña() {
		if (lblContraseña == null) {
			lblContraseña = new JLabel("Contraseña");
			lblContraseña.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblContraseña;
	}
	private JTextField getTxtUsuario() {
		if (txtUsuario == null) {
			txtUsuario = new JTextField();
			txtUsuario.setColumns(10);
		}
		return txtUsuario;
	}
	private JPasswordField getPasswordField_1() {
		if (passwordField == null) {
			passwordField = new JPasswordField();
			passwordField.setPreferredSize(new Dimension(100, 20)); 
		}
		return passwordField;
	}
	private JPanel getPanel_19() {
		if (panel == null) {
			panel = new JPanel();
			panel.setBackground(Color.WHITE);
		}
		return panel;
	}
	private JPanel getPanel_1_1() {
		if (panel_1 == null) {
			panel_1 = new JPanel();
			panel_1.setBackground(Color.WHITE);
			panel_1.add(getBtnConfirmarComprar());
			panel_1.add(getBtnSalir2_1());
		}
		return panel_1;
	}
	private JButton getBtnConfirmarComprar() {
		if (btnConfirmarComprar == null) {
			btnConfirmarComprar = new JButton("Comprar");
			btnConfirmarComprar.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					comprar();
				}
			});
			btnConfirmarComprar.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnConfirmarComprar;
	}
	
	private void comprar() {
		if (credencialesService.getUsuarioActual() == null) {
			int value = JOptionPane.showConfirmDialog(contentPane, "¿Está seguro de comprar acciones?\nTendrás que registrarte");
			if (value == JOptionPane.OK_OPTION) {
				CardLayout cl = (CardLayout) (contentPane.getLayout());
			    cl.show(contentPane, "ventanaRegistro");
			}
		}
		else {
			if (suficientesAccionesDisponibles() && tengoSuficienteAcciones()) {
				realizarCompra();
			}
		}
	}

	private void realizarCompra() {
		comprarAcciones();
		facturaService.finalizarCompraAcciones((int)spinner.getValue() * 100);
		getLblAccionesDispReales().setText(""+campañaService.getAccionesDisponibles());
		spinner.setValue(1);
		JOptionPane.showMessageDialog(null, "La compra se ha realizado con éxito", "info", JOptionPane.INFORMATION_MESSAGE);
	}
	
	private void comprarAcciones() {
		int total = (int)spinner.getValue();
		accionesService.comprarAccionesCampaña(campañaService.getCampañaId(), total);
		campañaService.restarAcciones(accionesService.getAccionistaId(), total);
	}
	
	private boolean suficientesAccionesDisponibles() {
		if (campañaService.suficientesAccionesDisponibles(
				(int) spinner.getValue())) {
			return true;
		}
		JOptionPane.showMessageDialog(null, "No hay disponibles tantas acciones", "Error", JOptionPane.ERROR_MESSAGE);
		return false;
	}
	
	private boolean tengoSuficienteAcciones() {
		if (campañaService.suficientesAcciones(accionesService.getAccionistaId(), (int) spinner.getValue())) {
			return true;
		}
		else {
			JOptionPane.showMessageDialog(null, "No puedes comprar más acciones "
					+ "de las que tenias en \n propiedad antes de comenzar la campaña", "Error", JOptionPane.ERROR_MESSAGE);
			return false;
		}
	}
	private JButton getBtnSalir2_1() {
		if (btnSalir2_1 == null) {
			btnSalir2_1 = new JButton("Salir");
			btnSalir2_1.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					dispose();
				}
			});
			btnSalir2_1.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnSalir2_1;
	}
	private JButton getBtnCancelar() {
		if (btnCancelar == null) {
			btnCancelar = new JButton("Cancelar");
			btnCancelar.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnCancelar;
	}
}
