package ips.ui.entradas;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;

import ips.repository.GestionEntradas;
import ips.service.EntradasService;
import ips.ui.sesion.SwingVentanaAministrador;

public class SwingCompraAbonos extends JFrame {
    
    private static final long serialVersionUID = 1L;

    private JPanel mainPanel;
    private JPanel panelSesion;
    private JLabel lblTexto;
    private JLabel lblDni;
    private JTextField textField;
    private JButton btnSesion;
    
    private EntradasService serviceManager;
    private JPanel panelOpciones;
    private JButton btnCancelar;
    private JPanel panelSuperior;
    private JScrollPane scrollPane;

    private String[][] asientos;
    private Component verticalStrut;
    private JPanel panel;
    private JLabel lblDatosUsuario;
    private JLabel lblPartidoMostrando;
    private JPanel panelSuplemento;
    private JButton btnSuplemento;
    private JLabel lblSiguientePartido;
    private JLabel lblSuplemento;

    public SwingCompraAbonos(EntradasService serviceManager) {
        this.serviceManager = serviceManager;
        setTitle("Gestión Abonos");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(945, 539);
        
        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(getMainPanel(), BorderLayout.CENTER);
        setLocationRelativeTo(null); 
        setIconImage(
				Toolkit.getDefaultToolkit().getImage(SwingVentanaAministrador.class.getResource("/ips/img/logo.png")));
		setTitle("Innovazione Progretti Sportiva España : Gestion de abonos");
    }

    private JPanel getMainPanel() {
        if (mainPanel == null) {
            mainPanel = new JPanel(new BorderLayout());
            
            // Panel superior con los elementos de sesión
            mainPanel.add(getPanelSesion(), BorderLayout.NORTH);
            
            // Panel para mostrar la tabla de asientos
            mainPanel.add(getPanelSuperior(), BorderLayout.CENTER);
            
            // Panel inferior con el botón de cancelar
            mainPanel.add(getPanelOpciones(), BorderLayout.SOUTH);
        }
        return mainPanel;
    }

    private JPanel getPanelSesion() {
        if (panelSesion == null) {
            panelSesion = new JPanel();
            panelSesion.setBackground(Color.WHITE);
            panelSesion.setLayout(new BoxLayout(panelSesion, BoxLayout.Y_AXIS));
            panelSesion.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); 
            
            // Añadir elementos al panel de sesión
            panelSesion.add(getLblTexto());
            panelSesion.add(Box.createVerticalStrut(10));
            panelSesion.add(getLblDni());
            panelSesion.add(getTextField());
            panelSesion.add(getBtnSesion());
            panelSesion.add(Box.createVerticalStrut(15));
            panelSesion.add(getLblSiguientePartido());
            panelSesion.add(getPanelSuplemento());
            panelSesion.add(getVerticalStrut());
            panelSesion.add(getPanel());
        }
        return panelSesion;
    }

    private JLabel getLblTexto() {
        if (lblTexto == null) {
            lblTexto = new JLabel("Inicie sesión para obtener los datos de su abono o para comprar uno asignado a este DNI");
            lblTexto.setAlignmentX(Component.CENTER_ALIGNMENT);
        }
        return lblTexto;
    }

    private JLabel getLblDni() {
        if (lblDni == null) {
            lblDni = new JLabel("Introduzca su DNI: ");
            lblDni.setAlignmentX(Component.CENTER_ALIGNMENT);
        }
        return lblDni;
    }

    private JTextField getTextField() {
        if (textField == null) {
            textField = new JTextField(15);
            textField.setMaximumSize(new Dimension(200, 30));
            textField.addActionListener(new ActionListener() {
                @Override
				public void actionPerformed(ActionEvent e) {
                    if (!textField.getText().isBlank()) {
                        serviceManager.setSelectedDni(textField.getText());
                    }
                }
            });
        }
        
      
        return textField;
    }

    private JButton getBtnSesion() {
        if (btnSesion == null) {
            btnSesion = new JButton("Inicia sesión");
            btnSesion.addActionListener(new ActionListener() {
                @Override
				public void actionPerformed(ActionEvent e) {
                    serviceManager.setSelectedDni(getTextField().getText());
                    if (serviceManager.iniciaSesion()) {
                        updateData();
                    } else {
                        SwingNuevoAbono sna = new SwingNuevoAbono(serviceManager);
                        sna.setVisible(true);
                    }
                }
            });
            btnSesion.setAlignmentX(Component.CENTER_ALIGNMENT);
        }
        return btnSesion;
    }

    private JPanel getPanelOpciones() {
        if (panelOpciones == null) {
            panelOpciones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            panelOpciones.setBackground(Color.WHITE);
            panelOpciones.add(getBtnCancelar());
        }
        return panelOpciones;
    }

    private JButton getBtnCancelar() {
        if (btnCancelar == null) {
            btnCancelar = new JButton("Cancelar");
            btnCancelar.addActionListener(new ActionListener() {
                @Override
				public void actionPerformed(ActionEvent e) {
                    dispose();
                }
            });
            btnCancelar.setFont(new Font("Tahoma", Font.PLAIN, 17));
        }
        return btnCancelar;
    }

    private JPanel getPanelSuperior() {
        if (panelSuperior == null) {
            panelSuperior = new JPanel(new BorderLayout());
            panelSuperior.setBackground(Color.WHITE);
            panelSuperior.add(getScrollPane(), BorderLayout.CENTER);
        }
        return panelSuperior;
    }

    private JScrollPane getScrollPane() {
        if (scrollPane == null) {
            scrollPane = new JScrollPane();
            scrollPane.setBackground(Color.WHITE);
            scrollPane.setPreferredSize(new Dimension(500, 300));
        }
        return scrollPane;
    }

    private String[][] getMatrizEntradas(String tribuna, String seccion) {
        return serviceManager.getMatrizEntradas(tribuna, seccion, -1);
    }

   

    private void mostrarAsientos() {
        asientos = getMatrizEntradas(serviceManager.getUserTribuna(), serviceManager.getUserSeccion());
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

        JTable table = new JTable(matrizObj, columnNames);
        table.setDefaultRenderer(Object.class, new CustomCellRenderer());
        table.setFillsViewportHeight(true);
        scrollPane.setViewportView(table);

        table.revalidate();
        table.repaint();
        scrollPane.revalidate();
        scrollPane.repaint();
    }

    static class CustomCellRenderer extends DefaultTableCellRenderer {
        private static final long serialVersionUID = 1L;

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            Component cell = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            String cellValue = (String) value;

            if (cellValue.equals(GestionEntradas.ASIENTO_ENTRADA)) {
                cell.setBackground(Color.RED);
                cell.setForeground(Color.RED);
            } else if (cellValue.equals(GestionEntradas.ASIENTO_ABONO)) {
                cell.setForeground(Color.BLUE);
                cell.setBackground(Color.BLUE);
            } else {
                cell.setForeground(Color.GREEN);
                cell.setBackground(Color.GREEN);
            }

            return cell;
        }
    }
    
    private void updateData() {
        mostrarAsientos();
        getLblDatosUsuario().setText("Su abono está asignado al asiento: Tribuna: " + serviceManager.getUserTribuna() + 
                " - Sección: " + serviceManager.getUserSeccion() + " |  Fila: " + (serviceManager.getUserFila() + 1) + " - Asiento: " + (serviceManager.getUserAsiento() + 1));
        getLblPartidoMostrando().setText("Mostrando: Tribuna: " + serviceManager.getUserTribuna() + 
                " - Sección: " + serviceManager.getUserSeccion());
        if(serviceManager.esSiguientePartidoEspecial()) {
        	getBtnSuplemento().setVisible(true);
        	getLblSuplemento().setText("Se requiere un pago extra para el siguiente partido.");
        }
        
        repaint();
    }
    
    public void ocultarSuplemento() {
    	getBtnSuplemento().setVisible(false);
    	getLblSuplemento().setText("");
    }
	private Component getVerticalStrut() {
		if (verticalStrut == null) {
			verticalStrut = Box.createVerticalStrut(15);
		}
		return verticalStrut;
	}
	private JPanel getPanel() {
		if (panel == null) {
			panel = new JPanel();
			panel.setLayout(new GridLayout(0, 2, 0, 0));
			panel.add(getLblPartidoMostrando());
			panel.add(getLblDatosUsuario());
		}
		return panel;
	}
	private JLabel getLblDatosUsuario() {
		if (lblDatosUsuario == null) {
			lblDatosUsuario = new JLabel("");
			lblDatosUsuario.setHorizontalAlignment(SwingConstants.RIGHT);
		}
		return lblDatosUsuario;
	}
	private JLabel getLblPartidoMostrando() {
		if (lblPartidoMostrando == null) {
			lblPartidoMostrando = new JLabel("");
			lblPartidoMostrando.setHorizontalAlignment(SwingConstants.LEFT);
		}
		return lblPartidoMostrando;
	}
	private JPanel getPanelSuplemento() {
		if (panelSuplemento == null) {
			panelSuplemento = new JPanel();
			panelSuplemento.setBackground(Color.WHITE);
			panelSuplemento.add(getLblSuplemento());
			panelSuplemento.add(getBtnSuplemento());
		}
		return panelSuplemento;
	}
	private JButton getBtnSuplemento() {
		if (btnSuplemento == null) {
			btnSuplemento = new JButton("Pagar suplemento");
			btnSuplemento.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					crearVentanaSuplemento();
				}
			
			});
			btnSuplemento.setVisible(false);
		}
		return btnSuplemento;
	}
	
	private void crearVentanaSuplemento() {
		SwingPagoSuplemento sps = new SwingPagoSuplemento(serviceManager,this);
		sps.setVisible(true);
	}
	private JLabel getLblSiguientePartido() {
		if (lblSiguientePartido == null) {
			lblSiguientePartido = new JLabel("Siguiente partido: No hay partidos");
			String partido = serviceManager.getSiguientePartido();
			if(partido != null) {
				lblSiguientePartido.setText("Siguiente partido: " + partido);
			}
			lblSiguientePartido.setAlignmentX(0.5f);
		}
		return lblSiguientePartido;
	}
	private JLabel getLblSuplemento() {
		if (lblSuplemento == null) {
			lblSuplemento = new JLabel("");
		}
		return lblSuplemento;
	}
}
