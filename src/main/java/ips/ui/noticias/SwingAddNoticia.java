package ips.ui.noticias;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import ips.util.Util;

public class SwingAddNoticia extends JDialog {
    private static final long serialVersionUID = 1L;
    private JTextField txTitulo;
    private JTextArea txContenido;
    private JTextField txImagen;

    private JLabel lbTitulo;
    private JLabel lbContenido;
    private JLabel lbImagen;

    private JPanel pnPrincipal;
    private JPanel pnCentral;
    private JPanel pnBotonera;
    private GridBagConstraints gbc_lbTitulo;
    private GridBagConstraints gbc_txTitulo;
    private GridBagConstraints gbc_lbContenido;
    private GridBagConstraints gbc_lbImagen;
    private SwingCrearNoticias sw;
    private JButton btAniadir;
    private JButton btCancelar;

    public SwingAddNoticia(SwingCrearNoticias sw) {
    	setIconImage(Toolkit.getDefaultToolkit().getImage(SwingAddNoticia.class.getResource("/ips/img/logo.png")));
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                salir();
            }
        });
        setBackground(Color.WHITE);
        this.sw = sw;
        sw.setVisible(false);
        setTitle("Innovazione Progretti Sportiva : Añadir Noticia");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        getContentPane().add(getPnPrincipal());
    }

    private JPanel getPnPrincipal() {
        if (pnPrincipal == null) {
            pnPrincipal = new JPanel(new BorderLayout(10, 10));
            pnPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            pnPrincipal.add(getPnCentral(), BorderLayout.CENTER);
            pnPrincipal.add(getPnBotonera(), BorderLayout.SOUTH);
        }
        return pnPrincipal;
    }

    private JPanel getPnCentral() {
        if (pnCentral == null) {
            pnCentral = new JPanel(new GridBagLayout());
            addTitleField(pnCentral);
            addContentField(pnCentral);
            addImageField(pnCentral);
        }
        return pnCentral;
    }

    private void addTitleField(JPanel centerPanel) {
        gbc_lbTitulo = new GridBagConstraints();
        gbc_lbTitulo.gridx = 0;
        gbc_lbTitulo.gridy = 0;
        gbc_lbTitulo.anchor = GridBagConstraints.WEST;
        centerPanel.add(getLbTitulo(), gbc_lbTitulo);

        gbc_txTitulo = new GridBagConstraints();
        gbc_txTitulo.gridx = 1;
        gbc_txTitulo.gridy = 0;
        gbc_txTitulo.gridwidth = 2;
        centerPanel.add(getTxTitulo(), gbc_txTitulo);
    }

    private void addContentField(JPanel centerPanel) {
        gbc_lbContenido = new GridBagConstraints();
        gbc_lbContenido.gridx = 0;
        gbc_lbContenido.gridy = 1;
        gbc_lbContenido.anchor = GridBagConstraints.NORTHWEST;
        centerPanel.add(getLbContenido(), gbc_lbContenido);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.BOTH;

        centerPanel.add(getTxContenidoScrollPane(), gbc);
    }

    private void addImageField(JPanel centerPanel) {
        gbc_lbImagen = new GridBagConstraints();
        gbc_lbImagen.gridx = 0;
        gbc_lbImagen.gridy = 2;
        gbc_lbImagen.anchor = GridBagConstraints.WEST;
        centerPanel.add(getLbImagen(), gbc_lbImagen);

        GridBagConstraints gbc_txImagen = new GridBagConstraints();
        gbc_txImagen.gridx = 1;
        gbc_txImagen.gridy = 2;
        gbc_txImagen.fill = GridBagConstraints.HORIZONTAL;
        centerPanel.add(getTxImagen(), gbc_txImagen);

        JButton fileChooserButton = new JButton(" ");
        fileChooserButton.setBackground(new Color(192, 192, 192));
        gbc_txImagen = new GridBagConstraints();
        gbc_txImagen.gridx = 2;
        gbc_txImagen.gridy = 2;
        centerPanel.add(fileChooserButton, gbc_txImagen);

        fileChooserButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openFileChooser();
            }
        });
    }

    private JLabel getLbTitulo() {
        if (lbTitulo == null) {
            lbTitulo = new JLabel("Título:");
        }
        return lbTitulo;
    }

    private JLabel getLbContenido() {
        if (lbContenido == null) {
            lbContenido = new JLabel("Contenido:");
        }
        return lbContenido;
    }

    private JLabel getLbImagen() {
        if (lbImagen == null) {
            lbImagen = new JLabel("Imagen:");
        }
        return lbImagen;
    }

    private JTextField getTxTitulo() {
        if (txTitulo == null) {
            txTitulo = new JTextField(20);
        }
        return txTitulo;
    }

    private JTextArea getTxContenido() {
        if (txContenido == null) {
            txContenido = new JTextArea(10, 20);
            txContenido.setLineWrap(true);
            txContenido.setWrapStyleWord(true);
        }
        return txContenido;
    }

    private JScrollPane getTxContenidoScrollPane() {
        return new JScrollPane(getTxContenido());
    }

    private JTextField getTxImagen() {
        if (txImagen == null) {
            txImagen = new JTextField(15);
        }
        return txImagen;
    }

    private boolean comprobarDatos() {
        if (Util.vacioOBlanco(getTxTitulo().getText())) {
            JOptionPane.showMessageDialog(this, "ERROR\nLa noticia debe de tener un titulo", "ERROR", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (Util.vacioOBlanco(getTxContenido().getText())) {
            JOptionPane.showMessageDialog(this, "ERROR\nLa noticia debe de tener un contenido", "ERROR", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    private JPanel getPnBotonera() {
        if (pnBotonera == null) {
            pnBotonera = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

            btAniadir = new JButton("Añadir");
            btAniadir.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    anadir();
                }
            });
            pnBotonera.add(btAniadir);

            btCancelar = new JButton("Cancelar");
            btCancelar.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    salir();
                }
            });
            pnBotonera.add(btCancelar);
        }
        return pnBotonera;
    }

    private void anadir() {
        if (comprobarDatos()) {
             sw.getService().addNoticia(getTxTitulo().getText(), getTxContenido().getText(), getTxImagen().getText());
             dispose();
             sw.inicializar();
             sw.setVisible(true);
        }
    } 

    private void openFileChooser() {
        JFileChooser fileChooser = new JFileChooser();
        int result = fileChooser.showOpenDialog(SwingAddNoticia.this);
        if (result == JFileChooser.APPROVE_OPTION) {
            if (fileChooser.getSelectedFile() != null) {
                txImagen.setText(fileChooser.getSelectedFile().getAbsolutePath());
            }
        }
    }

    private void salir() {
        int value = JOptionPane.showConfirmDialog(this, "¿Está seguro de salir?\nVolverá al menú principal");
        if (value == JOptionPane.OK_OPTION) {
            this.dispose();
            sw.setVisible(true);
            sw.inicializar();
        }
    }
}
