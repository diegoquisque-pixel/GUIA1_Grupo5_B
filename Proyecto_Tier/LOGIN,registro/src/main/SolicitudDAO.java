package main;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;

/** Maneja las solicitudes de adopcion guardadas en MySQL. */
public class SolicitudDAO {
    public void crear(int idUsuario, int idEspecie, String motivo, String experiencia) throws SQLException {
        String sql = "INSERT INTO solicitud_adopcion (id_usuario, id_especie, motivo, experiencia) VALUES (?, ?, ?, ?)";
        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, idUsuario); ps.setInt(2, idEspecie); ps.setString(3, motivo); ps.setString(4, experiencia); ps.executeUpdate();
        }
    }

    public DefaultTableModel listarPorUsuario(int idUsuario) throws SQLException {
        DefaultTableModel modelo = new DefaultTableModel(new String[]{"ID", "Especie", "Motivo", "Estado", "Fecha"}, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        String sql = "SELECT s.id_solicitud, e.nombre_comun, s.motivo, s.estado, s.fecha_solicitud "
                + "FROM solicitud_adopcion s INNER JOIN especie e ON s.id_especie=e.id_especie WHERE s.id_usuario=? ORDER BY s.id_solicitud DESC";
        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    modelo.addRow(new Object[]{rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5)});
                }
            }
        }
        return modelo;
    }

    public DefaultTableModel listarTodo() throws SQLException {
        DefaultTableModel modelo = new DefaultTableModel(new String[]{"ID", "Usuario", "Correo", "Especie", "Motivo", "Estado", "Fecha"}, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        String sql = "SELECT s.id_solicitud, u.nombre, u.correo, e.nombre_comun, s.motivo, s.estado, s.fecha_solicitud "
                + "FROM solicitud_adopcion s INNER JOIN usuario u ON s.id_usuario=u.id_usuario INNER JOIN especie e ON s.id_especie=e.id_especie "
                + "ORDER BY s.id_solicitud DESC";
        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                modelo.addRow(new Object[]{rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7)});
            }
        }
        return modelo;
    }

    public void cambiarEstado(int idSolicitud, String estado) throws SQLException {
        String sql = "UPDATE solicitud_adopcion SET estado=? WHERE id_solicitud=?";
        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, estado); ps.setInt(2, idSolicitud); ps.executeUpdate();
        }
    }
}
