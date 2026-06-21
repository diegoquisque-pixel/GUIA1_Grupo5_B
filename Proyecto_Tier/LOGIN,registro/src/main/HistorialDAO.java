package main;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;

/** Guarda las acciones que realizan los usuarios. */
public class HistorialDAO {
    public void registrar(int idUsuario, String accion, String descripcion) {
        String sql = "INSERT INTO historial_accion (id_usuario, accion, descripcion) VALUES (?, ?, ?)";
        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            ps.setString(2, accion);
            ps.setString(3, descripcion);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("No se pudo registrar historial: " + e.getMessage());
        }
    }

    public DefaultTableModel listarTodo() throws SQLException {
        DefaultTableModel modelo = new DefaultTableModel(new String[]{"ID", "Usuario", "Correo", "Accion", "Descripcion", "Fecha"}, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        String sql = "SELECT h.id_accion, u.nombre, u.correo, h.accion, h.descripcion, h.fecha_accion "
                + "FROM historial_accion h INNER JOIN usuario u ON h.id_usuario = u.id_usuario "
                + "ORDER BY h.id_accion DESC";
        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                modelo.addRow(new Object[]{
                    rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6)
                });
            }
        }
        return modelo;
    }
}
