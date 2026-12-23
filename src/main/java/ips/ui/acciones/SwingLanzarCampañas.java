package ips.ui.acciones;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import ips.service.CampañaService;
import ips.ui.sesion.SwingVentanaAministrador;

public class SwingLanzarCampañas extends JDialog {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JPanel ventana1;
	private JLabel lblTitulo;
	private JPanel panelCentral;
	private JPanel panel_5;
	private JPanel gridMedio;
	private JLabel lblUnidades;
	private JSpinner spinner;
	private JPanel panelInferior;
	private JButton btnLanzarCampaña;
	private JPanel ventana2;
	private JPanel panel;
	private JLabel lblCampaña;
	private JPanel panelCentral2;
	private JPanel panelFase;
	private JPanel panelExp;
	private JLabel lblFaseActual;
	private JLabel lblFase1;
	private JTextArea textArea;
	private JPanel panel_1;
	private JButton btnFase2;
	private JPanel ventana3;
	private JPanel panel_2;
	private JLabel lblCampaña2;
	private JPanel panelCentral3;
	private JPanel panelFaseActual2;
	private JLabel lblFase3;
	private JLabel lblFase2;
	private JPanel panelExp2;
	private JTextArea textArea_1;
	private JPanel panel_1_1;
	private JButton btnFase2_1;
	private JPanel ventana4;
	private JPanel panel_3;
	private JLabel lblCampaña2_1;
	private JPanel panelCentral4;
	private JPanel panelFase_1_1;
	private JLabel lblFase_2_1;
	private JLabel lblFase2_1;
	private JPanel panelExp_1_1;
	private JTextArea textArea_1_1;
	private JPanel panelInferior4;
	private JButton btnTerminarCampaña;
	private CampañaService service;
	private JPanel panel_4;
	private JLabel lblAccionesDisp;
	private JLabel lbAccionesDispReales;
	private JPanel panel_6;
	private JLabel lblAccionesDisp2;
	private JLabel lbAccionesDispReales2;
	private JPanel panel_7;
	private JLabel lblAccionesDisponibles3;
	private JLabel lblAccionesDispReales3;

	public SwingLanzarCampañas(CampañaService service) {
		setModal(true);
		this.service = service;
		setMinimumSize(new Dimension(300, 350));
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 496, 333);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setLocationRelativeTo(null);
		setContentPane(contentPane);
		contentPane.setLayout(new CardLayout(0, 0));
		contentPane.add(getVentana1(), "card1");
		contentPane.add(getVentana2(), "card2");
		contentPane.add(getVentana3(), "card3");
		contentPane.add(getVentana4(), "card4");
		if (service.existeCampaña() && service.getAccionesDisponibles() == 0) {
			cambiarPantalla("card1");
		}
		else {
			pantallaAMostrar();
		}
		
		setIconImage(
				Toolkit.getDefaultToolkit().getImage(SwingVentanaAministrador.class.getResource("/ips/img/logo.png")));
		setTitle("Innovazione Progretti Sportiva España : Lanzar Campaña Acciones");
	}
	
	private void pantallaAMostrar() {
		int fase = service.getFase();
		switch (fase) {
		case 0:
			cambiarPantalla("card1");
			break;
		case 1:
			cambiarPantalla("card2");
			break;
		case 2:
			cambiarPantalla("card3");
			break;
		case 3:
			cambiarPantalla("card4");
			break;
		default:
			cambiarPantalla("card1");
			break;
		}
	}
	private JPanel getVentana1() {
		if (ventana1 == null) {
			ventana1 = new JPanel();
			ventana1.setLayout(new BorderLayout(0, 0));
			ventana1.add(getLblTitulo_1(), BorderLayout.NORTH);
			ventana1.add(getPanel_3_1(), BorderLayout.CENTER);
			ventana1.add(getPanelInferior(), BorderLayout.SOUTH);
		}
		return ventana1;
	}
	private JLabel getLblTitulo_1() {
		if (lblTitulo == null) {
			lblTitulo = new JLabel("Lanzar Campaña");
			lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
			lblTitulo.setFont(new Font("Dialog", Font.PLAIN, 22));
		}
		return lblTitulo;
	}
	private JPanel getPanel_3_1() {
		if (panelCentral == null) {
			panelCentral = new JPanel();
			panelCentral.setLayout(new GridLayout(3, 0, 0, 0));
			panelCentral.add(getPanel_5_1());
			panelCentral.add(getGridMedio());
		}
		return panelCentral;
	}
	private JPanel getPanel_5_1() {
		if (panel_5 == null) {
			panel_5 = new JPanel();
		}
		return panel_5;
	}
	private JPanel getGridMedio() {
		if (gridMedio == null) {
			gridMedio = new JPanel();
			FlowLayout flowLayout = (FlowLayout) gridMedio.getLayout();
			flowLayout.setVgap(25);
			gridMedio.add(getLblUnidades());
			gridMedio.add(getSpinner());
		}
		return gridMedio;
	}
	private JLabel getLblUnidades() {
		if (lblUnidades == null) {
			lblUnidades = new JLabel("Número de acciones:");
			lblUnidades.setFont(new Font("Tahoma", Font.PLAIN, 15));
		}
		return lblUnidades;
	}
	private JSpinner getSpinner() {
		if (spinner == null) {
			SpinnerNumberModel model = new SpinnerNumberModel(1, 1, 100000, 1); // valor inicial, mínimo, máximo, paso
			spinner = new JSpinner(model);
		}
		return spinner;
	}
	private JPanel getPanelInferior() {
		if (panelInferior == null) {
	        panelInferior = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
			panelInferior.add(getBtnLanzarCampaña());
		}
		return panelInferior;
	}
	private JButton getBtnLanzarCampaña() {
		if (btnLanzarCampaña == null) {
			btnLanzarCampaña = new JButton("Lanzar Campaña");
			btnLanzarCampaña.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					int value = JOptionPane.showConfirmDialog(contentPane, "¿Está seguro?\n");
					if(value==JOptionPane.OK_OPTION) {
						lanzarCampaña();
						cambiarPantalla("card2");
						spinner.setValue(1);	
					}
				}
			});
			btnLanzarCampaña.setHorizontalTextPosition(SwingConstants.CENTER);
		}
		return btnLanzarCampaña;
	}
	
	private void cambiarPantalla(String pantalla) {
		CardLayout cl = (CardLayout) (contentPane.getLayout());
        cl.show(contentPane, pantalla);
        switch (pantalla) {
		case "card2":
			getLbAccionesDispReales().setText(String.valueOf(service.getAccionesDisponibles()));
			break;
		case "card3":
			getLbAccionesDispReales2().setText(String.valueOf(service.getAccionesDisponibles()));
			break;
		case "card4":
			getLblAccionesDispReales3().setText(String.valueOf(service.getAccionesDisponibles()));
			break;
		default:
			break;
        }
        
	}
	
	private void lanzarCampaña() {
		int acciones = (int) spinner.getValue();
		service.lanzarCampaña(acciones);
		getLbAccionesDispReales().setText(""+service.getAccionesDisponibles());
		precampaña();
	}
	
	private void precampaña() {
		service.crearPrecampaña();
	}
	
	private JPanel getVentana2() {
		if (ventana2 == null) {
			ventana2 = new JPanel();
			ventana2.setLayout(new BorderLayout(0, 0));
			ventana2.add(getPanel(), BorderLayout.NORTH);
			ventana2.add(getPanelCentral2(), BorderLayout.CENTER);
			ventana2.add(getPanel_1(), BorderLayout.SOUTH);
		}
		return ventana2;
	}
	private JPanel getPanel() {
		if (panel == null) {
			panel = new JPanel();
			panel.add(getLblCampaña());
		}
		return panel;
	}
	private JLabel getLblCampaña() {
		if (lblCampaña == null) {
			lblCampaña = new JLabel("Campaña");
			lblCampaña.setFont(new Font("Dialog", Font.PLAIN, 20));
		}
		return lblCampaña;
	}
	private JPanel getPanelCentral2() {
		if (panelCentral2 == null) {
			panelCentral2 = new JPanel();
			panelCentral2.setLayout(new GridLayout(3, 0, 0, 0));
			panelCentral2.add(getPanelFase());
			panelCentral2.add(getPanelExp());
			panelCentral2.add(getPanel_4());
		}
		return panelCentral2;
	}
	private JPanel getPanelFase() {
		if (panelFase == null) {
			panelFase = new JPanel();
			FlowLayout fl_panelFase = (FlowLayout) panelFase.getLayout();
			fl_panelFase.setVgap(20);
			panelFase.add(getLblFaseActual());
			panelFase.add(getLblFase1());
		}
		return panelFase;
	}
	private JPanel getPanelExp() {
		if (panelExp == null) {
			panelExp = new JPanel();
			panelExp.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 25));
			panelExp.add(getTextArea());
		}
		return panelExp;
	}
	private JLabel getLblFaseActual() {
		if (lblFaseActual == null) {
			lblFaseActual = new JLabel("Fase actual:");
			lblFaseActual.setFont(new Font("Tahoma", Font.PLAIN, 17));
		}
		return lblFaseActual;
	}
	private JLabel getLblFase1() {
		if (lblFase1 == null) {
			lblFase1 = new JLabel("1");
			lblFase1.setFont(new Font("Tahoma", Font.PLAIN, 17));
		}
		return lblFase1;
	}
	private JTextArea getTextArea() {
		if (textArea == null) {
			textArea = new JTextArea();
			textArea.setText("Solo pueden comprar acciones los accionistas, \n"
					+ "y tantas como ya tengan.");
			textArea.setEditable(false);
		}
		return textArea;
	}
	private JPanel getPanel_1() {
		if (panel_1 == null) {
			panel_1 = new JPanel();
			FlowLayout flowLayout = (FlowLayout) panel_1.getLayout();
			flowLayout.setAlignment(FlowLayout.RIGHT);
			panel_1.add(getBtnFase2());
		}
		return panel_1;
	}
	private JButton getBtnFase2() {
		if (btnFase2 == null) {
			btnFase2 = new JButton("Siguiente Fase");
			btnFase2.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					int value = JOptionPane.showConfirmDialog(contentPane, "¿Está seguro de pasar a la fase 2?\n");
					if(value==JOptionPane.OK_OPTION) {
						cambiarPantalla("card3");
						service.siguienteFase();
					}
				}
			});
			btnFase2.setHorizontalTextPosition(SwingConstants.CENTER);
		}
		return btnFase2;
	}
	
	private JPanel getVentana3() {
		if (ventana3 == null) {
			ventana3 = new JPanel();
			ventana3.setLayout(new BorderLayout(0, 0));
			ventana3.add(getPanel_2(), BorderLayout.NORTH);
			ventana3.add(getPanelCentral3(), BorderLayout.CENTER);
			ventana3.add(getPanel_1_1(), BorderLayout.SOUTH);
		}
		return ventana3;
	}
	private JPanel getPanel_2() {
		if (panel_2 == null) {
			panel_2 = new JPanel();
			panel_2.add(getLblCampaña2());
		}
		return panel_2;
	}
	private JLabel getLblCampaña2() {
		if (lblCampaña2 == null) {
			lblCampaña2 = new JLabel("Campaña");
			lblCampaña2.setFont(new Font("Dialog", Font.PLAIN, 20));
		}
		return lblCampaña2;
	}
	private JPanel getPanelCentral3() {
		if (panelCentral3 == null) {
			panelCentral3 = new JPanel();
			panelCentral3.setLayout(new GridLayout(3, 0, 0, 0));
			panelCentral3.add(getPanelFaseActual2());
			panelCentral3.add(getPanelExp2());
			panelCentral3.add(getPanel_6());
		}
		return panelCentral3;
	}
	private JPanel getPanelFaseActual2() {
		if (panelFaseActual2 == null) {
			panelFaseActual2 = new JPanel();
			FlowLayout flowLayout = (FlowLayout) panelFaseActual2.getLayout();
			flowLayout.setVgap(20);
			panelFaseActual2.add(getLblFase3());
			panelFaseActual2.add(getLblFase2());
		}
		return panelFaseActual2;
	}
	private JLabel getLblFase3() {
		if (lblFase3 == null) {
			lblFase3 = new JLabel("Fase actual:");
			lblFase3.setFont(new Font("Tahoma", Font.PLAIN, 17));
		}
		return lblFase3;
	}
	private JLabel getLblFase2() {
		if (lblFase2 == null) {
			lblFase2 = new JLabel("2");
			lblFase2.setFont(new Font("Tahoma", Font.PLAIN, 17));
		}
		return lblFase2;
	}
	private JPanel getPanelExp2() {
		if (panelExp2 == null) {
			panelExp2 = new JPanel();
			panelExp2.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 25));
			panelExp2.add(getTextArea_1());
		}
		return panelExp2;
	}
	private JTextArea getTextArea_1() {
		if (textArea_1 == null) {
			textArea_1 = new JTextArea();
			textArea_1.setText("Solo pueden comprar acciones los accionistas, \ny tantas como ellos quieran.");
			textArea_1.setEditable(false);
		}
		return textArea_1;
	}
	private JPanel getPanel_1_1() {
		if (panel_1_1 == null) {
			panel_1_1 = new JPanel();
			FlowLayout flowLayout = (FlowLayout) panel_1_1.getLayout();
			flowLayout.setAlignment(FlowLayout.RIGHT);
			panel_1_1.add(getBtnFase2_1());
		}
		return panel_1_1;
	}
	private JButton getBtnFase2_1() {
		if (btnFase2_1 == null) {
			btnFase2_1 = new JButton("Siguiente Fase");
			btnFase2_1.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					int value = JOptionPane.showConfirmDialog(contentPane, "¿Está seguro de pasar a la fase 3?\n");
					if(value==JOptionPane.OK_OPTION) {
						cambiarPantalla("card4");
						service.siguienteFase();
					}
				}
			});
			btnFase2_1.setHorizontalTextPosition(SwingConstants.CENTER);
		}
		return btnFase2_1;
	}
	
	private JPanel getVentana4() {
		if (ventana4 == null) {
			ventana4 = new JPanel();
			ventana4.setLayout(new BorderLayout(0, 0));
			ventana4.add(getPanel_3(), BorderLayout.NORTH);
			ventana4.add(getPanelCentral4(), BorderLayout.CENTER);
			ventana4.add(getPanelInferior4(), BorderLayout.SOUTH);
		}
		return ventana4;
	}
	private JPanel getPanel_3() {
		if (panel_3 == null) {
			panel_3 = new JPanel();
			panel_3.add(getLblCampaña2_1());
		}
		return panel_3;
	}
	private JLabel getLblCampaña2_1() {
		if (lblCampaña2_1 == null) {
			lblCampaña2_1 = new JLabel("Campaña");
			lblCampaña2_1.setFont(new Font("Dialog", Font.PLAIN, 20));
		}
		return lblCampaña2_1;
	}
	private JPanel getPanelCentral4() {
		if (panelCentral4 == null) {
			panelCentral4 = new JPanel();
			panelCentral4.setLayout(new GridLayout(3, 0, 0, 0));
			panelCentral4.add(getPanelFase_1_1());
			panelCentral4.add(getPanelExp_1_1());
			panelCentral4.add(getPanel_7());
		}
		return panelCentral4;
	}
	private JPanel getPanelFase_1_1() {
		if (panelFase_1_1 == null) {
			panelFase_1_1 = new JPanel();
			FlowLayout flowLayout = (FlowLayout) panelFase_1_1.getLayout();
			flowLayout.setVgap(20);
			panelFase_1_1.add(getLblFase_2_1());
			panelFase_1_1.add(getLblFase2_1());
		}
		return panelFase_1_1;
	}
	private JLabel getLblFase_2_1() {
		if (lblFase_2_1 == null) {
			lblFase_2_1 = new JLabel("Fase actual:");
			lblFase_2_1.setFont(new Font("Tahoma", Font.PLAIN, 17));
		}
		return lblFase_2_1;
	}
	private JLabel getLblFase2_1() {
		if (lblFase2_1 == null) {
			lblFase2_1 = new JLabel("3");
			lblFase2_1.setFont(new Font("Tahoma", Font.PLAIN, 17));
		}
		return lblFase2_1;
	}
	private JPanel getPanelExp_1_1() {
		if (panelExp_1_1 == null) {
			panelExp_1_1 = new JPanel();
			panelExp_1_1.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 25));
			panelExp_1_1.add(getTextArea_1_1());
		}
		return panelExp_1_1;
	}
	private JTextArea getTextArea_1_1() {
		if (textArea_1_1 == null) {
			textArea_1_1 = new JTextArea();
			textArea_1_1.setText("Cualquier persona podrá comprar acciones, \n"
					+ "registrando sus datos personales.");
			textArea_1_1.setEditable(false);
		}
		return textArea_1_1;
	}
	private JPanel getPanelInferior4() {
		if (panelInferior4 == null) {
			panelInferior4 = new JPanel();
			FlowLayout fl_panelInferior4 = (FlowLayout) panelInferior4.getLayout();
			fl_panelInferior4.setAlignment(FlowLayout.RIGHT);
			panelInferior4.add(getBtnTerminarCampaña());
		}
		return panelInferior4;
	}
	private JButton getBtnTerminarCampaña() {
		if (btnTerminarCampaña == null) {
			btnTerminarCampaña = new JButton("Terminar Campaña");
			btnTerminarCampaña.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					int value = JOptionPane.showConfirmDialog(contentPane, "¿Está seguro de terminar la campaña?\n");
					if(value==JOptionPane.OK_OPTION) {
						cambiarPantalla("card1");
						service.terminarCampaña();
					}
				}
			});
			btnTerminarCampaña.setHorizontalTextPosition(SwingConstants.CENTER);
		}
		return btnTerminarCampaña;
	}
	private JPanel getPanel_4() {
		if (panel_4 == null) {
			panel_4 = new JPanel();
			FlowLayout flowLayout = (FlowLayout) panel_4.getLayout();
			flowLayout.setVgap(20);
			panel_4.add(getLblAccionesDisp());
			panel_4.add(getLbAccionesDispReales());
		}
		return panel_4;
	}
	private JLabel getLblAccionesDisp() {
		if (lblAccionesDisp == null) {
			lblAccionesDisp = new JLabel("Acciones disponibles:");
			lblAccionesDisp.setFont(new Font("Tahoma", Font.PLAIN, 14));
		}
		return lblAccionesDisp;
	}
	private JLabel getLbAccionesDispReales() {
		if (lbAccionesDispReales == null) {
			lbAccionesDispReales = new JLabel("");
			lbAccionesDispReales.setFont(new Font("Tahoma", Font.PLAIN, 14));
		}
		return lbAccionesDispReales;
	}
	private JPanel getPanel_6() {
		if (panel_6 == null) {
			panel_6 = new JPanel();
			panel_6.add(getLblAccionesDisp2());
			panel_6.add(getLbAccionesDispReales2());
		}
		return panel_6;
	}
	private JLabel getLblAccionesDisp2() {
		if (lblAccionesDisp2 == null) {
			lblAccionesDisp2 = new JLabel("Acciones disponibles:");
			lblAccionesDisp2.setFont(new Font("Tahoma", Font.PLAIN, 14));
		}
		return lblAccionesDisp2;
	}
	private JLabel getLbAccionesDispReales2() {
		if (lbAccionesDispReales2 == null) {
			lbAccionesDispReales2 = new JLabel("0");
			lbAccionesDispReales2.setFont(new Font("Tahoma", Font.PLAIN, 14));
		}
		return lbAccionesDispReales2;
	}
	private JPanel getPanel_7() {
		if (panel_7 == null) {
			panel_7 = new JPanel();
			FlowLayout flowLayout = (FlowLayout) panel_7.getLayout();
			flowLayout.setVgap(20);
			panel_7.add(getLblAccionesDisponibles3());
			panel_7.add(getLblAccionesDispReales3());
		}
		return panel_7;
	}
	private JLabel getLblAccionesDisponibles3() {
		if (lblAccionesDisponibles3 == null) {
			lblAccionesDisponibles3 = new JLabel("Acciones Disponibles:");
			lblAccionesDisponibles3.setFont(new Font("Tahoma", Font.PLAIN, 14));
		}
		return lblAccionesDisponibles3;
	}
	private JLabel getLblAccionesDispReales3() {
		if (lblAccionesDispReales3 == null) {
			lblAccionesDispReales3 = new JLabel("0");
			lblAccionesDispReales3.setFont(new Font("Tahoma", Font.PLAIN, 14));
		}
		return lblAccionesDispReales3;
	}
}
