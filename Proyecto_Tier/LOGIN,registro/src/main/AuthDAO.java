package main;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

/** Maneja login y registro de usuarios en MySQL. */
public class AuthDAO {

    public UsuarioSesion login(String correo, String contrasena) throws SQLException {
        String sql = "SELECT u.id_usuario, u.nombre, u.correo, r.nombre_rol "
                + "FROM usuario u INNER JOIN rol r ON u.id_rol = r.id_rol "
                + "WHERE u.correo = ? AND u.contrasena = ? AND u.estado = 'ACTIVO'";

        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, correo);
            ps.setString(2, contrasena);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new UsuarioSesion(
                            rs.getInt("id_usuario"),
                            rs.getString("nombre"),
                            rs.getString("correo"),
                            rs.getString("nombre_rol")
                    );
                }
            }
        }
        return null;
    }

    public boolean existeCorreo(String correo) throws SQLException {
        String sql = "SELECT id_usuario FROM usuario WHERE correo = ?";
        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, correo);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public int registrarUsuario(String nombre, String correo, String contrasena, String telefono) throws SQLException {
        String sql = "INSERT INTO usuario (id_rol, nombre, correo, contrasena, telefono) VALUES (2, ?, ?, ?, ?)";
        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, nombre);
            ps.setString(2, correo);
            ps.setString(3, contrasena);
            ps.setString(4, telefono);
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    new HistorialDAO().registrar(id, "REGISTRO", "El usuario creo su cuenta desde la interfaz de registro.");
                    return id;
                }
            }
        }
        return 0;
    }
}
