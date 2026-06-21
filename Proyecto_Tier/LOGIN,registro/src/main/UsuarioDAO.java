package main;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;

/** Permite al administrador ver usuarios registrados. */
public class UsuarioDAO {
    public DefaultTableModel listar() throws SQLException {
        DefaultTableModel modelo = new DefaultTableModel(new String[]{"ID", "Rol", "Nombre", "Correo", "Telefono", "Estado", "Registro"}, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        String sql = "SELECT u.id_usuario, r.nombre_rol, u.nombre, u.correo, u.telefono, u.estado, u.fecha_registro "
                + "FROM usuario u INNER JOIN rol r ON u.id_rol=r.id_rol ORDER BY u.id_usuario";
        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                modelo.addRow(new Object[]{rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7)});
            }
        }
        return modelo;
    }
}
