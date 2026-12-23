package ips.ui.sesion;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.WindowConstants;
import javax.swing.border.EmptyBorder;

import ips.model.Credenciales;
import ips.service.AccionesService;
import ips.service.CampañaService;
import ips.service.CredencialesService;
import ips.service.EconomiaService;
import ips.service.EmpleadosService;
import ips.service.EntradasService;
import ips.service.EstadisticasService;
import ips.service.FacturaService;
import ips.service.NoticiasService;
import ips.service.PartidosService;
import ips.service.TiendaService;
import ips.service.UsuariosService;
import ips.util.LoggerUtil;

public class SwingInicio extends JFrame {

    private static final long serialVersionUID = 1L;
    private final JPanel contentPanel = new JPanel();
    private JPanel panelEmpresa;
    private JPanel panelPaneles;
    private JPanel panelPortada;
    private JPanel panelDatos;
    private JButton btnLogIn;
    private JButton btnNotLog;
    private JLabel lblIcono;
    private JLabel lblEmpresa;
    private CardLayout layout;
    private JLabel lblNombreUsuario;
    private JTextField txtNombreUsuario;
    private JLabel lblContrasena;
    private JPasswordField txtContrasena;
    private JButton btnAtras;
    private JButton btnIniciarSesion;
    private CredencialesService service;
	private EmpleadosService empleadosService;
	private TiendaService tiendaService;
	private FacturaService facturaService;
	private CampañaService campañaService;
	private NoticiasService noticiasService;
	private EntradasService entradasService;
	private UsuariosService userService;
	private AccionesService accionesService;
	private PartidosService partidosService;
	private EconomiaService economiaService;
	private EstadisticasService estadisticasService;
    public void run() {
        setVisible(true);
    }

    public SwingInicio() {
        setTitle("Innovazione Progretti Sportiva España");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 300);
        setIconImage(Toolkit.getDefaultToolkit().getImage(SwingVentanaAministrador.class.getResource("/ips/img/logo.png")));
        getContentPane().setLayout(new BorderLayout());
        
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        getContentPane().add(contentPanel, BorderLayout.CENTER);
        contentPanel.setLayout(new BorderLayout(0, 0));
        contentPanel.add(getPanelEmpresa(), BorderLayout.NORTH);
        contentPanel.add(getPanelPaneles(), BorderLayout.CENTER);
        
        setLocationRelativeTo(null);
         
        empleadosService = new EmpleadosService();
        tiendaService = new TiendaService();
        facturaService = new FacturaService();
        campañaService = new CampañaService();
        noticiasService = new NoticiasService();
        entradasService = new EntradasService();
        accionesService = new AccionesService();
        userService = new UsuariosService();
        partidosService = new PartidosService();
        service = new CredencialesService();
        economiaService = new EconomiaService();
        estadisticasService = new EstadisticasService();
       
    }

    /////////////////////////////////////////////////////////////////
    private void iniciarSesion() {
    	service.reset(); 
        String nombreUsuario = getTxtNombreUsuario().getText().trim();
        String contrasena = new String(getTxtContrasena().getPassword()).trim();
        Credenciales c = service.inicioSesion(nombreUsuario, contrasena);
        if (c != null) { 
        	LoggerUtil.setUsuario(nombreUsuario);
            procesar(c.getRol());
        }else if(service.verificar(nombreUsuario)) {
            JOptionPane.showMessageDialog(SwingInicio.this, "El campo de contraseña no coincide.\nCompruebe la contraseña introducida", "Info", JOptionPane.INFORMATION_MESSAGE);

        }
        else {
            JOptionPane.showMessageDialog(SwingInicio.this, "Este usuario no esta registrado.\nCompruebe la informacion introducida", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void procesar(String rol) {
        switch (rol) {
            case "Administrador":
                new SwingVentanaAministrador(this.partidosService,this,service, empleadosService, tiendaService, facturaService, campañaService, noticiasService, entradasService, accionesService, userService,economiaService, estadisticasService).run();
                this.setVisible(false);
                break;
            case "Gerente":
            	new SwingVentanaGerente(this,service, empleadosService, tiendaService, facturaService, campañaService, noticiasService, entradasService, accionesService, userService,economiaService, partidosService,estadisticasService).run();
                this.setVisible(false);
                break;
            case "Director deportivo":
            	new SwingVentanaDirectorDeportivo(this,service, empleadosService, tiendaService, facturaService, campañaService, noticiasService, entradasService, accionesService, userService).run();
                this.setVisible(false);
                break;
            case "Medico":
            	new SwingVentanaMedico(this,service, tiendaService, facturaService, campañaService, noticiasService, entradasService, accionesService, userService, empleadosService, partidosService).run();
                this.setVisible(false);
                break;
            case "Accionista":
            	new SwingVentanaAccionista(this,service, tiendaService, facturaService, campañaService, noticiasService, entradasService, accionesService, userService).run();
                this.setVisible(false);
                break;
            case "Entrenador":
            	new SwingVentanaEntrenador(this,service, empleadosService, tiendaService, facturaService, campañaService, noticiasService, entradasService, accionesService, userService).run();
                this.setVisible(false);
                break;
            case "Director de comunicaciones":
            	new SwingVentanaDirectorComunicaciones(this,service, empleadosService, tiendaService, facturaService, campañaService, noticiasService, entradasService, accionesService, userService).run();
                this.setVisible(false);
                break;
            case "Gestor de instalaciones":
            	new SwingVentanaGestorInstalaciones(this,service, empleadosService, tiendaService, facturaService, campañaService, noticiasService, entradasService, accionesService, userService).run();
                this.setVisible(false);
                break;
            default:
            	service.reset();
                new SwingVentanaSinUsuario(this,service, tiendaService, facturaService, campañaService, noticiasService, entradasService, accionesService, userService).run();
                this.setVisible(false);
                break;
        }
    }

    /////////////////////////////////////////////////////////////////

    private JPanel getPanelEmpresa() {
        if (panelEmpresa == null) {
            panelEmpresa = new JPanel();
            panelEmpresa.setBackground(Color.WHITE);
            panelEmpresa.setLayout(new BoxLayout(panelEmpresa, BoxLayout.X_AXIS));
            panelEmpresa.add(getLblIcono());
            panelEmpresa.add(getLblEmpresa());
        }
        return panelEmpresa;
    }

    private JPanel getPanelPaneles() {
        if (panelPaneles == null) {
            panelPaneles = new JPanel();
            panelPaneles.setBackground(Color.WHITE);

            layout = new CardLayout();
            panelPaneles.setLayout(layout);

            panelPaneles.add(getPanelPortada(), "portada");
            panelPaneles.add(getPanelDatos(), "datos");
        }
        return panelPaneles;
    }

    private JPanel getPanelPortada() {
        if (panelPortada == null) {
            panelPortada = new JPanel();
            panelPortada.setBackground(Color.WHITE);
            panelPortada.setLayout(new GridBagLayout());
            GridBagConstraints gbcLogin = new GridBagConstraints();
            gbcLogin.fill = GridBagConstraints.BOTH;
            gbcLogin.insets = new Insets(10, 10, 10, 10);
            gbcLogin.gridx = 0;
            gbcLogin.gridy = 0;
            gbcLogin.anchor = GridBagConstraints.CENTER;
            panelPortada.add(getBtnLogIn(), gbcLogin);
            GridBagConstraints gbcNotLog = new GridBagConstraints();
            gbcNotLog.fill = GridBagConstraints.BOTH;
            gbcNotLog.insets = new Insets(10, 10, 10, 10);
            gbcNotLog.gridx = 0;
            gbcNotLog.gridy = 1;
            gbcNotLog.anchor = GridBagConstraints.CENTER;
            panelPortada.add(getBtnNotLog(), gbcNotLog);
        }
        return panelPortada;
    }

    private JPanel getPanelDatos() {
        if (panelDatos == null) {
            panelDatos = new JPanel();
            panelDatos.setBackground(Color.WHITE);
            panelDatos.setLayout(new GridBagLayout());

            GridBagConstraints gbcLblUsuario = new GridBagConstraints();
            gbcLblUsuario.insets = new Insets(5, 5, 5, 5);
            gbcLblUsuario.fill = GridBagConstraints.BOTH;
            gbcLblUsuario.gridx = 0;
            gbcLblUsuario.gridy = 0;
            panelDatos.add(getLblNombreUsuario(), gbcLblUsuario);

            GridBagConstraints gbcTxtUsuario = new GridBagConstraints();
            gbcTxtUsuario.fill = GridBagConstraints.BOTH;
            gbcTxtUsuario.insets = new Insets(5, 5, 10, 5);
            gbcTxtUsuario.gridx = 1;
            panelDatos.add(getTxtNombreUsuario(), gbcTxtUsuario);

            GridBagConstraints gbcLblContrasena = new GridBagConstraints();
            gbcLblContrasena.fill = GridBagConstraints.VERTICAL;
            gbcLblContrasena.insets = new Insets(5, 5, 5, 5);
            gbcLblContrasena.gridx = 0;
            gbcLblContrasena.gridy = 1;
            panelDatos.add(getLblContrasena(), gbcLblContrasena);

            GridBagConstraints gbcTxtContrasena = new GridBagConstraints();
            gbcTxtContrasena.fill = GridBagConstraints.VERTICAL;
            gbcTxtContrasena.insets = new Insets(5, 5, 10, 5);
            gbcTxtContrasena.gridx = 1;
            panelDatos.add(getTxtContrasena(), gbcTxtContrasena);

            GridBagConstraints gbcBtnAtras = new GridBagConstraints();
            gbcBtnAtras.fill = GridBagConstraints.BOTH;
            gbcBtnAtras.insets = new Insets(10, 5, 5, 5);
            gbcBtnAtras.gridx = 0;
            gbcBtnAtras.gridy = 2;
            panelDatos.add(getBtnAtras(), gbcBtnAtras);

            GridBagConstraints gbcBtnIniciar = new GridBagConstraints();
            gbcBtnIniciar.fill = GridBagConstraints.BOTH;
            gbcBtnIniciar.insets = new Insets(10, 5, 5, 5);
            gbcBtnIniciar.gridx = 1;
            panelDatos.add(getBtnIniciarSesion(), gbcBtnIniciar);
        }
        return panelDatos;
    }

    private JButton getBtnLogIn() {
        if (btnLogIn == null) {
            btnLogIn = new JButton("Iniciar Sesion");
            btnLogIn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    layout.show(panelPaneles, "datos");
                    getTxtContrasena().setText("");
                    getTxtNombreUsuario().setText("");
                    getTxtNombreUsuario().requestFocusInWindow();
                }
            });
            btnLogIn.setToolTipText("Inicia sesión en la aplicación para disponer de tus funciones reservadas.");
        }
        return btnLogIn;
    }

    private JButton getBtnNotLog() {
        if (btnNotLog == null) {
            btnNotLog = new JButton("Entrar sin iniciar sesion");
            btnNotLog.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                	LoggerUtil.setUsuario(LoggerUtil.DEFAULT_USER);
                    procesar("no-rol");
                }
            });
            btnNotLog.setToolTipText("No inicies sesion y disfruta de las funciones comunes de la aplicacion.");
        }
        return btnNotLog;
    }

    private JLabel getLblIcono() {
        if (lblIcono == null) {
            lblIcono = new JLabel("");
            lblIcono.setToolTipText("Icono con derechos reservados");
            lblIcono.setIcon(new ImageIcon(SwingInicio.class.getResource("/ips/img/logoPqn.png")));
            lblIcono.setBorder(new EmptyBorder(0, 0, 0, 10));
        }
        return lblIcono;
    }

    private JLabel getLblEmpresa() {
        if (lblEmpresa == null) {
            lblEmpresa = new JLabel("Innovazione Progretti Sportiva");
            lblEmpresa.setFont(new Font("Arial Black", Font.BOLD, 17));
        }
        return lblEmpresa;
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

    private JButton getBtnAtras() {
        if (btnAtras == null) {
            btnAtras = new JButton("Atrás");
            btnAtras.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    layout.show(panelPaneles, "portada");
                }
            });
        }
        return btnAtras;
    }

    private JButton getBtnIniciarSesion() {
        if (btnIniciarSesion == null) {
            btnIniciarSesion = new JButton("Iniciar sesión");

            btnIniciarSesion.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    String nombreUsuario = getTxtNombreUsuario().getText().trim();
                    String contrasena = new String(getTxtContrasena().getPassword()).trim();
                    if (nombreUsuario.isEmpty() && contrasena.isEmpty()) {
                        JOptionPane.showMessageDialog(SwingInicio.this, "Debes rellenar la informacion para iniciar sesion.", "Error", JOptionPane.ERROR_MESSAGE);
                    } else if (nombreUsuario.isEmpty()) {
                        JOptionPane.showMessageDialog(SwingInicio.this, "El campo de nombre de usuario no puede estar vacío.", "Error", JOptionPane.ERROR_MESSAGE);
                    } else if (contrasena.isEmpty()) {
                        JOptionPane.showMessageDialog(SwingInicio.this, "El campo de contraseña no puede estar vacío.", "Error", JOptionPane.ERROR_MESSAGE);
                    } else {
                        iniciarSesion();
                    }
                }
            });

            getTxtNombreUsuario().addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                        btnIniciarSesion.doClick(); 
                    }
                }
            });

            getTxtContrasena().addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                        btnIniciarSesion.doClick(); 
                    }
                }
            });
        }
        return btnIniciarSesion;
    }

}
