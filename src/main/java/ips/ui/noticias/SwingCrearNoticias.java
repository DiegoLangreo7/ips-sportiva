package ips.ui.noticias;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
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
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;

import ips.service.NoticiasService;


public class SwingCrearNoticias extends JDialog {
	/**
	 * 
	 */
	
	private int id_noticia;
	private NoticiasService service;
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JScrollPane scrollPane;
	private JTable table;
	private JPanel pnTitulo;
	private JLabel lbTitulo;
	private JPanel pnBotonera;
	private JButton btAniadir;
	private JButton btModificar;
	private JButton btEliminar;
	private JLabel lblNewLabel;
	private JButton btSalir;
	private JPanel pnPrincipal;

	/**
	 * Create the frame.
	 */
	public SwingCrearNoticias(NoticiasService ns) {
		setTitle("Innovazione Progretti Sportiva : Crear noticias");
		setIconImage(Toolkit.getDefaultToolkit().getImage(SwingCrearNoticias.class.getResource("/ips/img/logo.png")));
		setModal(true);
		id_noticia = -1;
		service = ns == null ? new NoticiasService() : ns;
		setBounds(100, 100, 818, 502);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new CardLayout(0, 0));
		
		contentPane.add(getPnPrincipal(), "panelPrincipal");
		
		configurarTabla();
	}

	public NoticiasService getService() {
		return this.service;
	}
	
	private void configurarTabla() {
		String[] columnas = new String[] { "ID", "Titulo", "Contenido", "Imagen"};
		
		List<String[]> noticias = service.getNoticias();
		
		String[][] datos = new String[noticias.size()][];
		
		for (int i = 0; i < noticias.size(); i++) {
            datos[i] = noticias.get(i); 
        }
		
		DefaultTableModel model = new DefaultTableModel(datos, columnas);
		TableRowSorter<TableModel> sorter = new TableRowSorter<>(model);
		sorter.setComparator(0, (String s1, String s2) -> {
		    int num1 = Integer.parseInt(s1);
		    int num2 = Integer.parseInt(s2);
		    return Integer.compare(num1, num2);
		}); 
		
		getTable().setModel(model);
		getTable().setRowSorter(sorter);
		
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
			table.setBackground(Color.WHITE);
			table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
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
	 * Comprueba la fila seleccionada por el usuario y muestra los datos en el
	 * formulario
	 * 
	 * @param event
	 */
	private void comprobarFilaSeleccionada(ListSelectionEvent event) {
		if (!event.getValueIsAdjusting()) {
			int filaSeleccionada = table.getSelectedRow();
			if (filaSeleccionada != -1) {
				activarBotones(true);
				id_noticia = Integer.parseInt((String)table.getValueAt(filaSeleccionada, 0));
			}
		}
	}
	
	private void activarBotones(boolean b) {
		getBtEliminar().setEnabled(b);
		getBtModificar().setEnabled(b);
	}

	private JPanel getPnTitulo() {
		if (pnTitulo == null) {
			pnTitulo = new JPanel();
			FlowLayout flowLayout = (FlowLayout) pnTitulo.getLayout();
			flowLayout.setAlignment(FlowLayout.LEFT);
			pnTitulo.setBackground(new Color(255, 255, 255));
			pnTitulo.add(getLbTitulo());
		}
		return pnTitulo;
	}
	private JLabel getLbTitulo() {
		if (lbTitulo == null) {
			lbTitulo = new JLabel("Noticias disponibles:");
			lbTitulo.setHorizontalAlignment(SwingConstants.LEFT);
			lbTitulo.setFont(new Font("Arial Black", Font.BOLD, 15));
			lbTitulo.setBackground(new Color(255, 255, 255));
		}
		return lbTitulo;
	}
	private JPanel getPnBotonera() {
		if (pnBotonera == null) {
			pnBotonera = new JPanel();
			pnBotonera.setBackground(new Color(255, 255, 255));
			pnBotonera.add(getBtAniadir());
			pnBotonera.add(getBtModificar());
			pnBotonera.add(getBtEliminar());
			pnBotonera.add(getLblNewLabel());
			pnBotonera.add(getBtSalir());
		}
		return pnBotonera;
	}
	private JButton getBtAniadir() {
		if (btAniadir == null) {
			btAniadir = new JButton("Añadir");
			btAniadir.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					aniadirNoticia();
				}
			});
		}
		return btAniadir;
	}
	
	private void aniadirNoticia() {
		SwingAddNoticia sw = new SwingAddNoticia(this);
		sw.setVisible(true);
	}
	
	private JButton getBtModificar() {
		if (btModificar == null) {
			btModificar = new JButton("Modificar");
			btModificar.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					if(id_noticia>0) {
						modificarNoticia();
					}
				}
			});
			btModificar.setEnabled(false);
		}
		return btModificar;
	}
	
	private void modificarNoticia() {
		SwingModificaNoticias sw = new SwingModificaNoticias(service.findNoticiaById(id_noticia), this);
		sw.setVisible(true);
		
	}
	
	public void inicializar() {
		id_noticia = -1;
		activarBotones(false);
		configurarTabla();
	}

	private JButton getBtEliminar() {
		if (btEliminar == null) {
			btEliminar = new JButton("Eliminar");
			btEliminar.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					if(id_noticia>0) {
						eliminar();
					}
				}
			});
			btEliminar.setEnabled(false);
		}
		return btEliminar;
	}
	
	private void eliminar() {
		int value = JOptionPane.showConfirmDialog(contentPane, "¿Está seguro de eliminar la noticia?");
		if (value == JOptionPane.OK_OPTION) {
			getService().deleteNoticia(id_noticia);
			inicializar();
		}
	}
	
	private JLabel getLblNewLabel() {
		if (lblNewLabel == null) {
			lblNewLabel = new JLabel("                             ");
		}
		return lblNewLabel;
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
			dispose();
		}
	}
	private JPanel getPnPrincipal() {
		if (pnPrincipal == null) {
			pnPrincipal = new JPanel();
			pnPrincipal.setLayout(new BorderLayout(0, 0));
			pnPrincipal.add(getScrollPane(), BorderLayout.CENTER);
			pnPrincipal.add(getPnTitulo(), BorderLayout.NORTH);
			pnPrincipal.add(getPnBotonera(), BorderLayout.SOUTH);
		}
		return pnPrincipal;
	}
}
