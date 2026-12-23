package ips.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import ips.model.Noticia;
import ips.util.Database;
import ips.util.LoggerUtil;

public class GestionNoticias {

	private static Database db = new Database();
	private static final String FINDALL = "SELECT * FROM Noticias";
	private static final String UPDATE = "UPDATE Noticias SET titulo = ?, contenido = ?, imagen = ? WHERE id = ?";
	private static final String FINDBYID = "SELECT * FROM Noticias WHERE id = ?";
	private static final String INSERT = "INSERT INTO Noticias(titulo,contenido,imagen) VALUES (?,?,?)";
	private static final String DELETE = "DELETE FROM Noticias WHERE id = ?";

	public List<Noticia> getNoticias(){
		try (Connection con = db.getConnection();){
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery(FINDALL);
			LoggerUtil.getInstance().logLectura("Noticias", "Recupera todas las noticias");
			return toListNoticias(rs);
		}catch(SQLException e) {
			e.printStackTrace();
			return new ArrayList<Noticia>();
		}
	}

	private List<Noticia> toListNoticias(ResultSet rs) throws SQLException {
		List<Noticia> result = new ArrayList<Noticia>();
		if(!rs.next()) {
			return result;
		}
		do {
			if(rs.getString("imagen")!=null) {
				result.add(new Noticia(rs.getInt("id"), rs.getString("titulo"), rs.getString("contenido"),rs.getString("imagen")));
			}
			else {
				result.add(new Noticia(rs.getInt("id"), rs.getString("titulo"), rs.getString("contenido")));
			}
		}while(rs.next());
		
		return result;
	}

	public void update(Noticia n) {
		try (Connection con = db.getConnection();){
			PreparedStatement pst = con.prepareStatement(UPDATE);
			pst.setString(1,n.getTitulo());
			pst.setString(2, n.getContenido());
			pst.setString(3, n.getImagen()==Noticia.NOT_IMAGE ? null:n.getImagen());
			pst.setInt(4, n.getId());
			pst.executeUpdate();
			LoggerUtil.getInstance().logEscritura("Noticias", "Actualiza la noticia con id "+n.getId());
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void add(Noticia n) {
		try (Connection con = db.getConnection();){
			PreparedStatement pst = con.prepareStatement(INSERT);
			pst.setString(1,n.getTitulo());
			pst.setString(2, n.getContenido());
			pst.setString(3, n.getImagen() == Noticia.NOT_IMAGE ? null : n.getImagen());
			pst.executeUpdate();
			LoggerUtil.getInstance().logEscritura("Noticias", "Inserta nueva noticia");
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	public Noticia findNoticiaById(int id) {
		try (Connection con = db.getConnection();){
			PreparedStatement pst = con.prepareStatement(FINDBYID);
			pst.setInt(1,id);
			ResultSet rs = pst.executeQuery();
			LoggerUtil.getInstance().logLectura("Noticias", "Recupera la noticia con id "+id);
			return toNoticia(rs);
		}catch(SQLException e) {
			e.printStackTrace();
			return null;
		}
	}

	private Noticia toNoticia(ResultSet rs) throws SQLException {
		if(!rs.next()) {
			return null;
		}
		return new Noticia(rs.getInt("id"), rs.getString("titulo"), rs.getString("contenido"), rs.getString("imagen"));
	}

	public void delete(int id) {
		try (Connection con = db.getConnection();){
			PreparedStatement pst = con.prepareStatement(DELETE);
			pst.setInt(1,id);
			pst.executeUpdate();
			LoggerUtil.getInstance().logEscritura("Noticias", "Elimina la noticia con id "+id);
		}catch(SQLException e) {
			e.printStackTrace();
		}		
	}
	
}
