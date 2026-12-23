package ips.ui.noticias;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ScrollPaneConstants;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;

import ips.model.Noticia;

public class SwingPanelNoticia extends JPanel {

	private String titulo;
	private String contenido;
	private String imagen;
	private boolean editable;
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel pnCentral;
	private JPanel pnTitulo;
	private JTextField txTitulo;
	private JScrollPane scrollPane;
	private JTextArea txContenido;
	private JPanel pnImagen;
	private JLabel lbImagen;

	/**
	 * Create the panel.
	 */
	public SwingPanelNoticia(String titulo, String contenido, String imagen, boolean editable) {
		this.titulo = titulo;
		this.contenido = contenido;
		this.imagen = imagen;
		this.editable=editable;
		setBackground(Color.WHITE);
		setLayout(new BorderLayout(10, 10));
		add(getPnCentral(), BorderLayout.CENTER);
		add(getPnTitulo(), BorderLayout.NORTH);

	}
	
	public String getTitulo() {
		return getLbTitulo().getText();
	}
	
	public String getContenido() {
		return getTxContenido().getText();
	}
	
	public String getImagen() {
		return getLbImagen().getName();
	}
	
	private JPanel getPnCentral() {
		if (pnCentral == null) {
			pnCentral = new JPanel();
			pnCentral.setBackground(Color.WHITE);
			pnCentral.setLayout(new GridLayout(0, 2, 10, 10));
			pnCentral.add(getScrollPane());
			pnCentral.add(getPnImagen());
		}
		return pnCentral;
	}
	private JPanel getPnTitulo() {
		if (pnTitulo == null) {
			pnTitulo = new JPanel();
			pnTitulo.setBackground(Color.WHITE);
			pnTitulo.add(getLbTitulo());
		}
		return pnTitulo;
	}
	private JTextField getLbTitulo() {
		if (txTitulo == null) {
			txTitulo = new JTextField(this.titulo);
			txTitulo.setFont(new Font("Arial Black", Font.BOLD, 15));
			txTitulo.setBorder(new LineBorder(new Color(171, 173, 179)));
			txTitulo.setEditable(editable);
		}
		return txTitulo;
	}

	private JScrollPane getScrollPane() {
		if (scrollPane == null) {
			scrollPane = new JScrollPane();
			scrollPane.setBorder(new LineBorder(Color.BLACK, 1, true));
			scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
			scrollPane.setViewportView(getTxContenido());
		}
		return scrollPane;
	}
	private JTextArea getTxContenido() {
		if (txContenido == null) {
			txContenido = new JTextArea();
			txContenido.setFont(new Font("Arial", Font.PLAIN, 14));
			txContenido.setLineWrap(true);
			txContenido.setText(contenido);
			txContenido.setEditable(editable);
		}
		return txContenido;
	}
	private JPanel getPnImagen() {
		if (pnImagen == null) {
			pnImagen = new JPanel();
			pnImagen.setForeground(Color.WHITE);
			pnImagen.setLayout(new BorderLayout(0, 0));
			pnImagen.add(getLbImagen());
		}
		return pnImagen;
	}
	
	private void escogerImagen() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Image files", "jpg", "jpeg", "png", "gif"));

        int returnValue = fileChooser.showOpenDialog(this);
        if (returnValue == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            pintarImagen(selectedFile.getAbsolutePath());
        }
        else {
        	getLbImagen().setText("Not Image");
        }
						
	}
	
	public void pintarImagen(String imagePath) {
	    try {
	        getLbImagen().setName(imagePath);
	        BufferedImage originalImage = ImageIO.read(new File(imagePath));
	        
	        if (originalImage == null) throw new IOException();
	        getLbImagen().setText("");
	        escalarImagen(originalImage);

	        addComponentListener(new ComponentAdapter() {
	            @Override
	            public void componentResized(ComponentEvent e) {
	                escalarImagen(originalImage);
	            }
	        });
	    } catch (IOException e) {
	        getLbImagen().setText("Not Image");
	    }
	}

	private void escalarImagen(BufferedImage originalImage) {
	    int labelWidth = getLbImagen().getWidth();
	    int labelHeight = getLbImagen().getHeight();
	    
	    if (labelWidth > 0 && labelHeight > 0) {
	        double aspectRatio = (double) originalImage.getWidth() / originalImage.getHeight();
	        int newWidth, newHeight;

	        if ((double) labelWidth / labelHeight > aspectRatio) {
	            newHeight = labelHeight;
	            newWidth = (int) (labelHeight * aspectRatio);
	        } else {
	            newWidth = labelWidth;
	            newHeight = (int) (labelWidth / aspectRatio);
	        }

	        Image scaledImage = originalImage.getScaledInstance(
	            newWidth, newHeight, Image.SCALE_SMOOTH
	        );
	        getLbImagen().setIcon(new ImageIcon(scaledImage));
	    }
	}
	
	private JLabel getLbImagen() {
		if (lbImagen == null) {
			lbImagen = new JLabel("");
			lbImagen.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
			lbImagen.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 16));
			if(editable) {
				lbImagen.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent e) {
						escogerImagen();
					}
				});
				lbImagen.setToolTipText("Click para escoger una imagen");
				lbImagen.setName(imagen);
			}
			if(imagen == null)
				lbImagen.setText(Noticia.NOT_IMAGE);
			else if(imagen.equals(Noticia.NOT_IMAGE))
				lbImagen.setText(Noticia.NOT_IMAGE);
			else
				lbImagen.setIcon(new ImageIcon(imagen));
			lbImagen.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return lbImagen;
	}

	public void eliminarImagen() {
    	getLbImagen().setText("Not Image");
    	getLbImagen().setName("Not Image");
    	getLbImagen().setIcon(null);
	}
}

