package ips.ui.tienda;


import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

import com.toedter.calendar.JDateChooser;

import ips.model.Factura;
import ips.model.Factura.Concepto;
import ips.service.FacturaService;
import ips.ui.sesion.SwingVentanaAministrador;


public class SwingHistorialVentas extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JPanel panelSuperior;
	private JPanel panelFechas;
	private JPanel panel_2;
	private JLabel lblFechaInicio;
	private JDateChooser dcFechaInicio;
	private JLabel lblFechaFin;
	private JDateChooser dcFechaFinal;
	private JButton btnFiltrar;
	private JPanel panelDerecho;
	private JPanel panelIzq;
	private JScrollPane scrollPaneFacturas;
	private JTable tableHistorial;
	private JPanel panelSur;
	private JPanel panel;
	private JPanel panelAtras;
	private JButton btnAtras;
	private JPanel panelCentral;
	private JPanel panel_1;
	private JPanel panel_3;
	private JLabel lblPrecio;
	private JLabel lblPrecioReal;
	private JLabel lbDolar;
	private FacturaService service;
	private JScrollPane scrollPaneExt;
	private JTable tableExt;


	/**
	 * Create the frame.
	 * @param historialVentasService 
	 */
	public SwingHistorialVentas(FacturaService historialVentasService) {
		setMinimumSize(new Dimension(1300, 300));
		service = historialVentasService;
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 1067, 440);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		contentPane.add(getPanelSuperior(), BorderLayout.NORTH);
		contentPane.add(getPanelDerecho(), BorderLayout.EAST);
		contentPane.add(getPanelIzq(), BorderLayout.WEST);
		contentPane.add(getPanelSur(), BorderLayout.SOUTH);
		contentPane.add(getPanelCentral(), BorderLayout.CENTER);
		rellenarTabla();
		
		setIconImage(
				Toolkit.getDefaultToolkit().getImage(SwingVentanaAministrador.class.getResource("/ips/img/logo.png")));
		setTitle("Innovazione Progretti Sportiva España : Registro de contabilidad");
	}

	private void rellenarTabla() {
		DefaultTableModel tableModel = (DefaultTableModel) tableHistorial.getModel();
		tableModel.setRowCount(0);
		DefaultTableModel model = (DefaultTableModel) getTableExt().getModel();
		model.setRowCount(0);
		double precio = 0;
		for (Factura factura : service.getFacturas()) {
            Object[] rowData = {
                factura.getConcepto().toString(), 
                factura.getFecha(),  
                String.format("%.2f",  factura.getImporte())
                
            };
            precio += factura.getImporte();
            tableModel.addRow(rowData);  
        }
		listener();
		getLblPrecioReal().setText(String.format("%.2f",precio));
	}

	private void listener() {
		// Obtener el modelo de selección del JTable
        ListSelectionModel selectionModel = getTableHistorial().getSelectionModel();
        selectionModel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); // Solo permite una selección a la vez

        // Agregar un ListSelectionListener para escuchar cuando una fila es seleccionada
        selectionModel.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent event) {
                // Verificar si el evento es de ajuste final (para evitar dos veces el evento)
                if (!event.getValueIsAdjusting()) {
                    // Obtener la fila seleccionada
                    int selectedRow = getTableHistorial().getSelectedRow();
                    if (selectedRow != -1) { // Si hay una fila seleccionada
                        if (comprobarEsMechardising(selectedRow)) {
                        	rellenarTablaExp(selectedRow);
                        } else {
                        	DefaultTableModel model = (DefaultTableModel) getTableExt().getModel();
                    		model.setRowCount(0);
                        }
                    }
                }
            }
        });
	}
	
	private void rellenarTablaExp(int selectedRow) {
		List<Object[]> array = service.getVentasMerch(selectedRow);
		DefaultTableModel model = (DefaultTableModel) getTableExt().getModel();
		model.setRowCount(0);

		for (Object[] o : array) {
            Object[] rowData = {
                o[0], 
                o[1],  
                o[2], 
                o[3]
            };
            model.addRow(rowData);  
        }
	}

	
	private boolean comprobarEsMechardising(int selectedRow) {
        String concepto = (String) getTableHistorial().getValueAt(selectedRow, 0);
        if (concepto == Concepto.MERCHANDISING.toString()) {
        	return true;
        }
		return false;
	}

	private JPanel getPanelSuperior() {
		if (panelSuperior == null) {
			panelSuperior = new JPanel();
			panelSuperior.setBackground(Color.WHITE);
			panelSuperior.setLayout(new GridLayout(1, 2, 0, 0));
			panelSuperior.add(getPanelFechas());
			panelSuperior.add(getPanel_2());
		}
		return panelSuperior;
	}
	private JPanel getPanelFechas() {
		if (panelFechas == null) {
			panelFechas = new JPanel();
			panelFechas.setBackground(Color.WHITE);
			panelFechas.add(getLblFechaInicio());
			panelFechas.add(getDcFechaInicio());
			panelFechas.add(getLblFechaFin());
			panelFechas.add(getDcFechaFinal());
			panelFechas.add(getBtnFiltrar());
		}
		return panelFechas;
	}
	private JPanel getPanel_2() {
		if (panel_2 == null) {
			panel_2 = new JPanel();
			panel_2.setBackground(Color.WHITE);
		}
		return panel_2;
	}
	private JLabel getLblFechaInicio() {
		if (lblFechaInicio == null) {
			lblFechaInicio = new JLabel("Fecha inicio:");
			lblFechaInicio.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblFechaInicio;
	}
	private JDateChooser getDcFechaInicio() {
		if (dcFechaInicio == null) {
			dcFechaInicio = new JDateChooser();
			dcFechaInicio.setDateFormatString("dd/MM/yyyy");
			dcFechaInicio.setPreferredSize(new Dimension(90, 19));
		}
		return dcFechaInicio;
	}
	private JLabel getLblFechaFin() {
		if (lblFechaFin == null) {
			lblFechaFin = new JLabel("Fecha final:");
			lblFechaFin.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return lblFechaFin;
	}
	private JDateChooser getDcFechaFinal() {
		if (dcFechaFinal == null) {
			dcFechaFinal = new JDateChooser();
			dcFechaFinal.setDateFormatString("dd/MM/yyyy");
			dcFechaFinal.setPreferredSize(new Dimension(90, 19));
		}
		return dcFechaFinal;
	}
	private JButton getBtnFiltrar() {
		if (btnFiltrar == null) {
			btnFiltrar = new JButton("Filtrar");
			btnFiltrar.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					filtrar();
					DefaultTableModel model = (DefaultTableModel) getTableExt().getModel();
					model.setRowCount(0);
				}
			});
			btnFiltrar.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnFiltrar;
	}
	
	private void filtrar() {
		if (compruebaDateChooser()) {
			List<Factura> facturas = service.getFacturas(getDcFechaInicio().getDate()
					, getDcFechaFinal().getDate());
			rellenarTablaFiltro(facturas);
		}
	}
	
	private void rellenarTablaFiltro(List<Factura> facturas) {
		DefaultTableModel model = (DefaultTableModel) getTableHistorial().getModel();
		model.setRowCount(0);
        double precio = 0;

		for (Factura factura : facturas) {
            Object[] rowData = {
                factura.getConcepto().toString(), 
                factura.getFecha(),  
                factura.getImporte()
            };
            precio += factura.getImporte();
            model.addRow(rowData);  
        }
		listener();
		getLblPrecioReal().setText(String.format("%.2f",precio));
	}

	private boolean compruebaDateChooser() {
		Date fechaIni = getDcFechaInicio().getDate();
		Date fechaFin = getDcFechaFinal().getDate();
		if (fechaFin == null || fechaIni == null) {
            JOptionPane.showMessageDialog(this, "Formato de fecha inválido. Por favor usa dd-MM-yyyy.", 
                    "Advertencia", JOptionPane.WARNING_MESSAGE);
            getDcFechaFinal().setDate(null);
            getDcFechaInicio().setDate(null);
			return false;
		}
		else if (fechaFin.before(fechaIni)) {
			JOptionPane.showMessageDialog(this, "La fecha final debe ser anterior a la inicial", 
                    "Advertencia", JOptionPane.WARNING_MESSAGE);
			getDcFechaFinal().setDate(null);
	        getDcFechaInicio().setDate(null);
			return false;
		}
		return true;
		
	}

	private JPanel getPanelDerecho() {
		if (panelDerecho == null) {
			panelDerecho = new JPanel();
			panelDerecho.setBackground(Color.WHITE);
			panelDerecho.setLayout(new BorderLayout(0, 0));
			panelDerecho.add(getScrollPaneExt());
		}
		return panelDerecho;
	}
	private JPanel getPanelIzq() {
		if (panelIzq == null) {
			panelIzq = new JPanel();
			panelIzq.setBackground(Color.WHITE);
			panelIzq.setLayout(new BorderLayout(0, 0));
			panelIzq.add(getScrollPaneFacturas());
			
		}
		return panelIzq;
	}
	private JScrollPane getScrollPaneFacturas() {
		if (scrollPaneFacturas == null) {
			scrollPaneFacturas = new JScrollPane();
			scrollPaneFacturas.setViewportView(getTableHistorial());
		}
		return scrollPaneFacturas;
	}
	private JTable getTableHistorial() {
		if (tableHistorial == null) {
			tableHistorial = new JTable();
			tableHistorial.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			tableHistorial.getTableHeader().setReorderingAllowed(false);
			tableHistorial.setModel(new DefaultTableModel(
				new Object[][] {
				},
				new String[] {
					"Concepto", "Fecha", "Total"
				}
				
			) {
				private static final long serialVersionUID = 1L;

				@Override
				    public boolean isCellEditable(int row, int column) {
				        return false;  // Ninguna celda es editable
				    }
			});
		}
		return tableHistorial;
	}
	private JPanel getPanelSur() {
		if (panelSur == null) {
			panelSur = new JPanel();
			panelSur.setLayout(new GridLayout(1, 2, 0, 0));
			panelSur.add(getPanel());
			panelSur.add(getPanelAtras());
		}
		return panelSur;
	}
	private JPanel getPanel() {
		if (panel == null) {
			panel = new JPanel();
			panel.setBackground(Color.WHITE);
		}
		return panel;
	}
	private JPanel getPanelAtras() {
		if (panelAtras == null) {
			panelAtras = new JPanel();
			panelAtras.setBackground(Color.WHITE);
			panelAtras.add(getBtnAtras());
		}
		return panelAtras;
	}
	private JButton getBtnAtras() {
		if (btnAtras == null) {
			btnAtras = new JButton("Atras");
			btnAtras.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					salir();
				}
			});
			btnAtras.setFont(new Font("Tahoma", Font.PLAIN, 12));
		}
		return btnAtras;
	}
	private void salir() {
		int value = JOptionPane.showConfirmDialog(contentPane, "¿Está seguro de salir?\nVolverá al menú principal");
		if(value==JOptionPane.OK_OPTION) {
			dispose();
		}
	}
	private JPanel getPanelCentral() {
		if (panelCentral == null) {
			panelCentral = new JPanel();
			panelCentral.setBackground(Color.WHITE);
			panelCentral.setLayout(new GridLayout(3, 1, 0, 0));
			panelCentral.add(getPanel_1());
			panelCentral.add(getPanel_3());
		}
		return panelCentral;
	}
	private JPanel getPanel_1() {
		if (panel_1 == null) {
			panel_1 = new JPanel();
			panel_1.setBackground(Color.WHITE);
		}
		return panel_1;
	}
	private JPanel getPanel_3() {
		if (panel_3 == null) {
			panel_3 = new JPanel();
			panel_3.setBackground(Color.WHITE);
			panel_3.add(getLblPrecio());
			panel_3.add(getLblPrecioReal());
			panel_3.add(getLbDolar());
		}
		return panel_3;
	}
	private JLabel getLblPrecio() {
		if (lblPrecio == null) {
			lblPrecio = new JLabel("Precio:");
			lblPrecio.setFont(new Font("Tahoma", Font.PLAIN, 18));
		}
		return lblPrecio;
	}
	private JLabel getLblPrecioReal() {
		if (lblPrecioReal == null) {
			lblPrecioReal = new JLabel("0");
			lblPrecioReal.setFont(new Font("Tahoma", Font.PLAIN, 18));
		}
		return lblPrecioReal;
	}
	private JLabel getLbDolar() {
		if (lbDolar == null) {
			lbDolar = new JLabel("€");
			lbDolar.setFont(new Font("Tahoma", Font.PLAIN, 18));
		}
		return lbDolar;
	}
	private JScrollPane getScrollPaneExt() {
		if (scrollPaneExt == null) {
			scrollPaneExt = new JScrollPane();
			scrollPaneExt.setViewportView(getTableExt());
		}
		return scrollPaneExt;
	}
	private JTable getTableExt() {
		if (tableExt == null) {
			tableExt = new JTable();
			tableExt.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			tableExt.getTableHeader().setReorderingAllowed(false);
			tableExt.setModel(new DefaultTableModel(
				new Object[][] {
				},
				new String[] {
					"Nombre producto", "Unidades", "Precio", "Precio total"
				}
			));
		}
		return tableExt;
	}
}
