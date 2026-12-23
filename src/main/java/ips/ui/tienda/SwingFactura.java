package ips.ui.tienda;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.SystemColor;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;

import ips.model.Merchandising;
import ips.service.FacturaGenerator;
import ips.util.Util;

public class SwingFactura extends JDialog {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	
	private List<Merchandising> listMerch;
	private FacturaGenerator generadorFactura;
	
	private JLabel lbDatos;
	private JPanel pnBotonera;
	private JButton btConfirmar;
	private JButton btCancelar;
	private JPanel pnFormulario;
	private JPanel pnNombreLabel;
	private JPanel pnNombreText;
	private JPanel pnDireccionLabel;
	private JPanel pnDireccionText;
	private JPanel pnNifLabel;
	private JPanel pnNifText;
	private JPanel pnTlfLabel;
	private JPanel pnTlfText;
	private JLabel lbNombre;
	private JTextField txNombre;
	private JLabel lbDireccion;
	private JLabel lbNif;
	private JLabel lbTlf;
	private JTextField txDireccion;
	private JTextField txNif;
	private JTextField txTlf;

	/**
	 * Create the frame.
	 */
	public SwingFactura(List<Merchandising> listaMerch) {
		this.listMerch= listaMerch;
		setIconImage(Toolkit.getDefaultToolkit().getImage(SwingFactura.class.getResource("/ips/img/logo.png")));
		setTitle("Innovazione Progretti Sportiva - Generar facturas");
		this.listMerch = listaMerch;
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 590, 267);
		contentPane = new JPanel();
		contentPane.setBackground(SystemColor.control);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		contentPane.add(getLbDatos(), BorderLayout.NORTH);
		contentPane.add(getPnBotonera(), BorderLayout.SOUTH);
		contentPane.add(getPnFormulario(), BorderLayout.CENTER);
	}

	private JLabel getLbDatos() {
		if (lbDatos == null) {
			lbDatos = new JLabel("Datos");
			lbDatos.setBackground(Color.WHITE);
			lbDatos.setHorizontalAlignment(SwingConstants.CENTER);
			lbDatos.setFont(new Font("Arial Black", Font.BOLD, 15));
		}
		return lbDatos;
	}
	private JPanel getPnBotonera() {
		if (pnBotonera == null) {
			pnBotonera = new JPanel();
			pnBotonera.setBackground(Color.WHITE);
			FlowLayout flowLayout = (FlowLayout) pnBotonera.getLayout();
			flowLayout.setHgap(30);
			pnBotonera.add(getBtConfirmar());
			pnBotonera.add(getBtCancelar());
		}
		return pnBotonera;
	}
	private JButton getBtConfirmar() {
		if (btConfirmar == null) {
			btConfirmar = new JButton("Confirmar");
			btConfirmar.setBackground(new Color(30, 217, 53));
			btConfirmar.setFont(new Font("Tahoma", Font.PLAIN, 10));
			btConfirmar.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					confirmar();
				}
			});
		}
		return btConfirmar;
	}
	
	private void confirmar() {
		if(comprobarDatos()) {
			generarFactura();
		}
	}

	private void generarFactura() {
		generadorFactura = new FacturaGenerator(getDatosCliente(), this.listMerch);
		if(generadorFactura.generarFactura()) {
			JOptionPane.showMessageDialog(contentPane, "¡Factura generada con éxito!\nPodrá encontrarla en el escritorio de su dispositivo");
			dispose();
			return;
		}
		JOptionPane.showMessageDialog(contentPane, "ERROR\nAlgo ha salido mal","ERROR",JOptionPane.ERROR_MESSAGE);
		dispose();
		return;

	}

	private String[] getDatosCliente() {
		String[] datos = new String[5];
		datos[0] = getTxNombre().getText();
		datos[1] = getTxDireccion().getText();
		datos[2] = getTxTlf().getText();
		datos[3] = getTxNif().getText();
		return datos;
	}

	private boolean comprobarDatos() {
		if(Util.vacioOBlanco(getTxDireccion().getText())) {
			JOptionPane.showMessageDialog(contentPane, "ERROR\nIntroduzca una dirección válida", "ERROR - Dirección inválida", JOptionPane.ERROR_MESSAGE);
			return false;
		}
		if(Util.vacioOBlanco(getTxNif().getText())) {
			JOptionPane.showMessageDialog(contentPane, "ERROR\nIntroduzca un NIF o DNI válido", "ERROR - NIF inválido", JOptionPane.ERROR_MESSAGE);
			return false;
		}
		if(Util.vacioOBlanco(getTxNombre().getText())) {
			JOptionPane.showMessageDialog(contentPane, "ERROR\nIntroduzca un nombre válido", "ERROR - Nombre inválido", JOptionPane.ERROR_MESSAGE);
			return false;
		}
		if(Util.vacioOBlanco(getTxTlf().getText())) {
			JOptionPane.showMessageDialog(contentPane, "ERROR\nIntroduzca un teléfono válido", "ERROR - Teléfono inválido", JOptionPane.ERROR_MESSAGE);
			return false;
		}
		return true;
	}

	private JButton getBtCancelar() {
		if (btCancelar == null) {
			btCancelar = new JButton("Cancelar");
			btCancelar.setForeground(new Color(255, 255, 255));
			btCancelar.setBackground(new Color(251, 65, 60));
			btCancelar.setFont(new Font("Tahoma", Font.PLAIN, 10));
		}
		return btCancelar;
	}
	private JPanel getPnFormulario() {
		if (pnFormulario == null) {
			pnFormulario = new JPanel();
			pnFormulario.setBackground(SystemColor.control);
			pnFormulario.setLayout(new GridLayout(4, 2, 0, 0));
			pnFormulario.add(getPnNombreLabel());
			pnFormulario.add(getPnNombreText());
			pnFormulario.add(getPnDireccionLabel());
			pnFormulario.add(getPnDireccionText());
			pnFormulario.add(getPnNifLabel());
			pnFormulario.add(getPnNifText());
			pnFormulario.add(getPnTlfLabel());
			pnFormulario.add(getPnTlfText());
		}
		return pnFormulario;
	}
	private JPanel getPnNombreLabel() {
		if (pnNombreLabel == null) {
			pnNombreLabel = new JPanel();
			pnNombreLabel.setBackground(Color.WHITE);
			pnNombreLabel.setLayout(new BorderLayout(0, 0));
			pnNombreLabel.add(getLbNombre(), BorderLayout.CENTER);
		}
		return pnNombreLabel;
	}
	private JPanel getPnNombreText() {
		if (pnNombreText == null) {
			pnNombreText = new JPanel();
			pnNombreText.setBackground(Color.LIGHT_GRAY);
			pnNombreText.setLayout(new BorderLayout(0, 0));
			pnNombreText.add(getTxNombre(), BorderLayout.CENTER);
		}
		return pnNombreText;
	}
	private JPanel getPnDireccionLabel() {
		if (pnDireccionLabel == null) {
			pnDireccionLabel = new JPanel();
			pnDireccionLabel.setBackground(Color.WHITE);
			pnDireccionLabel.setLayout(new BorderLayout(0, 0));
			pnDireccionLabel.add(getLbDireccion(), BorderLayout.CENTER);
		}
		return pnDireccionLabel;
	}
	private JPanel getPnDireccionText() {
		if (pnDireccionText == null) {
			pnDireccionText = new JPanel();
			pnDireccionText.setBackground(Color.LIGHT_GRAY);
			pnDireccionText.setLayout(new BorderLayout(0, 0));
			pnDireccionText.add(getTxDireccion());
		}
		return pnDireccionText;
	}
	private JPanel getPnNifLabel() {
		if (pnNifLabel == null) {
			pnNifLabel = new JPanel();
			pnNifLabel.setBackground(Color.WHITE);
			pnNifLabel.setLayout(new BorderLayout(0, 0));
			pnNifLabel.add(getLbNif(), BorderLayout.CENTER);
		}
		return pnNifLabel;
	}
	private JPanel getPnNifText() {
		if (pnNifText == null) {
			pnNifText = new JPanel();
			pnNifText.setBackground(Color.LIGHT_GRAY);
			pnNifText.setLayout(new BorderLayout(0, 0));
			pnNifText.add(getTxNif());
		}
		return pnNifText;
	}
	private JPanel getPnTlfLabel() {
		if (pnTlfLabel == null) {
			pnTlfLabel = new JPanel();
			pnTlfLabel.setBackground(Color.WHITE);
			pnTlfLabel.setLayout(new BorderLayout(0, 0));
			pnTlfLabel.add(getLbTlf(), BorderLayout.CENTER);
		}
		return pnTlfLabel;
	}
	private JPanel getPnTlfText() {
		if (pnTlfText == null) {
			pnTlfText = new JPanel();
			pnTlfText.setLayout(new BorderLayout(0, 0));
			pnTlfText.add(getTxTlf());
		}
		return pnTlfText;
	}
	private JLabel getLbNombre() {
		if (lbNombre == null) {
			lbNombre = new JLabel("Nombre completo o razón social:");
			lbNombre.setBackground(Color.WHITE);
			lbNombre.setHorizontalAlignment(SwingConstants.CENTER);
			lbNombre.setFont(new Font("Tahoma", Font.PLAIN, 10));
		}
		return lbNombre;
	}
	private JTextField getTxNombre() {
		if (txNombre == null) {
			txNombre = new JTextField();
			txNombre.setBackground(UIManager.getColor("window"));
			txNombre.setHorizontalAlignment(SwingConstants.CENTER);
			txNombre.setColumns(10);
		}
		return txNombre;
	}
	private JLabel getLbDireccion() {
		if (lbDireccion == null) {
			lbDireccion = new JLabel("Dirección de facturación");
			lbDireccion.setBackground(Color.WHITE);
			lbDireccion.setHorizontalAlignment(SwingConstants.CENTER);
			lbDireccion.setFont(new Font("Tahoma", Font.PLAIN, 10));
		}
		return lbDireccion;
	}
	private JLabel getLbNif() {
		if (lbNif == null) {
			lbNif = new JLabel("DNI o NIF de empresa");
			lbNif.setBackground(Color.WHITE);
			lbNif.setHorizontalAlignment(SwingConstants.CENTER);
			lbNif.setFont(new Font("Tahoma", Font.PLAIN, 10));
		}
		return lbNif;
	}
	private JLabel getLbTlf() {
		if (lbTlf == null) {
			lbTlf = new JLabel("Teléfono de contacto:");
			lbTlf.setBackground(Color.WHITE);
			lbTlf.setHorizontalAlignment(SwingConstants.CENTER);
			lbTlf.setFont(new Font("Tahoma", Font.PLAIN, 10));
		}
		return lbTlf;
	}
	private JTextField getTxDireccion() {
		if (txDireccion == null) {
			txDireccion = new JTextField();
			txDireccion.setBackground(UIManager.getColor("window"));
			txDireccion.setHorizontalAlignment(SwingConstants.CENTER);
			txDireccion.setColumns(10);
		}
		return txDireccion;
	}
	private JTextField getTxNif() {
		if (txNif == null) {
			txNif = new JTextField();
			txNif.setBackground(UIManager.getColor("window"));
			txNif.setHorizontalAlignment(SwingConstants.CENTER);
			txNif.setColumns(10);
		}
		return txNif;
	}
	private JTextField getTxTlf() {
		if (txTlf == null) {
			txTlf = new JTextField();
			txTlf.setBackground(UIManager.getColor("window"));
			txTlf.setHorizontalAlignment(SwingConstants.CENTER);
			txTlf.setColumns(10);
		}
		return txTlf;
	}
}
