package ips.ui.tienda;


import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BoxLayout;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import ips.model.Merchandising;
import ips.model.Merchandising.TipoProducto;
import ips.service.FacturaService;
import ips.service.TiendaService;
import ips.ui.sesion.SwingVentanaAministrador;

public class SwingTienda extends JFrame {

	private static final long serialVersionUID = 1L;
	private List<Merchandising> listaMerchandising;
	
	private JPanel contentPane;
	private TiendaService tiendaService;
	private FacturaService facturaService;
	private JLabel lblProductos;
	private JPanel panelCesta;
	private JLabel lblPrecio;
	private JLabel lbPrecioReal;
	private JButton btnFinalizar;
	private JButton btnSalir;
	private JPanel panelProductos;
	private JPanel panelProducto;
	private JPanel panelTablaProductos;
	private JScrollPane scrollPaneProductos;
	private JTable tableProductos;
	private JPanel panelEtCesta;
	private JLabel lblCesta;
	private JPanel panelTablaCesta;
	private JScrollPane scrollPaneCesta;
	private JTable tableCesta;
	private JButton btnAñadir;
	private JButton btnEliminar;
	private JLabel lblUnidades;
	private JSpinner spnUnidades;
	private JLabel lblDolar;
	private JComboBox<String> comboBox;
	private JPanel panelBotonCesta;
	private JPanel panelProductosBotones;
	private JLabel lblCatalogo;
	private JPanel panelCatalogo;
	private JPanel panelFiltroProductos;
	private JPanel panelSalir;
	private JPanel panelAnadir;
	/**
	 * Create the frame
	 */
	public SwingTienda(TiendaService service, FacturaService facturaService) {
		setMinimumSize(new Dimension(1000, 400));
		this.tiendaService = service;
		this.facturaService = facturaService;
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1000, 553);
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		contentPane.add(getPanelCesta(), BorderLayout.EAST);
		contentPane.add(getPanelProductos(), BorderLayout.CENTER);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		listaMerchandising = tiendaService.getMerchandising();
		rellenarTablaProductos(listaMerchandising);
		setIconImage(
				Toolkit.getDefaultToolkit().getImage(SwingVentanaAministrador.class.getResource("/ips/img/logo.png")));
		setTitle("Innovazione Progretti Sportiva España : Tienda oficial");
	}
	
	private void rellenarTablaProductos(List<Merchandising> lista) {
		DefaultTableModel tableModel = (DefaultTableModel) tableProductos.getModel();
		String precio;
		tableModel.setRowCount(0);
		for (Merchandising producto : lista) {
			precio = String.format("%.2f", producto.getPrecio());
            Object[] rowData = {
                producto.getNombre(), 
                producto.getTipo(),  
                precio
            };
            tableModel.addRow(rowData);  
        }
		listener();
    }
	
	private void anadirCesta() {
		int filaSeleccionada = tableProductos.getSelectedRow();
		if (filaSeleccionada != -1) {
			Merchandising producto = tiendaService.getProductosFila(filaSeleccionada);
			contieneProducto(producto);
            cambioInterfaz();
		}
	}

	private void cambioInterfaz() {
		getBtnFinalizar().setEnabled(true);
		getSpnUnidades().setValue(1);
	}

	private void contieneProducto(Merchandising producto) {
		int id = producto.getId();
		if (tiendaService.contieneId(id)) {
			actualizarPrecio(id);
			actualizarInterfazPrecio(id);
			actualizarInterfazUnidades(id);
		}
		else {
			DefaultTableModel tableModel = (DefaultTableModel) tableCesta.getModel();
			crearFilaProducto(tableModel, producto); 
			tiendaService.nuevaVenta(id, (int) getSpnUnidades().getValue());
			actualizarInterfazPrecio(id);
		}
	}
	
	private void actualizarInterfazUnidades(int id) {
		int fila = tiendaService.getIndexFilaCesta(id);
		tableCesta.getModel().setValueAt(tiendaService.getUnidades(id), fila, 2);
	}

	private void actualizarPrecio(int id) {
		tiendaService.actualizarVenta(id, (int) getSpnUnidades().getValue());
	}

	private void actualizarInterfazPrecio(int id) {
		double precioTotal = tiendaService.getPrecioTotal();
		double precioProducto = tiendaService.getPrecioProducto(id);
		int fila = tiendaService.getIndexFilaCesta(id);
		String precioCesta = String.format("%.2f",precioProducto);
		String precioTotalForm = String.format("%.2f", precioTotal);
		tableCesta.getModel().setValueAt(precioCesta, fila, 3);
		lbPrecioReal.setText(precioTotalForm);
	}

	private void crearFilaProducto(DefaultTableModel tableModel, Merchandising producto) {
		String nombre = producto.getNombre();
		String tipo = producto.getTipo().toString();
		double numPrecio = tiendaService.calculaPrecio(producto.getId(), 
				(int) getSpnUnidades().getValue());
		String precio = String.format("%.2f", numPrecio);
		String unidades = getSpnUnidades().getValue().toString();
		Object[] rowData = {
				nombre, 
		        tipo,  
		        unidades,
		        precio
		    };
		tableModel.addRow(rowData);
		}

	

	private void listener() {
		tableProductos.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int filaSeleccionada = tableProductos.getSelectedRow(); // Obtener fila seleccionada
                int columnaSeleccionada = tableProductos.getSelectedColumn(); // Obtener columna seleccionada

                if (filaSeleccionada != -1 && columnaSeleccionada != -1) {
                    btnAñadir.setEnabled(true);
                    btnEliminar.setEnabled(false);
                }
            }
        });
	}
	private JLabel getLblProductos() {
		if (lblProductos == null) {
			lblProductos = new JLabel("Tipo de Productos:");
			lblProductos.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblProductos;
	}
	private JPanel getPanelCesta() {
		if (panelCesta == null) {
			panelCesta = new JPanel();
			panelCesta.setBackground(Color.WHITE);
			panelCesta.setLayout(new BorderLayout(0, 0));
			panelCesta.add(getPanel_1(), BorderLayout.NORTH);
			panelCesta.add(getPanelTablaCesta(), BorderLayout.CENTER);
			panelCesta.add(getPanelBotonCesta(), BorderLayout.SOUTH);
			panelCesta.setBorder(new EmptyBorder(0, 10, 0, 0));
		}
		return panelCesta;
	}

	private JLabel getLblPrecio() {
		if (lblPrecio == null) {
			lblPrecio = new JLabel("Precio:");
			lblPrecio.setFont(new Font("Tahoma", Font.PLAIN, 16));
		}
		return lblPrecio;
	}
	private JLabel getLbPrecioReal() {
		if (lbPrecioReal == null) {
			lbPrecioReal = new JLabel("0");
			lbPrecioReal.setFont(new Font("Tahoma", Font.PLAIN, 18));
		}
		return lbPrecioReal;
	}
	private JButton getBtnFinalizar() {
		if (btnFinalizar == null) {
			btnFinalizar = new JButton("Finalizar");
			btnFinalizar.setAlignmentX(Component.CENTER_ALIGNMENT);
			btnFinalizar.setMinimumSize(new Dimension(73, 24));
			btnFinalizar.setMaximumSize(new Dimension(77, 24));
			btnFinalizar.setPreferredSize(new Dimension(74, 24));
			btnFinalizar.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					int value = JOptionPane.showConfirmDialog(contentPane, "¿Está seguro de finalizar la compra?");
					if(value==JOptionPane.OK_OPTION) {
						int id = facturaService.finalizarCompra(tiendaService.getPrecioTotal());
						tiendaService.facturaMerch(id);
						value = JOptionPane.showConfirmDialog(contentPane, "¡Ha completado la compra con exito! \n"
						+ "¿Desea recibir un correo con el resumen de la compra?");
						String correo;
						if(value==JOptionPane.OK_OPTION) {
							correo = JOptionPane.showInputDialog(null, "Ingresa tu correo electronico:",
									"Tienda > recibir resumen compra", JOptionPane.PLAIN_MESSAGE);
							if(tiendaService.sendEmail(correo)) {
								JOptionPane.showMessageDialog(null, "Se ha enviado el correo");
							}
						}
						value = JOptionPane.showConfirmDialog(contentPane, "¿Desea generar una factura de la compra?");
						if(value==JOptionPane.OK_OPTION) {
							SwingFactura sw = new SwingFactura(getArticulosComprados());
							sw.setVisible(true);
						}
						inicializarInterfaz();
						inicializarLogica();
						
					}
				}
			});
			btnFinalizar.setEnabled(false);
			btnFinalizar.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnFinalizar;
	}
	
	private List<Merchandising> getArticulosComprados() {
		List<Merchandising> articuloComprados = new ArrayList<>();
		for (int i = 0; i < tableCesta.getRowCount(); i++) {
            String nombre = (String) tableCesta.getValueAt(i, 0); 
            String tipo = (String) tableCesta.getValueAt(i, 1); 
            int unidades = Integer.parseInt(tableCesta.getValueAt(i, 2).toString()); 
            String precioSinFormato = ((String)tableCesta.getValueAt(i, 3));
            double precio = Double.parseDouble(precioSinFormato.replace(',', '.')); 
            
            Merchandising merch = new Merchandising(getIdPorNombre(nombre), nombre, toTipoMerch(tipo), precio, unidades);
            articuloComprados.add(merch);
        }
		return articuloComprados;
	}
	
	private TipoProducto toTipoMerch(String tipo) {
		return TipoProducto.valueOf(tipo);
	}

	private int getIdPorNombre(String nombre) {
		for(Merchandising m : listaMerchandising) {
			if(m.getNombre().equals(nombre)) {
				return m.getId();
			}
		}
		return 0;
	}

	private void inicializarLogica() {
		tiendaService.inicializarListas();
	}
	
	private void inicializarInterfaz() {
		getBtnFinalizar().setEnabled(false);
		((DefaultTableModel)getTableCesta().getModel()).setRowCount(0);
		comboBox.setSelectedIndex(0);
		rellenarTablaProductos(tiendaService.getMerchandising());
		getLbPrecioReal().setText("0");
		getSpnUnidades().setValue(1);
	}
	
	private JButton getBtnSalir() {
		if (btnSalir == null) {
			btnSalir = new JButton("Salir");
			btnSalir.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					salir();
					inicializarLogica();
				}
			});
			btnSalir.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnSalir;
	}
	
	private void salir() {
		int value = JOptionPane.showConfirmDialog(contentPane, "¿Está seguro de salir?\nVolverá al menú principal");
		if(value==JOptionPane.OK_OPTION) {
			dispose();
		}
	}
	
	private JPanel getPanelProductos() {
		if (panelProductos == null) {
			panelProductos = new JPanel();
			panelProductos.setBackground(Color.WHITE);
			panelProductos.setLayout(new BorderLayout(0, 0));
			panelProductos.add(getPanelProducto(), BorderLayout.NORTH);
			panelProductos.add(getPanelTablaProductos(), BorderLayout.CENTER);
			panelProductos.add(getPanelProductosBotones(), BorderLayout.SOUTH);
		}
		return panelProductos;
	}
	private JPanel getPanelProducto() {
		if (panelProducto == null) {
			panelProducto = new JPanel();
			panelProducto.setBackground(Color.WHITE);
			panelProducto.setLayout(new BoxLayout(panelProducto, BoxLayout.X_AXIS));
			panelProducto.add(getPanelCatalogo());
			panelProducto.add(getPanel_1_1());
		}
		return panelProducto;
	}
	private JPanel getPanelTablaProductos() {
		if (panelTablaProductos == null) {
			panelTablaProductos = new JPanel();
			panelTablaProductos.setBackground(Color.WHITE);
			panelTablaProductos.setLayout(new BorderLayout(0, 0));
			panelTablaProductos.add(getScrollPaneProductos(), BorderLayout.CENTER);
		}
		return panelTablaProductos;
	}
	private JScrollPane getScrollPaneProductos() {
		if (scrollPaneProductos == null) {
			scrollPaneProductos = new JScrollPane();
			scrollPaneProductos.setViewportView(getTableProductos());
		}
		return scrollPaneProductos;
	}
	private JTable getTableProductos() {
		if (tableProductos == null) {
			tableProductos = new JTable();
			tableProductos.setBackground(Color.WHITE);
			tableProductos.getTableHeader().setReorderingAllowed(false);
			tableProductos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			tableProductos.setModel(new DefaultTableModel(
				new Object[][] {
				},
				new String[] {
					"Nombre", "Tipo", "Precio"
				}
				
			) {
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
		return tableProductos;
	}
	private JPanel getPanel_1() {
		if (panelEtCesta == null) {
			panelEtCesta = new JPanel();
			panelEtCesta.setBackground(Color.WHITE);
			panelEtCesta.setLayout(new BoxLayout(panelEtCesta, BoxLayout.X_AXIS));
			panelEtCesta.add(getLblCesta());
		}
		return panelEtCesta;
	}
	private JLabel getLblCesta() {
		if (lblCesta == null) {
			lblCesta = new JLabel("Cesta:");
			lblCesta.setFont(new Font("Arial Black", Font.PLAIN, 23));
		}
		return lblCesta;
	}
	private JPanel getPanelTablaCesta() {
		if (panelTablaCesta == null) {
			panelTablaCesta = new JPanel();
			panelTablaCesta.setLayout(new BorderLayout(0, 0));
			panelTablaCesta.add(getScrollPaneCesta());
		}
		return panelTablaCesta;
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
			tableCesta.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			tableCesta.getTableHeader().setReorderingAllowed(false);
			tableCesta.setModel(new DefaultTableModel(
				new Object[][] {
				},
				new String[] {
					"Nombre", "Tipo", "Unidades", "Precio"
				}
			) {
				 /**
				 * 
				 */
				private static final long serialVersionUID = 1L;

				@Override
				    public boolean isCellEditable(int row, int column) {
				        return false;  // Ninguna celda es editable
				    }
			});
			listenerCesta();
		}
		return tableCesta;
	}
	
	private void listenerCesta() {
		tableCesta.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int filaSeleccionada = tableCesta.getSelectedRow(); // Obtener fila seleccionada
                int columnaSeleccionada = tableCesta.getSelectedColumn(); // Obtener columna seleccionada

                if (filaSeleccionada != -1 && columnaSeleccionada != -1) {
                    btnAñadir.setEnabled(false);
                    btnEliminar.setEnabled(true);
                }
            }
        });		
	}
	private JButton getBtnAñadir() {
		if (btnAñadir == null) {
			btnAñadir = new JButton("Añadir");
			btnAñadir.setMinimumSize(new Dimension(70, 24));
			btnAñadir.setMaximumSize(new Dimension(74, 24));
			btnAñadir.setPreferredSize(new Dimension(73, 24));
			btnAñadir.setFont(new Font("Tahoma", Font.PLAIN, 12));
			btnAñadir.setAlignmentX(Component.CENTER_ALIGNMENT);
			btnAñadir.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					anadirCesta();
				}
			});
			btnAñadir.setEnabled(false);
		}
		return btnAñadir;
	}
	
	
	
	private JButton getBtnEliminar() {
		if (btnEliminar == null) {
			btnEliminar = new JButton("Eliminar");
			btnEliminar.setFont(new Font("Tahoma", Font.PLAIN, 12));
			btnEliminar.setPreferredSize(new Dimension(73, 24));
			btnEliminar.setMinimumSize(new Dimension(70, 24));
			btnEliminar.setMaximumSize(new Dimension(74, 24));
			btnEliminar.setAlignmentX(Component.CENTER_ALIGNMENT);
			btnEliminar.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					eliminarCesta();
				}
			});
			btnEliminar.setEnabled(false);
		}
		return btnEliminar;
	}
	
	private void eliminarCesta() {
		int filaSeleccionada = getTableCesta().getSelectedRow();
		int id = tiendaService.getCestasFila(filaSeleccionada).getId();
		int unidades = tiendaService.getUnidades(id);
		if (filaSeleccionada != -1) {
			if ((int)getSpnUnidades().getValue() == unidades) {
				eliminarFila(filaSeleccionada, id);
			}
			else if((int)getSpnUnidades().getValue() < unidades){
				eliminarUnidades(filaSeleccionada, id);
			}
			else {
                JOptionPane.showMessageDialog(this, "No tienes tantas unidades que eliminar"
                		, "Información", JOptionPane.INFORMATION_MESSAGE);

			}
			interfazEliminar();
		}
	}

	private void interfazEliminar() {
		if (getTableCesta().getRowCount() == 0) {
			getBtnFinalizar().setEnabled(false);
		}
		getSpnUnidades().setValue(1);
	}
	
	

	private void eliminarUnidades(int filaSeleccionada, int id) {
		cambiarPrecio(id, filaSeleccionada);
	}

	private void cambiarPrecio(int id, int filaSeleccionada) {
		tiendaService.actualizarVenta(id, -((int) getSpnUnidades().getValue()));
		double precioTotal = tiendaService.getPrecioTotal();
		double precioProducto = tiendaService.getPrecioProductoCesta(id);
		String precioCesta = String.format("%.2f",precioProducto);
		String precioTotalForm = String.format("%.2f", precioTotal);
		getTableCesta().getModel().setValueAt(precioCesta, filaSeleccionada, 3);
		getTableCesta().getModel().setValueAt(tiendaService.getUnidades(id), filaSeleccionada, 2);
		lbPrecioReal.setText(precioTotalForm);
	}

	private void eliminarFila(int filaSeleccionada, int id) {
		tiendaService.eliminarVenta(id);
		eliminarFilaInterfaz(filaSeleccionada);
	}

	private void eliminarFilaInterfaz(int filaSeleccionada) {
		String precioTotal = String.format("%.2f", tiendaService.getPrecioTotal());
		getLbPrecioReal().setText(precioTotal);
		DefaultTableModel model = (DefaultTableModel) tableCesta.getModel();
		model.removeRow(filaSeleccionada);
		getBtnEliminar().setEnabled(false);
	}
	private JLabel getLblUnidades_1() {
		if (lblUnidades == null) {
			lblUnidades = new JLabel("Unidades:");
			lblUnidades.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblUnidades;
	}
	private JSpinner getSpnUnidades() {
		if (spnUnidades == null) {
			spnUnidades = new JSpinner();
			spnUnidades.setBackground(Color.WHITE);
			spnUnidades.setModel(new SpinnerNumberModel(Integer.valueOf(1), Integer.valueOf(1), null, Integer.valueOf(1)));
			JSpinner.DefaultEditor editor = (JSpinner.DefaultEditor) spnUnidades.getEditor();
            editor.getTextField().setEditable(false);
            spnUnidades.setEditor(editor);
		}
		return spnUnidades;
	}
	private JLabel getLblDolar() {
		if (lblDolar == null) {
			lblDolar = new JLabel("€");
			lblDolar.setFont(new Font("Tahoma", Font.PLAIN, 18));
		}
		return lblDolar;
	}
	private JComboBox<String> getComboBox() {
		if (comboBox == null) {
			comboBox = new JComboBox<String>();
			comboBox.setMaximumSize(new Dimension(29, 21));
			comboBox.setBackground(Color.WHITE);
			comboBox.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					filtrarProductos();
				}
			});
			comboBox.setModel(new DefaultComboBoxModel<String>(new String[] {"Todos", "Camisetas", "Pantalones", "Medias", "Mochilas", "Bufandas"}));
		}
		return comboBox;
	}
	
	private void filtrarProductos() {
		
		rellenarTablaProductos(tiendaService
				.filtro(getComboBox()
						.getSelectedItem()
						.toString()));
	}
	private JPanel getPanelBotonCesta() {
		if (panelBotonCesta == null) {
			panelBotonCesta = new JPanel();
			panelBotonCesta.setBackground(Color.WHITE);
			panelBotonCesta.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
			panelBotonCesta.add(getBtnEliminar());
			panelBotonCesta.add(getBtnFinalizar());
			panelBotonCesta.add(getLblPrecio());
			panelBotonCesta.add(getLbPrecioReal());
			panelBotonCesta.add(getLblDolar());
		}
		return panelBotonCesta;
	}
	private JPanel getPanelProductosBotones() {
		if (panelProductosBotones == null) {
			panelProductosBotones = new JPanel();
			panelProductosBotones.setBackground(Color.WHITE);
			panelProductosBotones.setLayout(new BoxLayout(panelProductosBotones, BoxLayout.X_AXIS));
			panelProductosBotones.add(getPanelSalir());
			panelProductosBotones.add(getPanelAnadir());
		}
		return panelProductosBotones;
	}
	private JLabel getLblCatalogo() {
		if (lblCatalogo == null) {
			lblCatalogo = new JLabel("Catalogo:");
			lblCatalogo.setFont(new Font("Arial Black", Font.PLAIN, 20));
		}
		return lblCatalogo;
	}
	private JPanel getPanelCatalogo() {
		if (panelCatalogo == null) {
			panelCatalogo = new JPanel();
			panelCatalogo.setBackground(Color.WHITE);
			panelCatalogo.setLayout(new BoxLayout(panelCatalogo, BoxLayout.X_AXIS));
			panelCatalogo.add(getLblCatalogo());
		}
		return panelCatalogo;
	}
	private JPanel getPanel_1_1() {
		if (panelFiltroProductos == null) {
			panelFiltroProductos = new JPanel();
			panelFiltroProductos.setBackground(Color.WHITE);
			panelFiltroProductos.add(getLblProductos());
			panelFiltroProductos.add(getComboBox());
		}
		return panelFiltroProductos;
	}
	private JPanel getPanelSalir() {
		if (panelSalir == null) {
			panelSalir = new JPanel();
			panelSalir.setBackground(Color.WHITE);
			panelSalir.setLayout(new BoxLayout(panelSalir, BoxLayout.X_AXIS));
			panelSalir.add(getBtnSalir());
		}
		return panelSalir;
	}
	private JPanel getPanelAnadir() {
		if (panelAnadir == null) {
			panelAnadir = new JPanel();
			panelAnadir.setBackground(Color.WHITE);
			panelAnadir.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
			panelAnadir.add(getLblUnidades_1());
			panelAnadir.add(getSpnUnidades());
			panelAnadir.add(getBtnAñadir());
		}
		return panelAnadir;
	}

}
