package ips.ui.economia;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import ips.service.EconomiaService;
import ips.service.EmpleadosService;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SwingSelectorGrafica extends JFrame {

    private static final long serialVersionUID = 1L;
    
    private EconomiaService serviceManager;
    private EmpleadosService serviceEc;
    
    private JPanel contentPane;
    private JPanel panelBotones;
    private JButton btnIngresos;
    private JButton btnGastos;
    private JButton btnTotal;
    private JLabel lblSeleccione;
    private JButton btnCancelar;

	

    public SwingSelectorGrafica(EconomiaService serviceManager,EmpleadosService serviceEc) {
        this.serviceManager = serviceManager;
        this.serviceEc = serviceEc;
        setTitle("Graficos");
        getContentPane().setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		

		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 20));
		contentPane.add(getPanelBotones());
		contentPane.add(getLblSeleccione(), BorderLayout.NORTH);
		contentPane.add(getBtnCancelar(), BorderLayout.SOUTH);
		setSize(489, 177);
	
        setLocationRelativeTo(null); 
    }
    
  
  
	private JPanel getPanelBotones() {
		if (panelBotones == null) {
			panelBotones = new JPanel();
			panelBotones.setLayout(new GridLayout(0, 3, 10, 0));
			panelBotones.add(getBtnIngresos());
			panelBotones.add(getBtnGastos());
			panelBotones.add(getBtnTotal());
		}
		return panelBotones;
	}
	private JButton getBtnIngresos() {
		if (btnIngresos == null) {
			btnIngresos = new JButton("Ingresos");
			btnIngresos.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					crearVentanaGraficoIngresos();
				}

			});
			btnIngresos.setFont(new Font("Tahoma", Font.PLAIN, 18));
		}
		return btnIngresos;
	}
	

	private void crearVentanaGraficoIngresos() {
		SwingMostrarGrafico smg = new SwingMostrarGrafico(serviceManager);
		smg.setVisible(true);
		
	}
	
	private JButton getBtnGastos() {
		if (btnGastos == null) {
			btnGastos = new JButton("Gastos");
			btnGastos.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					crearVentanaGraficoGastos();
				}
			});
			btnGastos.setFont(new Font("Tahoma", Font.PLAIN, 18));
		}
		return btnGastos;
	}
	
	private void crearVentanaGraficoGastos() {
		SwingMostrarGraficoGastos smg = new SwingMostrarGraficoGastos(serviceManager,serviceEc);
		smg.setVisible(true);
		
	}
	private JButton getBtnTotal() {
		if (btnTotal == null) {
			btnTotal = new JButton("Total");
			btnTotal.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					crearVentanaGraficoTotal();
				}
			});
			btnTotal.setFont(new Font("Tahoma", Font.PLAIN, 18));
		}
		return btnTotal;
	}
	
	private void crearVentanaGraficoTotal() {
		SwingMostrarGraficoTotal smg = new SwingMostrarGraficoTotal(serviceManager, serviceEc);
		smg.setVisible(true);
		
	}
	private JLabel getLblSeleccione() {
		if (lblSeleccione == null) {
			lblSeleccione = new JLabel("Seleccione el gráfico que desee ver: ");
			lblSeleccione.setFont(new Font("Tahoma", Font.PLAIN, 20));
		}
		return lblSeleccione;
	}
	private JButton getBtnCancelar() {
		if (btnCancelar == null) {
			btnCancelar = new JButton("Cancelar");
			btnCancelar.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					dispose();
				}
			});
		}
		return btnCancelar;
	}
}
