package main;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;

/** CRUD de mascotas guardadas por cada usuario. */
public class MascotaDAO {

    public DefaultTableModel listarPorUsuario(int idUsuario) throws SQLException {
        DefaultTableModel modelo = new DefaultTableModel(new String[]{"ID", "Nombre", "Tipo", "Edad", "Especie", "Notas", "Fecha"}, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        String sql = "SELECT m.id_mascota, m.nombre_mascota, m.tipo_animal, m.edad, IFNULL(e.nombre_comun,'Sin especie'), m.notas, m.fecha_registro "
                + "FROM mascota_usuario m LEFT JOIN especie e ON m.id_especie=e.id_especie WHERE m.id_usuario=? ORDER BY m.id_mascota DESC";
        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    modelo.addRow(new Object[]{rs.getInt(1), rs.getString(2), rs.getString(3), rs.getInt(4), rs.getString(5), rs.getString(6), rs.getString(7)});
                }
            }
        }
        return modelo;
    }

    public DefaultTableModel listarTodo() throws SQLException {
        DefaultTableModel modelo = new DefaultTableModel(new String[]{"ID", "Usuario", "Mascota", "Tipo", "Edad", "Especie", "Fecha"}, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        String sql = "SELECT m.id_mascota, u.nombre, m.nombre_mascota, m.tipo_animal, m.edad, IFNULL(e.nombre_comun,'Sin especie'), m.fecha_registro "
                + "FROM mascota_usuario m INNER JOIN usuario u ON m.id_usuario=u.id_usuario LEFT JOIN especie e ON m.id_especie=e.id_especie "
                + "ORDER BY m.id_mascota DESC";
        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                modelo.addRow(new Object[]{rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getInt(5), rs.getString(6), rs.getString(7)});
            }
        }
        return modelo;
    }

    public void insertar(int idUsuario, Integer idEspecie, String nombre, String tipo, int edad, String notas) throws SQLException {
        String sql = "INSERT INTO mascota_usuario (id_usuario, id_especie, nombre_mascota, tipo_animal, edad, notas) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            if (idEspecie == null || idEspecie == 0) ps.setNull(2, java.sql.Types.INTEGER); else ps.setInt(2, idEspecie);
            ps.setString(3, nombre); ps.setString(4, tipo); ps.setInt(5, edad); ps.setString(6, notas);
            ps.executeUpdate();
        }
    }

    public void actualizar(int idMascota, int idUsuario, Integer idEspecie, String nombre, String tipo, int edad, String notas) throws SQLException {
        String sql = "UPDATE mascota_usuario SET id_especie=?, nombre_mascota=?, tipo_animal=?, edad=?, notas=? WHERE id_mascota=? AND id_usuario=?";
        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            if (idEspecie == null || idEspecie == 0) ps.setNull(1, java.sql.Types.INTEGER); else ps.setInt(1, idEspecie);
            ps.setString(2, nombre); ps.setString(3, tipo); ps.setInt(4, edad); ps.setString(5, notas); ps.setInt(6, idMascota); ps.setInt(7, idUsuario);
            ps.executeUpdate();
        }
    }

    public void eliminar(int idMascota, int idUsuario) throws SQLException {
        String sql = "DELETE FROM mascota_usuario WHERE id_mascota=? AND id_usuario=?";
        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, idMascota); ps.setInt(2, idUsuario); ps.executeUpdate();
        }
    }
}
