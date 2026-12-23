package ips.ui.entradas;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.time.Instant;
import java.util.Date;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;

import com.toedter.calendar.JDateChooser;

import ips.service.EntradasService;
import ips.ui.sesion.SwingVentanaAministrador;
import ips.util.Util;

public class SwingNuevoAbono extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel panelSesion;

    private EntradasService serviceManager;
    private JLabel lblNombre, lblApellidos, lblTelefono, lblDireccion, lblTribuna, lblSeccion;
    private JTextField txtNombre, txtApellidos, txtTelefono, txtDireccion;
    private JButton btnConfirmar;
    private JLabel lblPrecio;
    private JLabel lblFechaDeNacimiento;
    private JComboBox<Object> cBTribuna;
    private JComboBox<Object> cBSeccion;

	private JDateChooser dcFecha;
	private JLabel lblFila;
	private JSpinner spinnerFila;
	private JSpinner spinnerAsiento;
	private JLabel lblAsiento;

    public SwingNuevoAbono(EntradasService serviceManager) {
        this.serviceManager = serviceManager;
        setTitle("Gestión abonos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 833, 539);
        getContentPane().add(getPanelSesion(), BorderLayout.CENTER);
        
        setLocationRelativeTo(null); 
        
        setIconImage(
				Toolkit.getDefaultToolkit().getImage(SwingVentanaAministrador.class.getResource("/ips/img/logo.png")));
		setTitle("Innovazione Progretti Sportiva España : Abono : Crear Nuevo Abono");
    }

    private JPanel getPanelSesion() {
        if (panelSesion == null) {
            panelSesion = new JPanel();
            panelSesion.setBackground(Color.WHITE);
            panelSesion.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            panelSesion.setLayout(new GridLayout(0, 2, 10, 10));

            panelSesion.add(getLblNombre());
            panelSesion.add(getTxtNombre());

            panelSesion.add(getLblApellidos());
            panelSesion.add(getTxtApellidos());

            panelSesion.add(getLblFechaDeNacimiento());
            panelSesion.add(getDcFecha());

            panelSesion.add(getLblTelefono());
            panelSesion.add(getTxtTelefono());

            panelSesion.add(getLblDireccion());
            panelSesion.add(getTxtDireccion());

            panelSesion.add(new JSeparator(SwingConstants.HORIZONTAL));
            panelSesion.add(new JLabel("Asiento", SwingConstants.CENTER));

            panelSesion.add(getLblTribuna());
            panelSesion.add(getCBTribuna());

            panelSesion.add(getLblSeccion());
            panelSesion.add(getCBSeccion());
            panelSesion.add(getLblFila());
            panelSesion.add(getSpinnerFila());
            panelSesion.add(getLblAsiento());
            panelSesion.add(getSpinnerAsiento());
            panelSesion.add(getLblPrecio());
            panelSesion.add(getBtnConfirmar());
        }
        return panelSesion;
    }

    private JLabel getLblNombre() {
        if (lblNombre == null) {
            lblNombre = new JLabel("Nombre:");
        }
        return lblNombre;
    }

    private JTextField getTxtNombre() {
        if (txtNombre == null) {
            txtNombre = new JTextField(20);
        }
        return txtNombre;
    }

    private JLabel getLblApellidos() {
        if (lblApellidos == null) {
            lblApellidos = new JLabel("Apellidos:");
        }
        return lblApellidos;
    }

    private JTextField getTxtApellidos() {
        if (txtApellidos == null) {
            txtApellidos = new JTextField(20);
        }
        return txtApellidos;
    }

    private JLabel getLblTelefono() {
        if (lblTelefono == null) {
            lblTelefono = new JLabel("Número de teléfono:");
        }
        return lblTelefono;
    }

    private JTextField getTxtTelefono() {
        if (txtTelefono == null) {
            txtTelefono = new JTextField(20);
        }
        return txtTelefono;
    }

    private JLabel getLblDireccion() {
        if (lblDireccion == null) {
            lblDireccion = new JLabel("Dirección:");
        }
        return lblDireccion;
    }

    private JTextField getTxtDireccion() {
        if (txtDireccion == null) {
            txtDireccion = new JTextField(20);
        }
        return txtDireccion;
    }

    private JLabel getLblTribuna() {
        if (lblTribuna == null) {
            lblTribuna = new JLabel("Tribuna:");
        }
        return lblTribuna;
    }

    private JLabel getLblSeccion() {
        if (lblSeccion == null) {
            lblSeccion = new JLabel("Sección:");
        }
        return lblSeccion;
    }

    private JButton getBtnConfirmar() {
        if (btnConfirmar == null) {
            btnConfirmar = new JButton("Confirmar");
            btnConfirmar.addActionListener(new ActionListener() {
            	@Override
				public void actionPerformed(ActionEvent e) {
            		intentoCompra();
            		
            	}
            });
        }
        return btnConfirmar;
    }
    
    private void intentoCompra() {
		if(comprobarDatos()) {
			if(comprarAbono()) {
				JOptionPane.showMessageDialog(this, "Abono comprado correctamente", "Operacion exitosa", JOptionPane.PLAIN_MESSAGE);
				dispose();
			}else {
				JOptionPane.showMessageDialog(this, serviceManager.getErrorAbono(), "Operacion fallida", JOptionPane.ERROR_MESSAGE);
			}
			
			
			
		}else {
			JOptionPane.showMessageDialog(this, "Asegurese de rellenar todos los campos", "Error en el formulario", JOptionPane.ERROR_MESSAGE);
		}
	}
    
    private boolean comprarAbono() {
    	String nombre = txtNombre.getText();
    	String apellidos = txtApellidos.getText();
    	String telefono = txtTelefono.getText();
    	String direccion = txtDireccion.getText();
    	
    	Date fechaNacimiento = dcFecha.getDate();
    	String tribuna = (String)cBTribuna.getSelectedItem();
    	String seccion = (String)cBSeccion.getSelectedItem();
    	double precio = serviceManager.getPrecio(getDcFecha().getDate(),(String)getCBTribuna().getSelectedItem());
    	int fila = (int)getSpinnerFila().getValue() - 1;
    	int asiento = (int)getSpinnerAsiento().getValue() - 1;
    	return serviceManager.comprarAbono(nombre,apellidos,telefono,direccion,fechaNacimiento,tribuna,seccion,precio,fila,asiento);
		
	}

	private boolean comprobarDatos() {
        if (Util.vacioOBlanco(txtNombre.getText())) {
			return false;
		}
        if (Util.vacioOBlanco(txtApellidos.getText())) {
			return false;
		}
        if (Util.vacioOBlanco(txtTelefono.getText()) || !Util.esNumero(txtTelefono.getText())) {
			return false;
		}
        if (Util.vacioOBlanco(txtDireccion.getText())) {
			return false;
		}

        if (dcFecha.getDate()== null) {
			return false;
		}

        if (cBTribuna.getSelectedItem() == null || cBSeccion.getSelectedItem() == null) {
			return false;
		}
       
        
        return true;
		
	}
    
	private JLabel getLblPrecio() {
		if (lblPrecio == null) {
			lblPrecio = new JLabel("Precio: -");
		}
		return lblPrecio;
	}
	private JLabel getLblFechaDeNacimiento() {
		if (lblFechaDeNacimiento == null) {
			lblFechaDeNacimiento = new JLabel("Fecha de nacimiento: ");
		}
		return lblFechaDeNacimiento;
	}
	private JDateChooser getDcFecha() {
		if (dcFecha == null) {
			dcFecha = new JDateChooser();
			dcFecha.setDateFormatString("dd/MM/yyyy");
			dcFecha.setVisible(true);
			dcFecha.setMaxSelectableDate(Date.from(Instant.now()));
			
			dcFecha.addPropertyChangeListener("date", new PropertyChangeListener() {
				@Override
				public void propertyChange(PropertyChangeEvent evt) {
					updatePrecio();
				}
	        });
			
		}
		return dcFecha;
	}
	private JComboBox<?> getCBTribuna() {
		if (cBTribuna == null) {
			cBTribuna = new JComboBox<Object>(serviceManager.getTribunas());
			cBTribuna.setBackground(Color.WHITE);
			cBTribuna.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					updatePrecio();
				}

			});
			cBTribuna.setSelectedIndex(0);
		}
		return cBTribuna;
	}

	private JComboBox<?> getCBSeccion() {
		if (cBSeccion == null) {
			cBSeccion = new JComboBox<Object>(serviceManager.getSecciones());
			cBSeccion.setBackground(Color.WHITE);
			cBSeccion.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					updatePrecio();
				}
			});
			cBSeccion.setSelectedIndex(0);
		}
		return cBSeccion;
	}
	
	private void updatePrecio() {
		getLblPrecio();
		if((String)getCBTribuna().getSelectedItem() != null) {
			lblPrecio.setText("Precio: " +  serviceManager.getPrecio(getDcFecha().getDate(),(String)getCBTribuna().getSelectedItem()));
		}else {
			lblPrecio.setText("Precio: -");
		}
		repaint();
		revalidate();
		
	}
	
	
	private JLabel getLblFila() {
		if (lblFila == null) {
			lblFila = new JLabel("Fila:");
		}
		return lblFila;
	}
	private JSpinner getSpinnerFila() {
		if (spinnerFila == null) {
			spinnerFila = new JSpinner();
			spinnerFila.setModel(new SpinnerNumberModel(1, 1, 10, 1));
		}
		return spinnerFila;
	}
	private JSpinner getSpinnerAsiento() {
		if (spinnerAsiento == null) {
			spinnerAsiento = new JSpinner();
			spinnerAsiento.setModel(new SpinnerNumberModel(1, 1, 15, 1));
		}
		return spinnerAsiento;
	}
	private JLabel getLblAsiento() {
		if (lblAsiento == null) {
			lblAsiento = new JLabel("Asiento:");
		}
		return lblAsiento;
	}
	}
