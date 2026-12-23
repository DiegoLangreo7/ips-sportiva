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
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ScrollPaneConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import ips.service.AccionesService;
import ips.service.CredencialesService;
import ips.ui.sesion.SwingVentanaAministrador;

public class SwingComprarAcciones extends JDialog {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private AccionesService accionesService;
	private JPanel ventana1;
	private JLabel lblMisAcciones;
	private JPanel panelVentaAcciones;
	private JPanel panelBotones;
	private JPanel panelNumAcciones;
	private JPanel panelBoton;
	private JLabel lblAcciones;
	private JLabel lbNumAcciones;
	private JPanel panelMisAcciones;
	private JPanel panelTlMisAcciones;
	private JPanel panelTablaMisAcciones;
	private JPanel panelTlVenta;
	private JLabel lblAccionesVenta;
	private JPanel panelTablaVenta;
	private JPanel panelAction;
	private JPanel panelCenter;
	private JPanel panel;
	private JPanel panelBotonesCenter;
	private JButton btnEnVenta;
	private JButton btnQuitarVenta;
	private JPanel panel_2;
	private JScrollPane scrollPaneMisAcciones;
	private JTable tableMisAcciones;
	private JScrollPane scrollPaneMisVentas;
	private JTable tableVenta;
	private JButton btnComprarAcciones;
	private JPanel ventana2;
	private JPanel panelCentral;
	private JPanel panelCesta;
	private JPanel panelBotones2;
	private JPanel panelCompra;
	private JScrollPane scrollPaneCompra;
	private JPanel panelTlCompra;
	private JLabel lblCompra;
	private JTable tableCompra;
	private JPanel panelTlCesta;
	private JPanel panelTableCesta;
	private JLabel lblCesta;
	private JScrollPane scrollPaneCesta;
	private JTable tableCesta;
	private JPanel panelTableCompra;
	private JPanel panel_1;
	private JPanel panel_4;
	private JButton btnCompra;
	private JButton btnEliminar;
	private JButton btnConfirmar;
	private JButton btnAtras2;
	
	

	/**
	 * Create the frame
	 */
	public SwingComprarAcciones(AccionesService service, CredencialesService credencialesService) {
		setModal(true);
		this.accionesService = service;
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setMinimumSize(new Dimension(400, 300));
		setBounds(100, 100, 651, 363);
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		setLocationRelativeTo(null);
		contentPane.setLayout(new CardLayout(0, 0));
		contentPane.add(getVentana1(), "ventana1");
		contentPane.add(getVentana2(), "ventana2");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		accionesService.setAccionista(credencialesService.getUsuarioActual().getUsuarioId());
		rellenaTablaMisAcciones();
		añadirAccionesAVenta();
		ponerTotal();
		setIconImage(
				Toolkit.getDefaultToolkit().getImage(SwingVentanaAministrador.class.getResource("/ips/img/logo.png")));
		setTitle("Innovazione Progretti Sportiva España : Comprar Acciones");
	}
	
	private void ponerTotal() {
		getLbNumAcciones().setText(String.valueOf(accionesService.getTotal()));
	}

	private void rellenaTablaMisAcciones() {
		List<Integer> ids = accionesService.getAcciones();
		DefaultTableModel tableModel = (DefaultTableModel) getTableMisAcciones().getModel();
		tableModel.setRowCount(0);
		for (Integer id : ids) {
            Object[] rowData = {
                id
            };
            tableModel.addRow(rowData);  
        }
	}
	
	private JPanel getVentana1() {
		if (ventana1 == null) {
			ventana1 = new JPanel();
			ventana1.setLayout(new BorderLayout(0, 0));
			ventana1.add(getPanelVentaAcciones(), BorderLayout.EAST);
			ventana1.add(getPanelBotones(), BorderLayout.SOUTH);
			ventana1.add(getPanelMisAcciones(), BorderLayout.WEST);
			ventana1.add(getPanelAction(), BorderLayout.CENTER);
			setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		}
		return ventana1;
	}
	private JLabel getLblMisAcciones() {
		if (lblMisAcciones == null) {
			lblMisAcciones = new JLabel("Mis acciones");
			lblMisAcciones.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblMisAcciones;
	}
	private JPanel getPanelVentaAcciones() {
		if (panelVentaAcciones == null) {
			panelVentaAcciones = new JPanel();
			panelVentaAcciones.setBackground(Color.WHITE);
			panelVentaAcciones.setLayout(new BorderLayout(0, 0));
			panelVentaAcciones.add(getPanel_1(), BorderLayout.NORTH);
			panelVentaAcciones.add(getPanelTablaVenta(), BorderLayout.CENTER);
		}
		return panelVentaAcciones;
	}
	private JPanel getPanelBotones() {
		if (panelBotones == null) {
			panelBotones = new JPanel();
			panelBotones.setBackground(Color.WHITE);
			panelBotones.setLayout(new GridLayout(1, 2, 0, 0));
			panelBotones.add(getPanelNumAcciones());
			panelBotones.add(getPanelBoton());
		}
		return panelBotones;
	}
	private JPanel getPanelNumAcciones() {
		if (panelNumAcciones == null) {
			panelNumAcciones = new JPanel();
			panelNumAcciones.setBackground(Color.WHITE);
			panelNumAcciones.add(getLblAcciones());
			panelNumAcciones.add(getLbNumAcciones());
		}
		return panelNumAcciones;
	}
	private JPanel getPanelBoton() {
		if (panelBoton == null) {
			panelBoton = new JPanel();
			panelBoton.setBackground(Color.WHITE);
			panelBoton.add(getBtnComprarAcciones());
		}
		return panelBoton;
	}
	private JLabel getLblAcciones() {
		if (lblAcciones == null) {
			lblAcciones = new JLabel("Total:");
			lblAcciones.setFont(new Font("Tahoma", Font.PLAIN, 16));
		}
		return lblAcciones;
	}
	private JLabel getLbNumAcciones() {
		if (lbNumAcciones == null) {
			lbNumAcciones = new JLabel("0");
			lbNumAcciones.setFont(new Font("Tahoma", Font.PLAIN, 18));
		}
		return lbNumAcciones;
	}
	
	private JPanel getPanelMisAcciones() {
		if (panelMisAcciones == null) {
			panelMisAcciones = new JPanel();
			panelMisAcciones.setBackground(Color.WHITE);
			panelMisAcciones.setLayout(new BorderLayout(0, 0));
			panelMisAcciones.add(getPanelTlMisAcciones(), BorderLayout.NORTH);
			panelMisAcciones.add(getPanelTablaMisAcciones(), BorderLayout.CENTER);
		}
		return panelMisAcciones;
	}
	private JPanel getPanelTlMisAcciones() {
		if (panelTlMisAcciones == null) {
			panelTlMisAcciones = new JPanel();
			panelTlMisAcciones.setBackground(Color.WHITE);
			panelTlMisAcciones.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
			panelTlMisAcciones.add(getLblMisAcciones());
		}
		return panelTlMisAcciones;
	}
	private JPanel getPanelTablaMisAcciones() {
		if (panelTablaMisAcciones == null) {
			panelTablaMisAcciones = new JPanel();
			panelTablaMisAcciones.setBackground(Color.WHITE);
			panelTablaMisAcciones.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
			panelTablaMisAcciones.add(getscrollPaneMisAcciones());;
		}
		return panelTablaMisAcciones;
	}
	private JPanel getPanel_1() {
		if (panelTlVenta == null) {
			panelTlVenta = new JPanel();
			panelTlVenta.setBackground(Color.WHITE);
			panelTlVenta.add(getLblAccionesVenta());
		}
		return panelTlVenta;
	}
	private JLabel getLblAccionesVenta() {
		if (lblAccionesVenta == null) {
			lblAccionesVenta = new JLabel("En Venta");
			lblAccionesVenta.setPreferredSize(new Dimension(55, 13));
			lblAccionesVenta.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblAccionesVenta;
	}
	private JPanel getPanelTablaVenta() {
		if (panelTablaVenta == null) {
			panelTablaVenta = new JPanel();
			panelTablaVenta.setBackground(Color.WHITE);
			panelTablaVenta.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
			panelTablaVenta.add(getScrollPaneMisVentas());
		}
		return panelTablaVenta;
	}
	

	private JPanel getPanelAction() {
		if (panelAction == null) {
			panelAction = new JPanel();
			panelAction.setLayout(new BorderLayout(0, 0));
			panelAction.add(getPanelCenter(), BorderLayout.CENTER);
		}
		return panelAction;
	}
	private JPanel getPanelCenter() {
		if (panelCenter == null) {
			panelCenter = new JPanel();
			panelCenter.setLayout(new GridLayout(2, 1, 0, 0));
			panelCenter.add(getPanel());
			panelCenter.add(getPanel_1_1());
		}
		return panelCenter;
	}
	private JPanel getPanel() {
		if (panel == null) {
			panel = new JPanel();
			panel.setBackground(Color.WHITE);
			panel.setLayout(new BorderLayout(0, 0));
			panel.add(getPanel_2(), BorderLayout.NORTH);
		}
		return panel;
	}
	private JPanel getPanel_1_1() {
		if (panelBotonesCenter == null) {
			panelBotonesCenter = new JPanel();
			panelBotonesCenter.setBackground(Color.WHITE);
			panelBotonesCenter.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
			panelBotonesCenter.add(getBtnEnVenta());
			panelBotonesCenter.add(getBtnQuitarVenta());
		}
		return panelBotonesCenter;
	}
	private JButton getBtnEnVenta() {
		if (btnEnVenta == null) {
			btnEnVenta = new JButton("Poner en venta");
			btnEnVenta.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					ponerEnVenta();
					añadirAccionesAVenta();
				}
			});
		}
		return btnEnVenta;
	}
	
	private void añadirAccionesAVenta() {
		List<Integer> ids = accionesService.getAccionesVenta();
		DefaultTableModel tableModel = (DefaultTableModel) getTableVentas().getModel();
		tableModel.setRowCount(0);
		for (Integer id : ids) {
            Object[] rowData = {
                id
            };
            tableModel.addRow(rowData);  
        }
	}

	
	public void ponerEnVenta() {
		int[] selectedRows = getTableMisAcciones().getSelectedRows();
		List<Integer> ids = new ArrayList<Integer>();
		for (int row: selectedRows) {
			ids.add((int)getTableMisAcciones().getValueAt(row, 0));
		}
		accionesService.ponerEnVenta(ids);
	}
	
	
	private JButton getBtnQuitarVenta() {
		if (btnQuitarVenta == null) {
			btnQuitarVenta = new JButton("Cancelar venta");
			btnQuitarVenta.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					cancelarVenta();
					añadirAccionesAVenta();
				}
			});
		}
		return btnQuitarVenta;
	}
	
	private void cancelarVenta() {
		int[] selectedRows = getTableVentas().getSelectedRows();
		List<Integer> ids = new ArrayList<Integer>();
		for (int row: selectedRows) {
			ids.add((int)getTableMisAcciones().getValueAt(row, 0));
		}
		accionesService.quitarVenta(ids);
	}
	private JPanel getPanel_2() {
		if (panel_2 == null) {
			panel_2 = new JPanel();
			panel_2.setBackground(Color.WHITE);
		}
		return panel_2;
	}

	private JScrollPane getscrollPaneMisAcciones() {
		if (scrollPaneMisAcciones == null) {
			scrollPaneMisAcciones = new JScrollPane();
			scrollPaneMisAcciones.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
			scrollPaneMisAcciones.setViewportView(getTableMisAcciones());
		}
		return scrollPaneMisAcciones;
	}
	private JTable getTableMisAcciones() {
		if (tableMisAcciones == null) {
			tableMisAcciones = new JTable();
			tableMisAcciones.setPreferredScrollableViewportSize(new Dimension(200, 200));
			tableMisAcciones.getTableHeader().setReorderingAllowed(false);
			tableMisAcciones.setModel(new DefaultTableModel(
				new Object[][] {
				},
				new String[] {
					"ID"
				}
			){
				 /**
				 * 
				 */
				private static final long serialVersionUID = 1L;

				@Override
				    public boolean isCellEditable(int row, int column) {
				        return false;  // Ninguna celda es editable
				    }
			});
		}
		return tableMisAcciones;
	}
	private JScrollPane getScrollPaneMisVentas() {
		if (scrollPaneMisVentas == null) {
			scrollPaneMisVentas = new JScrollPane();
			scrollPaneMisVentas.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
			scrollPaneMisVentas.setViewportView(getTableVentas());
		}
		return scrollPaneMisVentas;
	}
	private JTable getTableVentas() {
		if (tableVenta == null) {
			tableVenta = new JTable();
			tableVenta.setModel(new DefaultTableModel(
				new Object[][] {
				},
				new String[] {
					"ID"
				}
			));
			tableVenta.setPreferredScrollableViewportSize(new Dimension(200, 200));
		}
		return tableVenta;
	}
	private JButton getBtnComprarAcciones() {
		if (btnComprarAcciones == null) {
			btnComprarAcciones = new JButton("Comprar Acciones");
			btnComprarAcciones.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					CardLayout cl = (CardLayout) (contentPane.getLayout());
			        cl.show(contentPane, "ventana2");
			        rellenarTablaCompra();
				}
			});
			btnComprarAcciones.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnComprarAcciones;
	}
	
	private void rellenarTablaCompra() {
		List<Integer> ids = accionesService.getAccionesAComprar();
		DefaultTableModel tableModel = (DefaultTableModel) getTableCompra().getModel();
		tableModel.setRowCount(0);
		for (Integer id : ids) {
            Object[] rowData = {
                id
            };
            tableModel.addRow(rowData);  
        }
	}
	
	private JPanel getVentana2() {
		if (ventana2 == null) {
			ventana2 = new JPanel();
			ventana2.setLayout(new BorderLayout(0, 0));
			ventana2.add(getPanel_1_2(), BorderLayout.CENTER);
			ventana2.add(getPanel_1_3(), BorderLayout.EAST);
			ventana2.add(getPanelBotones2(), BorderLayout.SOUTH);
			ventana2.add(getPanel_1_4(), BorderLayout.WEST);
		}
		return ventana2;
	}
	private JPanel getPanel_1_2() {
		if (panelCentral == null) {
			panelCentral = new JPanel();
			panelCentral.setLayout(new GridLayout(2, 1, 0, 0));
			panelCentral.add(getPanel_1_7());
			panelCentral.add(getPanel_4());
		}
		return panelCentral;
	}
	private JPanel getPanel_1_3() {
		if (panelCesta == null) {
			panelCesta = new JPanel();
			panelCesta.setLayout(new BorderLayout(0, 0));
			panelCesta.add(getPanel_1_5(), BorderLayout.NORTH);
			panelCesta.add(getPanel_1_6(), BorderLayout.CENTER);
		}
		return panelCesta;
	}
	private JPanel getPanelBotones2() {
		if (panelBotones2 == null) {
			panelBotones2 = new JPanel();
			FlowLayout flowLayout = (FlowLayout) panelBotones2.getLayout();
			flowLayout.setAlignment(FlowLayout.RIGHT);
			panelBotones2.add(getBtnConfirmar());
			panelBotones2.add(getBtnAtras2());
		}
		return panelBotones2;
	}
	private JPanel getPanel_1_4() {
		if (panelCompra == null) {
			panelCompra = new JPanel();
			panelCompra.setLayout(new BorderLayout(0, 0));
			panelCompra.add(getpanelTlCompra(), BorderLayout.NORTH);
			panelCompra.add(getPanelTableCompra(), BorderLayout.CENTER);
		}
		return panelCompra;
	}
	private JScrollPane getScrollPaneCompra() {
		if (scrollPaneCompra == null) {
			scrollPaneCompra = new JScrollPane();
			scrollPaneCompra.setViewportView(getTableCompra());
		}
		return scrollPaneCompra;
	}
	private JPanel getpanelTlCompra() {
		if (panelTlCompra == null) {
			panelTlCompra = new JPanel();
			panelTlCompra.add(getLblCompra());
		}
		return panelTlCompra;
	}
	private JLabel getLblCompra() {
		if (lblCompra == null) {
			lblCompra = new JLabel("Acciones disponibles");
			lblCompra.setPreferredSize(new Dimension(120, 13));
			lblCompra.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblCompra;
	}
	private JTable getTableCompra() {
		if (tableCompra == null) {
			tableCompra = new JTable();
			tableCompra.setPreferredScrollableViewportSize(new Dimension(200, 200));
			tableCompra.getTableHeader().setReorderingAllowed(false);
			tableCompra.setModel(new DefaultTableModel(
				new Object[][] {
				},
				new String[] {
					"ID"
				}
			){
				 /**
				 * 
				 */
				private static final long serialVersionUID = 1L;

				@Override
				    public boolean isCellEditable(int row, int column) {
				        return false;  // Ninguna celda es editable
				    }
			});
		}
		return tableCompra;
	}
	private JPanel getPanel_1_5() {
		if (panelTlCesta == null) {
			panelTlCesta = new JPanel();
			panelTlCesta.add(getLblCesta());
		}
		return panelTlCesta;
	}
	private JPanel getPanel_1_6() {
		if (panelTableCesta == null) {
			panelTableCesta = new JPanel();
			panelTableCesta.add(getScrollPaneCesta());
		}
		return panelTableCesta;
	}
	private JLabel getLblCesta() {
		if (lblCesta == null) {
			lblCesta = new JLabel("Cesta");
		}
		return lblCesta;
	}
	private JScrollPane getScrollPaneCesta() {
		if (scrollPaneCesta == null) {
			scrollPaneCesta = new JScrollPane();
			scrollPaneCesta.setViewportView(getTableCesta());
		}
		return scrollPaneCesta;
	}
	private JTable getTableCesta() {
		if (tableCesta == null) {
			tableCesta = new JTable();
			tableCesta.setModel(new DefaultTableModel(
				new Object[][] {
				},
				new String[] {
					"ID"
				}
			));
			tableCesta.setPreferredScrollableViewportSize(new Dimension(200, 200));
		}
		return tableCesta;
	}
	private JPanel getPanelTableCompra() {
		if (panelTableCompra == null) {
			panelTableCompra = new JPanel();
			panelTableCompra.add(getScrollPaneCompra(), BorderLayout.CENTER);
		}
		return panelTableCompra;
	}
	private JPanel getPanel_1_7() {
		if (panel_1 == null) {
			panel_1 = new JPanel();
		}
		return panel_1;
	}
	private JPanel getPanel_4() {
		if (panel_4 == null) {
			panel_4 = new JPanel();
			panel_4.add(getBtnCompra());
			panel_4.add(getBtnEliminar());
		}
		return panel_4;
	}
	private JButton getBtnCompra() {
		if (btnCompra == null) {
			btnCompra = new JButton("Añadir");
			btnCompra.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					añadirEnCesta();
				}
			});
		}
		return btnCompra;
	}
	
	private void añadirEnCesta() {
		int[] selectedRows = getTableCompra().getSelectedRows();
		DefaultTableModel tableModel = (DefaultTableModel) getTableCesta().getModel();
		for (int row : selectedRows) {
			if (!estaEnCesta((int)getTableCompra().getValueAt(row, 0))) {
				Object[] rowData = {
		                getTableCompra().getValueAt(row, 0)
		            };
		        tableModel.addRow(rowData);  
			}
        }
		if (selectedRows.length > 0) {
			getBtnConfirmar().setEnabled(true);
		}
	}
	private boolean estaEnCesta(int value) {
		DefaultTableModel tableModel = (DefaultTableModel) getTableCesta().getModel();
		for (int i = 0; i < tableModel.getRowCount(); i++) {
			if (value == (int)tableModel.getValueAt(i, 0)) {
				return true;
			}
        }
		return false;
	}

	private JButton getBtnEliminar() {
		if (btnEliminar == null) {
			btnEliminar = new JButton("Eliminar");
			btnEliminar.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					quitarDeCesta();
				}
			});
		}
		return btnEliminar;
	}
	
	private void quitarDeCesta() {
		int[] selectedRows = getTableCesta().getSelectedRows();
		DefaultTableModel model = (DefaultTableModel) getTableCesta().getModel();
		int i = 0;
		for (int row: selectedRows) {
			model.removeRow(row - i);
			i++;;
		}
		if (model.getRowCount() == 0) {
			getBtnConfirmar().setEnabled(false);
		}
	}
	
	private JButton getBtnConfirmar() {
		if (btnConfirmar == null) {
			btnConfirmar = new JButton("Confirmar");
			btnConfirmar.setEnabled(false);
			btnConfirmar.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					confirmarCompra();
					JOptionPane.showMessageDialog(null, "La compra se ha realizado con éxito", "info", JOptionPane.INFORMATION_MESSAGE);
				}
			});
			btnConfirmar.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnConfirmar;
	}
	
	private void confirmarCompra(){
		DefaultTableModel model = (DefaultTableModel) getTableCesta().getModel();
		int rowCount = model.getRowCount();
		List<Integer> ids = new ArrayList<Integer>();
		for (int i = 0; i < rowCount; i++) {
			ids.add((int)model.getValueAt(i, 0));
		}
		model.setRowCount(0);
		accionesService.comprarAcciones(ids);
		rellenarTablaCompra();
	}
	
	private JButton getBtnAtras2() {
		if (btnAtras2 == null) {
			btnAtras2 = new JButton("Atras");
			btnAtras2.setFont(new Font("Tahoma", Font.PLAIN, 12));
			btnAtras2.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					CardLayout cl = (CardLayout) (contentPane.getLayout());
			        cl.show(contentPane, "ventana1");
			        rellenaTablaMisAcciones();
			        ponerTotal();
				}
			});
		}
		return btnAtras2;
	}
}

