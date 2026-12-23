package ips.ui.sesion;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import ips.service.AccionesService;
import ips.service.CampañaService;
import ips.service.CredencialesService;
import ips.service.EntradasService;
import ips.service.FacturaService;
import ips.service.NoticiasService;
import ips.service.TiendaService;
import ips.service.UsuariosService;
import ips.ui.acciones.SwingComprarCampaña;
import ips.ui.entradas.SwingCompraAbonos;
import ips.ui.entradas.SwingCompraEntradas;
import ips.ui.noticias.SwingMostrarNoticias;
import ips.ui.tienda.SwingTienda;

public class SwingVentanaSinUsuario extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JPanel panelBotones;
	private TiendaService tiendaService;
	private FacturaService facturaService;
	private CampañaService campañaService;
	private NoticiasService noticiasService;
	private EntradasService entradasService;
	private JLabel lbTitulo;
	private AccionesService accionesService;
	private UsuariosService userService; 
	private CredencialesService service;
	private JPanel panelBotonesMenu;
	private JButton btnSalirAInicio;
	private SwingInicio swingInicio;
	/**
	 * Create the frame.
	 * @param swingInicio 
	 * @param service 
	 * @param userService2 
	 * @param accionesService2 
	 * @param entradasService2 
	 * @param noticiasService2 
	 * @param campañaService2 
	 * @param facturaService2 
	 * @param tiendaService2 
	 * @param empleadosService 
	 */
	public SwingVentanaSinUsuario(SwingInicio swingInicio, CredencialesService service, TiendaService tienda, FacturaService factura,
    		CampañaService campaña, NoticiasService noticias, EntradasService entradas, AccionesService acciones, UsuariosService user) {
		tiendaService = tienda;
        facturaService = factura;
        campañaService = campaña;
        noticiasService = noticias;
        entradasService = entradas;
        accionesService = acciones;
        userService = user;
		this.service = service;
		this.swingInicio = swingInicio;
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1200, 400);
		setIconImage(Toolkit.getDefaultToolkit().getImage(SwingVentanaSinUsuario.class.getResource("/ips/img/logo.png")));
		setTitle("Innovazione Progretti Sportiva España : Menu invitado");

		contentPane = new JPanel(new BorderLayout(10, 10));
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
		setContentPane(contentPane);

		contentPane.add(getLbTitulo(), BorderLayout.NORTH);
		contentPane.add(getPanelBotones(), BorderLayout.CENTER);
		contentPane.add(getPanelBotonesMenu(), BorderLayout.SOUTH);
		
		setLocationRelativeTo(null); 
	}

	public void run() {
		this.setVisible(true);
	}

	private JLabel getLbTitulo() {
		if (lbTitulo == null) {
			lbTitulo = new JLabel("Centro de Actividades", SwingConstants.CENTER);
			lbTitulo.setFont(new Font("Arial", Font.BOLD, 24));
		}
		return lbTitulo;
	}
	
	private JPanel getPanelBotones() {
		if (panelBotones == null) {
			panelBotones = new JPanel(new GridLayout(4, 3, 10, 10));
			panelBotones.setBackground(Color.WHITE);
			panelBotones.setBorder(new EmptyBorder(10, 10, 10, 10));
			panelBotones.add(createButton("Comprar Entradas", e -> new SwingCompraEntradas(entradasService).setVisible(true), Color.red));
			panelBotones.add(createButton("Tienda", e -> new SwingTienda(tiendaService, facturaService).setVisible(true), Color.orange));
			panelBotones.add(createButton("Acciones de Campañas", e -> new SwingComprarCampaña(service, userService, campañaService, accionesService, facturaService), Color.orange));
			panelBotones.add(createButton("Mostrar noticias", e -> new SwingMostrarNoticias(noticiasService).setVisible(true), Color.green));
			panelBotones.add(createButton("Abonos", e -> new SwingCompraAbonos(entradasService).setVisible(true), Color.red));
		}
		return panelBotones;
	}
	
	private JButton createButton(String text, ActionListener action,Color color) {
		JButton button = new JButton(text);
		button.setFont(new Font("Arial Black", Font.BOLD, 12));
		button.setBorder(new LineBorder(color, 2));
		button.addActionListener(action);
		return button;
	} 
	private JPanel getPanelBotonesMenu() {
		if (panelBotonesMenu == null) {
			panelBotonesMenu = new JPanel();
			panelBotonesMenu.setBackground(new Color(255, 255, 255));
			panelBotonesMenu.setLayout(new BoxLayout(panelBotonesMenu, BoxLayout.X_AXIS));
			panelBotonesMenu.add(getBtnSalirAInicio());
		}
		return panelBotonesMenu;
	}
	private JButton getBtnSalirAInicio() {
		if (btnSalirAInicio == null) {
			btnSalirAInicio = new JButton("Volver al inicio");
			btnSalirAInicio.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					swingInicio.run();
					dispose();
				}
			});
		}
		return btnSalirAInicio;
	}
}