package main;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JComboBox;
import javax.swing.table.DefaultTableModel;

/** CRUD de especies para el administrador y catalogo. */
public class EspecieDAO {

    public DefaultTableModel listar() throws SQLException {
        DefaultTableModel modelo = new DefaultTableModel(new String[]{"ID", "Categoria", "Nombre", "Habitat", "Alimentacion", "Estado"}, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        String sql = "SELECT id_especie, categoria, nombre_comun, habitat, alimentacion, estado FROM especie ORDER BY id_especie";
        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                modelo.addRow(new Object[]{rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6)});
            }
        }
        return modelo;
    }

    public void llenarCombo(JComboBox<ItemCombo> combo) throws SQLException {
        combo.removeAllItems();
        String sql = "SELECT id_especie, nombre_comun FROM especie WHERE estado = 'DISPONIBLE' ORDER BY nombre_comun";
        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                combo.addItem(new ItemCombo(rs.getInt(1), rs.getString(2)));
            }
        }
    }

    public DefaultTableModel listarPorCategoria(String categoria) throws SQLException {
        DefaultTableModel modelo = new DefaultTableModel(new String[]{"ID", "Nombre", "Habitat", "Alimentacion", "Descripcion"}, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        String sql = "SELECT id_especie, nombre_comun, habitat, alimentacion, descripcion FROM especie WHERE categoria = ? ORDER BY nombre_comun";
        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, categoria);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    modelo.addRow(new Object[]{rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5)});
                }
            }
        }
        return modelo;
    }

    public void insertar(String categoria, String nombre, String descripcion, String habitat, String alimentacion, String cuidados, String imagen, String estado) throws SQLException {
        String sql = "INSERT INTO especie (categoria, nombre_comun, descripcion, habitat, alimentacion, cuidados, imagen, estado) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, categoria); ps.setString(2, nombre); ps.setString(3, descripcion); ps.setString(4, habitat);
            ps.setString(5, alimentacion); ps.setString(6, cuidados); ps.setString(7, imagen); ps.setString(8, estado);
            ps.executeUpdate();
        }
    }

    public void actualizar(int id, String categoria, String nombre, String descripcion, String habitat, String alimentacion, String cuidados, String imagen, String estado) throws SQLException {
        String sql = "UPDATE especie SET categoria=?, nombre_comun=?, descripcion=?, habitat=?, alimentacion=?, cuidados=?, imagen=?, estado=? WHERE id_especie=?";
        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, categoria); ps.setString(2, nombre); ps.setString(3, descripcion); ps.setString(4, habitat);
            ps.setString(5, alimentacion); ps.setString(6, cuidados); ps.setString(7, imagen); ps.setString(8, estado); ps.setInt(9, id);
            ps.executeUpdate();
        }
    }

    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM especie WHERE id_especie=?";
        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
