package ips.ui.entradas;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import ips.service.EntradasService;
import ips.ui.sesion.SwingVentanaAministrador;

public class SwingPagoSuplemento extends JFrame {

    private static final long serialVersionUID = 1L;
    
    private EntradasService serviceManager;
    private JPanel contentPane;
    private JLabel lblPartido;
    private JLabel lblPartidoInfo;
    private JLabel lblPrecio;
    private JLabel lblPrecioNum;
    private JButton btnPagar;
    private SwingCompraAbonos swingCompraAbonos;

    public SwingPagoSuplemento(EntradasService serviceManager, SwingCompraAbonos swingCompraAbonos) {
        this.serviceManager = serviceManager;
        this.swingCompraAbonos = swingCompraAbonos;
        setTitle("Pago suplemento");
        getContentPane().setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        contentPane = new JPanel();
        contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		

		setContentPane(contentPane);
		setSize(465, 161);
		
		contentPane.add(getPanelPartido(), BorderLayout.NORTH);
		contentPane.add(getPanelPrecio(), BorderLayout.CENTER);
		contentPane.add(getPanelBoton(), BorderLayout.SOUTH);
	
        setLocationRelativeTo(null); 
        
        setIconImage(
				Toolkit.getDefaultToolkit().getImage(SwingVentanaAministrador.class.getResource("/ips/img/logo.png")));
		setTitle("Innovazione Progretti Sportiva España : Abono : Pagar Suplemento");
    }
    
    private JPanel getPanelPartido() {
        JPanel panelPartido = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelPartido.setBackground(Color.WHITE);
        panelPartido.add(getLblPartido());
        panelPartido.add(getLblPartidoInfo());
        return panelPartido;
    }
    
    private JPanel getPanelPrecio() {
        JPanel panelPrecio = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelPrecio.setBackground(Color.WHITE);
        panelPrecio.add(getLblPrecio());
        panelPrecio.add(getLblPrecioNum());
        return panelPrecio;
    }
    
    private JPanel getPanelBoton() {
        JPanel panelBoton = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelBoton.setBackground(Color.WHITE);
        panelBoton.add(getBtnPagar());
        return panelBoton;
    }

    private JLabel getLblPartido() {
        if (lblPartido == null) {
            lblPartido = new JLabel("Siguiente partido: ");
        }
        return lblPartido;
    }

    private JLabel getLblPartidoInfo() {
        if (lblPartidoInfo == null) {
            lblPartidoInfo = new JLabel(serviceManager.getSiguientePartido());
        }
        return lblPartidoInfo;
    }

    private JLabel getLblPrecio() {
        if (lblPrecio == null) {
            lblPrecio = new JLabel("Precio: ");
        }
        return lblPrecio;
    }

    private JLabel getLblPrecioNum() {
        if (lblPrecioNum == null) {
            lblPrecioNum = new JLabel("" + serviceManager.getPrecioSuplemento());
        }
        return lblPrecioNum;
    }

    private JButton getBtnPagar() {
        if (btnPagar == null) {
            btnPagar = new JButton("Efectuar pago");
            btnPagar.addActionListener(new ActionListener() {
                @Override
				public void actionPerformed(ActionEvent e) {
                    pagarSuplemento();
                }
            });
        }
        return btnPagar;
    }
    
    private void pagarSuplemento() {
        serviceManager.pagarSuplemento();
        JOptionPane.showMessageDialog(this, "El pago ha sido completado", "Operación completada", JOptionPane.PLAIN_MESSAGE);
        swingCompraAbonos.ocultarSuplemento();
        dispose();
    }
}
