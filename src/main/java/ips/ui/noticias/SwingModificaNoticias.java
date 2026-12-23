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
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import ips.model.Noticia;
import ips.util.Util;

public class SwingModificaNoticias extends JFrame {

	private Noticia n;
	private SwingCrearNoticias sw;
	private SwingPanelNoticia panelNoticia;
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JPanel pnBotonera;
	private JButton btGuardar;
	private JPanel pnSubBotonera;
	private JButton btSalir;
	private JButton btEliminarImagen;

	/**
	 * Create the frame.
	 */
	public SwingModificaNoticias(Noticia n, SwingCrearNoticias sw) {
		setTitle("Innovazione Progretti Sportiva : Modifica Noticias");
		setIconImage(Toolkit.getDefaultToolkit().getImage(SwingModificaNoticias.class.getResource("/ips/img/logo.png")));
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
			panelNoticia = new SwingPanelNoticia(n.getTitulo(), n.getContenido(), n.getImagen(), true);
		}
		return panelNoticia;
	}
	
	

	private JPanel getPnBotonera() {
		if (pnBotonera == null) {
			pnBotonera = new JPanel();
			pnBotonera.setLayout(new GridLayout(1, 0, 0, 0));
			pnBotonera.add(getBtGuardar());
			pnBotonera.add(getPnSubBotonera());
		}
		return pnBotonera;
	}
	private JButton getBtGuardar() {
		if (btGuardar == null) {
			btGuardar = new JButton("Añadir");
			btGuardar.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					updateNoticia();
				}

				
			});
			
		}
		return btGuardar;
	}
	
	private void updateNoticia() {
		if(comprobarDatos()) {
			sw.getService().updateNoticia(n);
			JOptionPane.showMessageDialog(contentPane, "¡Noticia actualizada!");
			dispose();
			sw.inicializar();
			sw.setVisible(true);
		}
	}
	
	private boolean comprobarDatos() {
		if(Util.vacioOBlanco(getPanelNoticia().getTitulo())) {
			JOptionPane.showMessageDialog(contentPane, "ERROR\nLa noticia debe de tener un titulo", "ËRROR" ,JOptionPane.ERROR_MESSAGE);
			return false;
		}
		if(Util.vacioOBlanco(getPanelNoticia().getContenido())) {
			JOptionPane.showMessageDialog(contentPane, "ERROR\nLa noticia debe de tener un contenido", "ËRROR" ,JOptionPane.ERROR_MESSAGE);
			return false;
		}
		n.setTitulo(getPanelNoticia().getTitulo());
		n.setImagen(getPanelNoticia().getImagen());
		n.setContenido(getPanelNoticia().getContenido());
		return true;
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
	private JPanel getPnSubBotonera() {
		if (pnSubBotonera == null) {
			pnSubBotonera = new JPanel();
			pnSubBotonera.setLayout(new GridLayout(1, 2, 0, 0));
			pnSubBotonera.add(getBtEliminarImagen());
			pnSubBotonera.add(getBtSalir());
		}
		return pnSubBotonera;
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
	private JButton getBtEliminarImagen() {
		if (btEliminarImagen == null) {
			btEliminarImagen = new JButton("Eliminar Imagen");
			btEliminarImagen.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					eliminarImagen();
				}

				
			});
		}
		return btEliminarImagen;
	}
	
	private void eliminarImagen() {
		int value = JOptionPane.showConfirmDialog(contentPane, "¿Está seguro de eliminar la imagen actual?");
		if (value == JOptionPane.OK_OPTION) {
			this.panelNoticia.eliminarImagen();
		}
		
	}
}
