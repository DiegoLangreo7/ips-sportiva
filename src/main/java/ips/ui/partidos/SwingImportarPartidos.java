package ips.ui.partidos;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileSystemView;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

import ips.service.EmpleadosService;
import ips.util.Util;

public class SwingImportarPartidos extends JDialog {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JPanel pnTitulo;
	private JPanel pnImportar;
	private JPanel pnBotonera;
	private JLabel lbFormatos;
	private JLabel lbSelecciona;
	private JTextField txArchivo;
	private JButton btAbrir;
	private JButton btImportar;
	private JButton btCancelar;
	private JPanel pnPrincipal;
	private JScrollPane scrollPane;
	private JTable tablaPartidos;
	private EmpleadosService service;
	private List<Map<String, Object>> datos;

	
	
	
	
	/**
	 * Create the frame.
	 */
	public SwingImportarPartidos() {
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				salir();
			}
		});
		this.service = new EmpleadosService();
		setTitle("Innovazione Progretti Sportiva España : Importar partidos");
		setIconImage(
				Toolkit.getDefaultToolkit().getImage(SwingImportarPartidos.class.getResource("/ips/img/logo.png")));
		setModal(true);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 928, 449);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		contentPane.add(getPnPrincipal());
		contentPane.add(getScrollPane(), BorderLayout.EAST);
	}

	private JPanel getPnTitulo() {
		if (pnTitulo == null) {
			pnTitulo = new JPanel();
			pnTitulo.setBackground(Color.WHITE);
			pnTitulo.setLayout(new GridLayout(2, 0, 0, 0));
			pnTitulo.add(getLbSelecciona());
			pnTitulo.add(getLbFormatos());
		}
		return pnTitulo;
	}

	private JPanel getPnImportar() {
		if (pnImportar == null) {
			pnImportar = new JPanel();
			pnImportar.setBackground(Color.WHITE);
			FlowLayout flowLayout = (FlowLayout) pnImportar.getLayout();
			flowLayout.setVgap(35);
			pnImportar.add(getTxArchivo());
			pnImportar.add(getBtAbrir());
		}
		return pnImportar;
	}

	private JPanel getPnBotonera() {
		if (pnBotonera == null) {
			pnBotonera = new JPanel();
			pnBotonera.setBackground(Color.WHITE);
			FlowLayout flowLayout = (FlowLayout) pnBotonera.getLayout();
			flowLayout.setVgap(20);
			pnBotonera.add(getBtImportar());
			pnBotonera.add(getBtCancelar());
		}
		return pnBotonera;
	}

	private JLabel getLbFormatos() {
		if (lbFormatos == null) {
			lbFormatos = new JLabel("(Formatos disponibles CSV y JSON)");
			lbFormatos.setFont(new Font("Arial", Font.ITALIC, 15));
			lbFormatos.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return lbFormatos;
	}

	private JLabel getLbSelecciona() {
		if (lbSelecciona == null) {
			lbSelecciona = new JLabel("Seleccione el archivo");
			lbSelecciona.setFont(new Font("Arial", Font.BOLD, 25));
			lbSelecciona.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return lbSelecciona;
	}

	private JTextField getTxArchivo() {
		if (txArchivo == null) {
			txArchivo = new JTextField();
			txArchivo.setEditable(false);
			txArchivo.setColumns(10);
		}
		return txArchivo;
	}

	private JButton getBtAbrir() {
		if (btAbrir == null) {
			btAbrir = new JButton("Abrir");
			btAbrir.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					openFileChooser();
				}
			});
		}
		return btAbrir;
	}

	private void openFileChooser() {
		getBtImportar().setEnabled(false);
		JFileChooser fileChooser = new JFileChooser();

		fileChooser.setFileFilter(new javax.swing.filechooser.FileFilter() {
			@Override
			public boolean accept(File file) {
				if (file.isDirectory()) {
					return true;
				}
				String fileName = file.getName().toLowerCase();
				return fileName.endsWith(".csv") || fileName.endsWith(".json");
			}

			@Override
			public String getDescription() {
				return "Archivos CSV y JSON (*.csv, *.json)";
			}
		});

		fileChooser.setCurrentDirectory(FileSystemView.getFileSystemView().getHomeDirectory());

		int result = fileChooser.showOpenDialog(this);

		if (result == JFileChooser.APPROVE_OPTION) {
			if (fileChooser.getSelectedFile() != null) {
				txArchivo.setText(fileChooser.getSelectedFile().getAbsolutePath());
				leerArchivo(fileChooser.getSelectedFile());
			}
		}
	}

	public void leerArchivo(File archivo) {
		String extension = obtenerExtension(archivo);
		this.datos = new ArrayList<Map<String, Object>>();
		;
		try {
			if ("json".equalsIgnoreCase(extension)) {
				datos = leerJSON(archivo);
			} else if ("csv".equalsIgnoreCase(extension)) {
				datos = leerCSV(archivo);
			} else {
				JOptionPane.showMessageDialog(this, "ERROR\nFormato no soportado: " + extension, "ERROR",
						JOptionPane.ERROR_MESSAGE);
			}
			comprobarDatos();
		} catch (FileNotFoundException e) {
			JOptionPane.showMessageDialog(this, "ERROR\nEl archivo seleccionado no existe. Pruebe otra vez",
					"ERROR - Archivo no encontrado", JOptionPane.ERROR_MESSAGE);
			dispose();
		} catch (IOException e) {
			JOptionPane.showMessageDialog(this, "ERROR\nEl archivo no es compatible. Reinténtelo con otro archivo",
					"ERROR - Archivo no compatible", JOptionPane.ERROR_MESSAGE);
			dispose();
		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, "ERROR\nHa ocurrido un error. Vuelva a intentarlo", "ERROR",
					JOptionPane.ERROR_MESSAGE);
			e.printStackTrace();
			dispose();
		}
		getBtImportar().setEnabled(true);
		setBounds(getBounds().x, getBounds().y, getBounds().width + 1, getBounds().height + 1);

	}

	public boolean validarFormatoDeLista(List<Map<String, Object>> lista) {
		Set<String> clavesEsperadas = Set.of("nombre_equipo_visitante", "id_equipo_local", "hora_inicio", "hora_fin",
				"fecha", "es_importante");

		for (Map<String, Object> mapa : lista) {
			Set<String> clavesMapa = mapa.keySet();

			if (!clavesMapa.equals(clavesEsperadas)) {
				return false;
			}
		}
		return true;
	}

	public boolean tieneDosHorasExactas(String horaInicio, String horaFin) {
		try {
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");

			LocalTime inicio = LocalTime.parse(horaInicio, formatter);
			LocalTime fin = LocalTime.parse(horaFin, formatter);

			long diferenciaHoras = Duration.between(inicio, fin).toHours();

			return diferenciaHoras == 2;
		} catch (DateTimeParseException e) {
			System.err.println("Formato de hora inválido: " + e.getMessage());
			return false;
		}
	}

	private void comprobarDatos() {
		int contador = 1;

		if (!validarFormatoDeLista(datos)) {
			JOptionPane.showMessageDialog(this,
					"ERROR\nFormato del archivo incorrecto.\nCampos necesarios no encontrados", "ERROR",
					JOptionPane.ERROR_MESSAGE);
			return;
		}

		for (Map<String, Object> partido : datos) {
			if (!tieneDosHorasExactas(partido.get("hora_inicio").toString(), partido.get("hora_fin").toString())) {
				JOptionPane.showMessageDialog(this,
						"ERROR\nDebe de haber exactamente 2 horas de partido.\nError encontrado en el partido nº"
								+ contador,
						"ERROR", JOptionPane.ERROR_MESSAGE);
				return;
			}
			if (service.findEquipo(Integer.parseInt(partido.get("id_equipo_local").toString())).isEmpty()) {
				JOptionPane.showMessageDialog(this,
						"ERROR\nNo existe un equipo local con ese ID.\nError encontrado en el partido nº" + contador,
						"ERROR", JOptionPane.ERROR_MESSAGE);
				return;
			}
			if (!Util.esFechaValida(partido.get("fecha").toString())) {
				JOptionPane.showMessageDialog(this,
						"ERROR\nFormato de fecha incorrecto (debe ser superior a la actual y estar en formato yyyy-MM-dd).\nError encontrado en el partido nº"
								+ contador,
						"ERROR", JOptionPane.ERROR_MESSAGE);
				return;
			}
			String imp = partido.get("es_importante").toString();
			if (!(imp.equals("0") || imp.equals("1"))) {
				JOptionPane.showMessageDialog(this,
						"ERROR\nCampo 'es_importante' con formato incorrecto (debe ser 0 si no es importante o 1 si lo es).\nError encontrado en el partido nº"
								+ contador,
						"ERROR", JOptionPane.ERROR_MESSAGE);
				return;
			}
			contador++;
		}
		configurarTablaPartidos();
	}

	private void configurarTablaPartidos() {
		getScrollPane().setVisible(true);
		getTablaPartidos().setVisible(true);
		String[] columnas = new String[] { "Visitante", "ID Local", "Hora inicio", "Hora fin", "Fecha",
				"Es Importante" };

		List<String[]> noticias = cambiarFormato(this.datos);

		String[][] datos = new String[noticias.size()][];

		for (int i = 0; i < noticias.size(); i++) {
			datos[i] = noticias.get(i);
		}

		DefaultTableModel model = new DefaultTableModel(datos, columnas);
		TableRowSorter<TableModel> sorter = new TableRowSorter<>(model);
		sorter.setComparator(1, (String s1, String s2) -> {
			int num1 = Integer.parseInt(s1);
			int num2 = Integer.parseInt(s2);
			return Integer.compare(num1, num2);
		});

		getTablaPartidos().setModel(model);
		getTablaPartidos().setRowSorter(sorter);
	}

	private List<String[]> cambiarFormato(List<Map<String, Object>> partidos) {
		List<String[]> lista = new ArrayList<>();
		for (Map<String, Object> partido : partidos) {
			String[] p = new String[6];
			p[0] = partido.get("nombre_equipo_visitante").toString();
			p[1] = partido.get("id_equipo_local").toString();
			p[2] = partido.get("hora_inicio").toString();
			p[3] = partido.get("hora_fin").toString();
			p[4] = partido.get("fecha").toString();
			p[5] = partido.get("es_importante").toString() == "0" ? "No" : "Si";
			lista.add(p);
		}
		return lista;
	}

	private List<Map<String, Object>> leerJSON(File archivo)
			throws StreamReadException, DatabindException, IOException {
		ObjectMapper mapper = new ObjectMapper();
		return mapper.readValue(archivo, new TypeReference<List<Map<String, Object>>>() {
		});
	}

	private List<Map<String, Object>> leerCSV(File archivo) throws FileNotFoundException, IOException {
		List<Map<String, Object>> lista = new ArrayList<>();
		try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
			String linea;
			String[] cabecera = null;

			if ((linea = br.readLine()) != null) {
				cabecera = linea.split(",");
			}

			while ((linea = br.readLine()) != null) {
				String[] valores = linea.split(",");
				Map<String, Object> fila = new HashMap<>();

				for (int i = 0; i < cabecera.length; i++) {
					fila.put(cabecera[i].trim(), valores[i].trim());
				}

				lista.add(fila);
			}
		}
		return lista;
	}

	private String obtenerExtension(File archivo) {
		String nombre = archivo.getName();
		int indice = nombre.lastIndexOf(".");
		if (indice > 0 && indice < nombre.length() - 1) {
			return nombre.substring(indice + 1);
		}
		return "";
	}

	private JButton getBtImportar() {
		if (btImportar == null) {
			btImportar = new JButton("Importar");
			btImportar.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					importar();
				}
			});
			btImportar.setEnabled(false);
		}
		return btImportar;
	}

	private void importar() {
		int res = registrarMultiplesPartidos(datos);
		if (res>0 && res==datos.size())
			JOptionPane.showMessageDialog(contentPane, "¡Se han añadido " + res + " partidos correctamente!");
		else if(res>0 && res<datos.size()) {
			JOptionPane.showMessageDialog(contentPane, "No se han insertados los partidos ya que algunos ya existian.\nSe insertaron un total de "+res+" partidos");
		}
		else if(res==0)
			JOptionPane.showMessageDialog(contentPane, "No se han insertados los partidos ya que ya estaban insertados");
		else
			JOptionPane.showMessageDialog(contentPane, "Ha ocurrido un error\nVuelva a intentarlo más tarde", "ERROR", JOptionPane.ERROR_MESSAGE);
		dispose();
	}

	public int registrarMultiplesPartidos(List<Map<String, Object>> datos) {
		int cont = 0;
		for (Map<String, Object> p : datos) {
			String nombre_equipo_visitante = p.get("nombre_equipo_visitante").toString();
			int id_equipo_local = Integer.parseInt(p.get("id_equipo_local").toString());
			boolean es_importante = (p.get("es_importante").toString().equals("0")) ? false : true;
			String h_inicio = p.get("hora_inicio").toString();
			String h_fin = p.get("hora_fin").toString();
			String fecha = p.get("fecha").toString();

			if (service.registrarPartido(id_equipo_local, nombre_equipo_visitante, fecha, h_inicio, h_fin,
					es_importante)) {
				cont++;
			}
		}
		return cont;
	}

	private JButton getBtCancelar() {
		if (btCancelar == null) {
			btCancelar = new JButton("Cancelar");
			btCancelar.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					salir();
				}
			});
		}
		return btCancelar;
	}

	/**
	 * Cierra la ventana para volver a la principal
	 */
	private void salir() {
		int value = JOptionPane.showConfirmDialog(contentPane, "¿Está seguro de salir?\nVolverá al menú principal");
		if (value == JOptionPane.OK_OPTION)
			dispose();
	}

	private JPanel getPnPrincipal() {
		if (pnPrincipal == null) {
			pnPrincipal = new JPanel();
			pnPrincipal.setBackground(Color.WHITE);
			pnPrincipal.setLayout(new GridLayout(3, 0, 0, 0));
			pnPrincipal.add(getPnTitulo());
			pnPrincipal.add(getPnImportar());
			pnPrincipal.add(getPnBotonera());
		}
		return pnPrincipal;
	}

	private JScrollPane getScrollPane() {
		if (scrollPane == null) {
			scrollPane = new JScrollPane();
			scrollPane.setVisible(false);
			scrollPane.setViewportView(getTablaPartidos());
		}
		return scrollPane;
	}

	private JTable getTablaPartidos() {
		if (tablaPartidos == null) {
			tablaPartidos = new JTable();
			tablaPartidos.setFont(new Font("Arial", Font.PLAIN, 11));
			tablaPartidos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			tablaPartidos.setBackground(Color.WHITE);
			tablaPartidos.setDefaultEditor(Object.class, null);
		}
		return tablaPartidos;
	}
}
