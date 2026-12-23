package ips.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

import ips.model.Merchandising;
import ips.model.Merchandising.TipoProducto;
import ips.repository.GestionMerchandising;
import ips.util.Database;

public class TiendaService {

	private GestionMerchandising gestMerch;
	private Database db;
	private List<Merchandising> productos;
	private List<Merchandising> cesta;
	private Map<Integer, Integer> ventas;

	public TiendaService() {
		this.db = new Database();
		this.db.createDatabase(false);
		db.loadDatabase();
		this.gestMerch = new GestionMerchandising();
		productos = gestMerch.getMerchandising();
		cesta = new ArrayList<Merchandising>();
		ventas = new HashMap<Integer, Integer>();
	}

	public List<Merchandising> getMerchandising() {
		return productos;
	}

	public Map<Integer, Integer> getVentas() {
		return ventas;
	}

	public double calculaPrecio(int id, double unidades) {
		Merchandising p = buscarProducto(id);
		if (p != null) {
			return p.getPrecio() * unidades;
		}
		return 0;
	}

	private Merchandising buscarProducto(int id) {
		for (Merchandising m : productos) {
			if (m.getId() == id) {
				return m;
			}
		}
		return null;
	}

	private Merchandising buscarCesta(int id) {
		for (Merchandising m : cesta) {
			if (m.getId() == id) {
				return m;
			}
		}
		return null;
	}

	public void nuevaVenta(int id, int unidades) {
		ventas.put(id, unidades);
		cesta.add(buscarProducto(id));
	}

	public boolean contieneId(int id) {
		return ventas.containsKey(id);
	}

	public int getUnidades(int id) {
		return ventas.get(id);
	}

	public int getIndexFilaCesta(int id) {
		int fila = 0;
		for (Merchandising c : cesta) {
			if (c.getId() == id) {
				break;
			}
			fila++;
		}
		return fila;
	}

	public double getPrecioProducto(int id) {
		Merchandising m = buscarProducto(id);
		return ventas.get(m.getId()) * m.getPrecio();
	}

	public double getPrecioProductoCesta(int id) {
		Merchandising m = buscarCesta(id);
		return ventas.get(id) * m.getPrecio();
	}

	public void actualizarVenta(int id, int unidades) {
		ventas.put(id, ventas.get(id) + unidades);
	}

	public double getPrecioTotal() {
		double precio = 0;
		for (int key : ventas.keySet()) {
			precio += ventas.get(key) * buscarCesta(key).getPrecio();
		}
		return precio;
	}

	public Merchandising getProductosFila(int fila) {
		int i = 0;
		for (Merchandising m : productos) {
			if (i == fila) {
				return m;
			}
			i++;
		}
		return null;
	}

	public Merchandising getCestasFila(int fila) {
		int i = 0;
		for (Merchandising m : cesta) {
			if (i == fila) {
				return m;
			}
			i++;
		}
		return null;
	}

	public void eliminarVenta(int id) {
		cesta.remove(buscarCesta(id));
		ventas.remove(id);
	}

	public void facturaMerch(int id_factura) {
		if (id_factura != -1) {
			gestMerch.insertVentasMerch(ventas, id_factura);
		}
	}

	public String getCompraHtml() {
		StringBuilder cadena = new StringBuilder();
		cadena.append("<table style='width: 100%; border-collapse: collapse;'>");
		cadena.append("<tr style='background-color: #f2f2f2;'>");
		cadena.append("<th style='border: 1px solid black; padding: 8px;'>Producto</th>");
		cadena.append("<th style='border: 1px solid black; padding: 8px;'>Unidades</th>");
		cadena.append("<th style='border: 1px solid black; padding: 8px;'>Precio individual</th>");
		cadena.append("<th style='border: 1px solid black; padding: 8px;'>Precio total</th>");
		cadena.append("</tr>");

		String precioTotalProducto;
		String precioProducto;

		for (Merchandising m : cesta) {
			precioProducto = String.format("%.2f", m.getPrecio());
			precioTotalProducto = String.format("%.2f", ventas.get(m.getId()) * m.getPrecio());

			cadena.append("<tr>");
			cadena.append(String.format("<td style='border: 1px solid black; padding: 8px;'>%s</td>", m.getNombre()));
			cadena.append(
					String.format("<td style='border: 1px solid black; padding: 8px;'>%d</td>", ventas.get(m.getId())));
			cadena.append(String.format("<td style='border: 1px solid black; padding: 8px;'>%s</td>", precioProducto));
			cadena.append(
					String.format("<td style='border: 1px solid black; padding: 8px;'>%s</td>", precioTotalProducto));
			cadena.append("</tr>");
		}

		String precioTotal = String.format("%.2f", getPrecioTotal());
		cadena.append("<tr style='font-weight: bold;'>");
		cadena.append(String.format("<td colspan='3' style='border: 1px solid black; padding: 8px;'>Total</td>"));
		cadena.append(String.format("<td style='border: 1px solid black; padding: 8px;'>%s</td>", precioTotal));
		cadena.append("</tr>");
		cadena.append("</table>");

		return cadena.toString();
	}

	public boolean sendEmail(String to) {
		if (!to.contains("@")) {
			to += "@uniovi.es";
		}

		String subject = "Tienda Deportes IPS - Resumen Compra";
		String bodyHtml = getCompraHtml();
		final String username = System.getenv("IPS_MAIL_USER");
		final String password = System.getenv("IPS_MAIL_PASSWORD");
		if (username == null || username.isEmpty() || password == null || password.isEmpty()) {
			System.err.println("Configura las variables de entorno IPS_MAIL_USER e IPS_MAIL_PASSWORD para enviar correos.");
			return false;
		}

		Properties props = new Properties();
		props.put("mail.smtp.auth", "true");
		props.put("mail.smtp.starttls.enable", "true");
		props.put("mail.smtp.host", "smtp.gmail.com");
		props.put("mail.smtp.port", "587");
		props.put("mail.smtp.localhost", "localhost");

		Session session = Session.getInstance(props, new javax.mail.Authenticator() {
			@Override
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(username, password);
			}
		});

		try {
			Message message = new MimeMessage(session);
			message.setFrom(new InternetAddress(username));
			message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
			message.setSubject(subject);

			StringBuilder htmlCorreo = new StringBuilder();
			htmlCorreo.append("<!DOCTYPE html>");
			htmlCorreo.append("<html lang='es'>");
			htmlCorreo.append("<head>");
			htmlCorreo.append("<meta charset='UTF-8'>");
			htmlCorreo.append("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
			htmlCorreo.append("<title>Resumen de Compra</title>");
			htmlCorreo.append("</head>");
			htmlCorreo
					.append("<body style='font-family: Arial, sans-serif; background-color: #f4f4f4; padding: 20px;'>");
			htmlCorreo.append(
					"<div style='max-width: 600px; margin: 0 auto; background-color: #ffffff; padding: 20px;'>");
			htmlCorreo.append("<h1 style='color: #333;'>Gracias por tu compra en Tienda Deportes IPS</h1>");
			htmlCorreo.append("<p style='color: #555;'>Aqui tienes el resumen de tu compra:</p>");
			htmlCorreo.append(bodyHtml);
			htmlCorreo.append("<p style='margin-top: 20px;'>Si tienes alguna pregunta, no dudes en contactarnos.</p>");
			htmlCorreo.append("<div style='margin-top: 20px; font-size: 12px; color: #888;'>");
			htmlCorreo.append("<p>&copy; 2024 Tienda Deportes IPS. Todos los derechos reservados.</p>");
			htmlCorreo.append("</div>");
			htmlCorreo.append("</div>");
			htmlCorreo.append("</body>");
			htmlCorreo.append("</html>");

			String finalHtmlCorreo = htmlCorreo.toString();

			MimeBodyPart cuerpoHtml = new MimeBodyPart();
			cuerpoHtml.setContent(finalHtmlCorreo, "text/html"); 

			Multipart multipart = new MimeMultipart();
			multipart.addBodyPart(cuerpoHtml);

			message.setContent(multipart);

			Transport.send(message);
			return true;

		} catch (MessagingException e) {
			e.printStackTrace();
			return false;
		}
	}

	public List<Merchandising> filtro(String filtro) {
		List<Merchandising> filtroProductos = new ArrayList<Merchandising>();
		switch (filtro) {
		case "Todos":
			filtroProductos = gestMerch.getMerchandising();
			productos = filtroProductos;
			break;
		case "Camisetas":
			filtroProductos = gestMerch.getMerchandisingFiltro(TipoProducto.CAMISETAS);
			productos = filtroProductos;
			break;
		case "Pantalones":
			filtroProductos = gestMerch.getMerchandisingFiltro(TipoProducto.PANTALONES);
			productos = filtroProductos;
			break;
		case "Medias":
			filtroProductos = gestMerch.getMerchandisingFiltro(TipoProducto.MEDIAS);
			productos = filtroProductos;
			break;
		case "Mochilas":
			filtroProductos = gestMerch.getMerchandisingFiltro(TipoProducto.MOCHILAS);
			productos = filtroProductos;
			break;
		case "Bufandas":
			filtroProductos = gestMerch.getMerchandisingFiltro(TipoProducto.BUFANDAS);
			productos = filtroProductos;
			break;
		default:
			filtroProductos = gestMerch.getMerchandising();
			productos = filtroProductos;
			break;
		}
		return filtroProductos;
	}

	public void inicializarListas() {
		productos = gestMerch.getMerchandising();
		ventas.clear();
		cesta.clear();
	}

}
