package ips.repository;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import ips.model.Credenciales;
import ips.util.Database;
import ips.util.LoggerUtil;

public class GestionCredenciales {

    private static Database db = new Database();

    /**
     * Registra dado un usuario, id y contraseña unas credenciales para un rol respectivo.
     * @param id
     * @param usuario
     * @param contrasena
     * @param rol
     * @return
     */
    public boolean aniadirCredenciales(int id, String usuario, String contrasena, String rol) {
        String sentencia = "INSERT INTO Credenciales (id, usuario, contrasena, rol) VALUES (?, ?, ?, ?)";
        try (Connection con = db.getConnection(); 
             PreparedStatement pst = con.prepareStatement(sentencia)) {
            
            String contrasenaHasheada = hashContrasena(contrasena);
            
            pst.setInt(1, id);
            pst.setString(2, usuario);
            pst.setString(3, contrasenaHasheada);
            pst.setString(4, rol);
            
            pst.executeUpdate();
            LoggerUtil.getInstance().logEscritura("Credenciales", "Añadidas nuevas credenciales para usuario "+ usuario);
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Busca el rol del usuario, verificando en todo caso que la contraseña es correcta.
     * Con el rol muestra las funcionalidades respectivas.
     * @param usuario
     * @param contrasena
     * @return
     */
    public Credenciales findCredenciales(String usuario, String contrasena) {
        String sentencia = "SELECT * from credenciales WHERE usuario = ?";
        try (Connection con = db.getConnection(); 
             PreparedStatement pst = con.prepareStatement(sentencia)) {
            
            pst.setString(1, usuario);
            ResultSet rs = pst.executeQuery();
            
            if (rs.next()) {
                String rol = rs.getString("rol");
                String contrasenaGuardada = rs.getString("contrasena");
                int id = rs.getInt("id");                
                if (verificarContrasena(contrasena, contrasenaGuardada)) {
                    return new Credenciales(usuario, contrasena, rol, id);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;  
    }

    /**
     * Verifica que el usuario existe en la base de datos.
     * @param usuario
     * @return
     */
    public boolean existeUsuario(String usuario) {
        String sentencia = "SELECT * FROM Credenciales WHERE usuario = ?";
        try (Connection con = db.getConnection(); 
             PreparedStatement pst = con.prepareStatement(sentencia)) {
            
            pst.setString(1, usuario);
            ResultSet rs = pst.executeQuery();
            LoggerUtil.getInstance().logLectura("Credenciales", "Recupera credenciales del usuario "+ usuario);
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;  
    }
    
    /**
     * Busca para el usuario actual, el id del propio usuario.
     * @param usuario
     * @return
     */
    public int getIdUsuario(String usuario) {
        String sentencia = "SELECT id FROM Credenciales WHERE usuario = ?";
        try (Connection con = db.getConnection();
             PreparedStatement pst = con.prepareStatement(sentencia)) {

            pst.setString(1, usuario);
            ResultSet rs = pst.executeQuery();
            LoggerUtil.getInstance().logLectura("Credenciales", "Recupera id del usuario "+ usuario);
            if (rs.next()) {
                return rs.getInt("id");  
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1; 
    }

    
    /**
     * Verifica que la contraseña introducida es la misma que la almacenada una vez hasheada.
     * @param contrasenaIngresada
     * @param contrasenaGuardada
     * @return
     */
    private boolean verificarContrasena(String contrasenaIngresada, String contrasenaGuardada) {
        String contrasenaHasheada = hashContrasena(contrasenaIngresada);
        return contrasenaGuardada.equals(contrasenaHasheada);
    }
    
    /**
     * Transforma una contraseña a hash a traves del sistema "SHA-256".
     * @param contrasena
     * @return
     */
    private String hashContrasena(String contrasena) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(contrasena.getBytes());
            return bytesToHex(hash);
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Proceso de hasheo
     * @param bytes
     * @return
     */
    private String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }
}
