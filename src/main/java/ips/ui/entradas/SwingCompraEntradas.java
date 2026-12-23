

package ips.ui.entradas;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dialog.ModalExclusionType;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Panel;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;

import ips.repository.GestionEntradas;
import ips.service.EntradasService;
import ips.ui.sesion.SwingVentanaAministrador;

public class SwingCompraEntradas extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private JPanel contentPane;
	private JLabel lblCompra;
	private Panel panel;
	private JComboBox<?> cBTribuna;
	private JComboBox<?> cBSeccion;
	private JLabel lblNewLabel;
	private JLabel lblSeccion;
	private JLabel lblNumeroDeAsientos;
	private JSpinner spinnerNumeroDeAsientos;

	private EntradasService serviceManage;
	private JPanel panelOpciones;
	private JButton btnCancelar;
	private JButton btnConfirmar;
	private JPanel panel_1;

	
	String[][] asientos;
	private JPanel panel_2;
	private JLabel lblNewLabel_1_1;
	private JComboBox<?> comboBoxPartidos;
	private JPanel panel_3;
	private JScrollPane scrollPane;
	private JLabel lblWarning;

	/**
	 * Create the frame.
	 */
	public SwingCompraEntradas(EntradasService serviceManage) {
		setTitle("Entradas");
		setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
		this.serviceManage = serviceManage;
		setResizable(false);
		setAlwaysOnTop(true);
		setBounds(100, 100, 944, 530);
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		contentPane.add(getLblCompra(), BorderLayout.NORTH);
		contentPane.add(getPanel(), BorderLayout.CENTER);
		contentPane.add(getPanelOpciones(), BorderLayout.SOUTH);
		contentPane.add(getPanel_1(), BorderLayout.EAST);
		setLocationRelativeTo(null); 
		updateAsientos();
		setIconImage(
				Toolkit.getDefaultToolkit().getImage(SwingVentanaAministrador.class.getResource("/ips/img/logo.png")));
		setTitle("Innovazione Progretti Sportiva España : Compra de entradas");
	}

	private JLabel getLblCompra() {
		if (lblCompra == null) {
			lblCompra = new JLabel("Compra de entradas");
			lblCompra.setFont(new Font("Tahoma", Font.PLAIN, 34));
			lblCompra.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return lblCompra;
	}
	private Panel getPanel() {
		if (panel == null) {
			panel = new Panel();
			panel.setLayout(new GridLayout(3, 2, 0, 0));
			panel.add(getLblNewLabel());
			panel.add(getCBTribuna());
			panel.add(getLblSeccion());
			panel.add(getCBSeccion());
			panel.add(getLblNumeroDeAsientos());
			panel.add(getSpinnerNumeroDeAsientos());
		}
		return panel;
	}
	private JComboBox<?> getCBTribuna() {
		if (cBTribuna == null) {
			cBTribuna = new JComboBox<Object>(serviceManage.getTribunas());
			cBTribuna.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					updateAsientos();
				}
			});
			cBTribuna.setSelectedIndex(0);
		}
		return cBTribuna;
	}
	private JComboBox<?> getCBSeccion() {
		if (cBSeccion == null) {
			cBSeccion = new JComboBox<Object>(serviceManage.getSecciones());
			cBSeccion.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					updateAsientos();
				}
			});
			cBSeccion.setSelectedIndex(0);
		}
		return cBSeccion;
	}
	private JLabel getLblNewLabel() {
		if (lblNewLabel == null) {
			lblNewLabel = new JLabel("Tribuna:");
			lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 29));
			lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return lblNewLabel;
	}
	private JLabel getLblSeccion() {
		if (lblSeccion == null) {
			lblSeccion = new JLabel("Sección:");
			lblSeccion.setFont(new Font("Tahoma", Font.PLAIN, 29));
			lblSeccion.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return lblSeccion;
	}
	private JLabel getLblNumeroDeAsientos() {
		if (lblNumeroDeAsientos == null) {
			lblNumeroDeAsientos = new JLabel("Numero de asientos deseados:");
			lblNumeroDeAsientos.setHorizontalAlignment(SwingConstants.CENTER);
			lblNumeroDeAsientos.setFont(new Font("Tahoma", Font.PLAIN, 29));
		}
		return lblNumeroDeAsientos;
	}
	private JSpinner getSpinnerNumeroDeAsientos() {
		if (spinnerNumeroDeAsientos == null) {
			spinnerNumeroDeAsientos = new JSpinner();
			spinnerNumeroDeAsientos.setModel(new SpinnerNumberModel(1, 0, serviceManage.getMaxAsientos(), 1));
		}
		return spinnerNumeroDeAsientos;
	}
	
	private JPanel getPanelOpciones() {
		if (panelOpciones == null) {
			panelOpciones = new JPanel();
			panelOpciones.setLayout(new GridLayout(0, 2, 0, 0));
			panelOpciones.add(getBtnCancelar());
			panelOpciones.add(getBtnConfirmar());
		}
		return panelOpciones;
	}
	private JButton getBtnCancelar() {
		if (btnCancelar == null) {
			btnCancelar = new JButton("Cancelar");
			btnCancelar.setFont(new Font("Tahoma", Font.PLAIN, 17));
			btnCancelar.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					dispose();
				}
			});
		}
		return btnCancelar;
	}
	private JButton getBtnConfirmar() {
		if (btnConfirmar == null) {
			btnConfirmar = new JButton("Confirmar");
			btnConfirmar.setFont(new Font("Tahoma", Font.PLAIN, 17));
			btnConfirmar.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					if(serviceManage.compraEntradas((String)getCBTribuna().getSelectedItem(),(String)getCBSeccion().getSelectedItem(),(int)getSpinnerNumeroDeAsientos().getValue(),getPartidoID())) {
						JOptionPane.showMessageDialog(getPanel(), "Entradas compradas", "Compra realizada.",JOptionPane.PLAIN_MESSAGE);
						updateAsientos();
						
					}else {
						JOptionPane.showMessageDialog(getPanel(), "Ha sucedido un error", "Compra no realizada.", JOptionPane.PLAIN_MESSAGE);
					}
					
				}
			});
		}
		return btnConfirmar;
	}
	private JPanel getPanel_1() {
		if (panel_1 == null) {
			panel_1 = new JPanel();
			panel_1.setBackground(Color.WHITE);
			panel_1.setLayout(new BorderLayout(0, 0));
			panel_1.add(getPanel_2(), BorderLayout.SOUTH);
			panel_1.add(getPanel_3(), BorderLayout.CENTER);
		}
		return panel_1;
	}
	
	private int getPartidoID() {
		return serviceManage.getPartidoId((String)getComboPartidos().getSelectedItem());
	}
	
	private String[][] getMatrizEntradas(String tribuna,String seccion){
		return serviceManage.getMatrizEntradas(tribuna,seccion,getPartidoID());
	}
	
	
	
	
	
	private void mostrarAsientos(String tribuna,String seccion) {
        asientos = getMatrizEntradas(tribuna, seccion);
        Object[][] matrizObj = new Object[asientos.length][asientos[0].length];
        for (int i = 0; i < asientos.length; i++) {
            for (int j = 0; j < asientos[i].length; j++) {
                matrizObj[i][j] = asientos[i][j];  
            }
        }
        
        String[] columnNames = new String[asientos[0].length];
        for (int i = 0; i < columnNames.length; i++) {
            columnNames[i] = "";  
        }
		JTable table = new JTable(matrizObj,columnNames);

        table.setDefaultRenderer(Object.class, new CustomCellRenderer());
        table.setFillsViewportHeight(true);
        scrollPane.setViewportView(table);

        // Actualiza visualización
        table.revalidate();
        table.repaint();
        scrollPane.revalidate();
        scrollPane.repaint();
       

	}
	 static class CustomCellRenderer extends DefaultTableCellRenderer{
		private static final long serialVersionUID = 1L;

			@Override
	        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
	            Component cell = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
	            String cellValue = (String)value;

	           
	            if (cellValue == GestionEntradas.ASIENTO_ENTRADA) {
	                cell.setBackground(Color.RED); 
	                cell.setForeground(Color.RED); 
	            } else if(cellValue == GestionEntradas.ASIENTO_ABONO){
	                cell.setForeground(Color.BLUE); 
	                cell.setBackground(Color.BLUE); 
	            }else {
	                cell.setForeground(Color.GREEN); 
	                cell.setBackground(Color.GREEN); 
	            }

	            return cell;
	        }
	    }
	
	 private JScrollPane getScrollPane() {

			if (scrollPane == null) {

				scrollPane = new JScrollPane();

				scrollPane.setPreferredSize(null);

			}

			return scrollPane;

		}

		

		private void updateAsientos() {
		getScrollPane();
		String tribuna, seccion;
		tribuna = (String)getCBTribuna().getSelectedItem();
		seccion = (String)getCBSeccion().getSelectedItem();
		mostrarAsientos(tribuna, seccion);
		//mostrarArray();
		repaint();
		revalidate();
	}
	
	void mostrarArray() {
		for (int i = 0; i < asientos.length; i++) {
			for (int j = 0; j < asientos[0].length; j++) {
				System.out.print(asientos[i][j] + " ");
			}
			System.out.println();
		}
	}
	private JPanel getPanel_2() {
		if (panel_2 == null) {
			panel_2 = new JPanel();
			panel_2.setBackground(Color.WHITE);
			panel_2.add(getLblNewLabel_1_1());
			panel_2.add(getComboPartidos());
			panel_2.add(getLblWarning());
		}
		return panel_2;
	}
	private JLabel getLblNewLabel_1_1() {
		if (lblNewLabel_1_1 == null) {
			lblNewLabel_1_1 = new JLabel("Partido: ");
		}
		return lblNewLabel_1_1;
	}
	private JComboBox<?> getComboPartidos() {
		if (comboBoxPartidos == null) {
			if(serviceManage.cargarPartidos().size() == 0) {
				getLblWarning().setVisible(true);
			}
			comboBoxPartidos = new JComboBox<>(serviceManage.cargarPartidos().toArray());
			comboBoxPartidos.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					updateAsientos();	
				}
			});
			
		}
		return comboBoxPartidos;
	}
	private JPanel getPanel_3() {
		if (panel_3 == null) {
			panel_3 = new JPanel();
			panel_3.setBackground(Color.WHITE);
			panel_3.add(getScrollPane_1());
		}
		return panel_3;
	}
	private JScrollPane getScrollPane_1() {
		if (scrollPane == null) {
			scrollPane = new JScrollPane();
			scrollPane.setPreferredSize((Dimension) null);
		}
		return scrollPane;
	}
	private JLabel getLblWarning() {
		if (lblWarning == null) {
			lblWarning = new JLabel("No hay partidos disponibles");
			lblWarning.setVisible(false);
		}
		return lblWarning;
	}
}
