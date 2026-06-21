package Main;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class CRUD {
    private Connection conexion;

    public CRUD(Connection conexion) {
        this.conexion = conexion;
    }

    // CREATE - Ajustado a la tabla USUARIO real
    public void crear(String nombre, String correo, String contrasena, int idRol) {
        String sql = "INSERT INTO USUARIO (Nombre, Correo, Contrasena, id_Rol, Fecha_Registro) VALUES (?, ?, ?, ?, CURDATE())";
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setString(1, nombre);
            pstmt.setString(2, correo);
            pstmt.setString(3, contrasena);
            pstmt.setInt(4, idRol);
            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Usuario creado exitosamente.");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al crear usuario: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // READ - Usando nombres exactos de columnas y tabla
    public DefaultTableModel leer() {
        // Hacemos JOIN con ROL para mostrar el nombre del rol en lugar del ID
        String sql = "SELECT u.id_usuario, u.Nombre, u.Correo, r.Nombre_Rol, u.Fecha_Registro " +
                     "FROM USUARIO u " +
                     "JOIN ROL r ON u.id_Rol = r.id_Rol";
        
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.setColumnIdentifiers(new Object[]{"ID", "Nombre", "Correo", "Rol", "Fecha Registro"});

        try (Statement stmt = conexion.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Object[] fila = {
                    rs.getInt("id_usuario"),
                    rs.getString("Nombre"),      // Mayúscula inicial según tu BD
                    rs.getString("Correo"),
                    rs.getString("Nombre_Rol"),  // Mostramos el nombre del rol, no el ID
                    rs.getDate("Fecha_Registro")
                };
                modelo.addRow(fila);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al leer usuarios: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        return modelo;
    }

    // UPDATE - Ajustado a columnas reales
    public void actualizar(int id, String nombre, String correo, String contrasena, int idRol) {
        String sql = "UPDATE USUARIO SET Nombre = ?, Correo = ?, Contrasena = ?, id_Rol = ? WHERE id_usuario = ?";
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setString(1, nombre);
            pstmt.setString(2, correo);
            pstmt.setString(3, contrasena);
            pstmt.setInt(4, idRol);
            pstmt.setInt(5, id);
            int filas = pstmt.executeUpdate();
            if (filas > 0) {
                JOptionPane.showMessageDialog(null, "Usuario actualizado exitosamente.");
            } else {
                JOptionPane.showMessageDialog(null, "Usuario no encontrado.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // DELETE - Tabla USUARIO en mayúsculas
    public void eliminar(int id) {
        String sql = "DELETE FROM USUARIO WHERE id_usuario = ?";
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int filas = pstmt.executeUpdate();
            if (filas > 0) {
                JOptionPane.showMessageDialog(null, "Usuario eliminado exitosamente.");
            } else {
                JOptionPane.showMessageDialog(null, "Usuario no encontrado.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}