package ips.ui.noticias;


import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import ips.model.Noticia;

public class SwingVerNoticia extends JFrame {

	private Noticia n;
	private SwingMostrarNoticias sw;
	private SwingPanelNoticia panelNoticia;
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JPanel pnBotonera;
	private JButton btSalir;
	private JLabel lbEspacio;

	/**
	 * Create the frame.
	 */
	public SwingVerNoticia(Noticia n, SwingMostrarNoticias sw) {
		setTitle("Innovazione Progretti Sportiva : Ver noticias");
		setIconImage(Toolkit.getDefaultToolkit().getImage(SwingVerNoticia.class.getResource("/ips/img/logo.png")));
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				salir();
			}
		});
		this.n=n;
		this.sw=sw;
		sw.setVisible(false);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 749, 401);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		contentPane.add(getPanelNoticia(), BorderLayout.CENTER);
		contentPane.add(getPnBotonera(), BorderLayout.SOUTH);
	}

	
	
	private SwingPanelNoticia getPanelNoticia() {
		if(panelNoticia == null) {
			panelNoticia = new SwingPanelNoticia(n.getTitulo(), n.getContenido(), n.getImagen(), false);
		}
		return panelNoticia;
	}
	
	

	private JPanel getPnBotonera() {
		if (pnBotonera == null) {
			pnBotonera = new JPanel();
			pnBotonera.setLayout(new GridLayout(1, 0, 0, 0));
			pnBotonera.add(getLbEspacio());
			pnBotonera.add(getBtSalir());
		}
		return pnBotonera;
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
		if (value == JOptionPane.OK_OPTION) {
			this.dispose();
			sw.setVisible(true);
			sw.inicializar();
		}
	}
	private JLabel getLbEspacio() {
		if (lbEspacio == null) {
			lbEspacio = new JLabel("");
		}
		return lbEspacio;
	}
}
