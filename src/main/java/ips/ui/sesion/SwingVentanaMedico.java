package ips.ui.sesion;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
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
import ips.service.EmpleadosService;
import ips.service.EntradasService;
import ips.service.FacturaService;
import ips.service.NoticiasService;
import ips.service.PartidosService;
import ips.service.TiendaService;
import ips.service.UsuariosService;
import ips.ui.acciones.SwingComprarCampaña;
import ips.ui.entradas.SwingCompraAbonos;
import ips.ui.entradas.SwingCompraEntradas;
import ips.ui.medico.SwingRegistrarLesion;
import ips.ui.medico.SwingVisActMedico;
import ips.ui.noticias.SwingMostrarNoticias;
import ips.ui.tienda.SwingTienda;

public class SwingVentanaMedico extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JPanel panelBotonesGestion;
    private TiendaService tiendaService;
    private FacturaService facturaService;
    private CampañaService campañaService;
    private NoticiasService noticiasService;
    private EntradasService entradasService;
    private PartidosService partidosService;
    private JLabel lbTitulo;
    private AccionesService accionesService;
    private UsuariosService userService;
    private JPanel panelBotonesMenu;
    private JButton btnSalirAInicio;
    private CredencialesService service;
    private JPanel panelTodosBotones;
    private JPanel panelGestion;
    private JPanel panelGeneral;
    private JLabel lblSubTitulo;
    private JPanel panelBotonesGeneral;
	private SwingInicio swingInicio;
	private EmpleadosService empleadosService;

    /**
     * Create the frame.
     * @param swingInicio 
     * @param service 
     * @param partidosService 
     */
    public SwingVentanaMedico(SwingInicio swingInicio, CredencialesService service, TiendaService tienda, FacturaService factura,
    		CampañaService campaña, NoticiasService noticias, EntradasService entradas, AccionesService acciones, UsuariosService user,
    		EmpleadosService empleados, PartidosService partidosService) {
    	empleadosService = empleados;
    	tiendaService = tienda;
        facturaService = factura;
        campañaService = campaña;
        noticiasService = noticias;
        entradasService = entradas;
        accionesService = acciones;
        this.partidosService = partidosService;
        
        userService = user;
        this.service = service;
        this.swingInicio = swingInicio;

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 1200, 400);
        setIconImage(Toolkit.getDefaultToolkit().getImage(SwingVentanaMedico.class.getResource("/ips/img/logo.png")));
        setTitle("Innovazione Progretti Sportiva España : Menu "+service.getUsuarioActual().getUsername());

        contentPane = new JPanel(new BorderLayout(10, 10));
        contentPane.setBackground(Color.WHITE);
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);

        contentPane.add(getPanelBotonesMenu(), BorderLayout.SOUTH);
        contentPane.add(getPanelTodosBotones(), BorderLayout.CENTER);

        setLocationRelativeTo(null); 
    }

	public void run() {
        this.setVisible(true);
    }

    private JPanel getPanelTodosBotones() {
        if (panelTodosBotones == null) {
            panelTodosBotones = new JPanel();
            panelTodosBotones.setLayout(new BoxLayout(panelTodosBotones, BoxLayout.Y_AXIS));

            panelTodosBotones.add(getPanelGestion());
            panelTodosBotones.add(getPanelGeneral());
        }
        return panelTodosBotones;
    }

    private JPanel getPanelGestion() {
        if (panelGestion == null) {
            panelGestion = new JPanel();
            panelGestion.setBackground(new Color(255, 255, 255));
            panelGestion.setLayout(new BorderLayout(0, 0));
            panelGestion.add(getLbTitulo(), BorderLayout.NORTH);
            panelGestion.add(getPanelBotonesGestion());
        }
        return panelGestion;
    }

    private JPanel getPanelGeneral() {
        if (panelGeneral == null) {
            panelGeneral = new JPanel();
            panelGeneral.setBackground(Color.WHITE);
            panelGeneral.setLayout(new BorderLayout(0, 0));
            panelGeneral.add(getLblSubTitulo(), BorderLayout.NORTH);
            panelGeneral.add(getPanelBotonesGeneral());
        }
        return panelGeneral;
    }

    private JLabel getLbTitulo() {
        if (lbTitulo == null) {
            lbTitulo = new JLabel("Menú de Gestión del Sistema", SwingConstants.CENTER);
            lbTitulo.setBackground(new Color(255, 255, 255));
            lbTitulo.setFont(new Font("Arial", Font.BOLD, 24));
        }
        return lbTitulo;
    }

    private JPanel getPanelBotonesGestion() {
        if (panelBotonesGestion == null) {
            panelBotonesGestion = new JPanel(new GridLayout(4, 3, 10, 10));
            panelBotonesGestion.setBackground(Color.WHITE);
            panelBotonesGestion.setBorder(new EmptyBorder(10, 10, 10, 10));
            panelBotonesGestion.add(createButton("Visualizar y Actualizar Lesiones", e -> new SwingVisActMedico(userService,empleadosService, service).setVisible(true),Color.orange ));
            panelBotonesGestion.add(createButton("Registrar Lesiones", e -> new SwingRegistrarLesion(partidosService).setVisible(true),Color.orange ));
            }
        return panelBotonesGestion;
    }

    private JButton createButton(String text, ActionListener action, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial Black", Font.BOLD, 12));
        button.setBorder(new LineBorder(color, 2));
        button.addActionListener(action);
        return button;
    }

    private Component createButtonGeneral(String text, ActionListener action, Color color) {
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
                    end();
                }
            });
        }
        return btnSalirAInicio;
    }
    
	private void end() {
		swingInicio.run();
        this.service = null;
        dispose();
	}

    private JLabel getLblSubTitulo() {
        if (lblSubTitulo == null) {
            lblSubTitulo = new JLabel("Centro de actividades");
            lblSubTitulo.setHorizontalAlignment(SwingConstants.CENTER);
            lblSubTitulo.setFont(new Font("Arial", Font.BOLD, 24));
        }
        return lblSubTitulo;
    }

    private JPanel getPanelBotonesGeneral() {
        if (panelBotonesGeneral == null) {
            panelBotonesGeneral = new JPanel(new GridLayout(4, 3, 10, 10));
            panelBotonesGeneral.setBackground(Color.WHITE);
            panelBotonesGeneral.setBorder(new EmptyBorder(10, 10, 10, 10));
            panelBotonesGeneral.add(createButtonGeneral("Comprar Entradas", e -> new SwingCompraEntradas(entradasService).setVisible(true), Color.red));
            panelBotonesGeneral.add(createButtonGeneral("Tienda", e -> new SwingTienda(tiendaService, facturaService).setVisible(true), Color.orange));
            panelBotonesGeneral.add(createButtonGeneral("Acciones de Campañas", e -> new SwingComprarCampaña(service, userService, campañaService, accionesService, facturaService), Color.orange));
            panelBotonesGeneral.add(createButtonGeneral("Mostrar noticias", e -> new SwingMostrarNoticias(noticiasService).setVisible(true), Color.green));
            panelBotonesGeneral.add(createButtonGeneral("Abonos", e -> new SwingCompraAbonos(entradasService).setVisible(true), Color.red));
        }
        return panelBotonesGeneral;
    }
}
