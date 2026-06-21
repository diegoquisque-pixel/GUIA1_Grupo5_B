

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * Clase CRUD para gestionar la tabla MASCOTAS en tierliebe_db
 */
public class CRUD {
    private Connection conexion;

    public CRUD(Connection conexion) {
        this.conexion = conexion;
    }

    /**
     * CREATE - Registra una nueva mascota
     */
    public void crear(int idUsuario, int idRaza, String nombre, 
                      String fechaNacimiento, String sexo, double peso) {
        String sql = "INSERT INTO MASCOTAS (id_Usuario, id_Raza, nombre, " +
                     "fecha_nacimiento, sexo, peso, Fecha_Registro) " +
                     "VALUES (?, ?, ?, ?, ?, ?, CURDATE())";
        
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setInt(1, idUsuario);
            pstmt.setInt(2, idRaza);
            pstmt.setString(3, nombre);
            pstmt.setString(4, fechaNacimiento); // Formato: YYYY-MM-DD
            pstmt.setString(5, sexo);
            pstmt.setDouble(6, peso);
            
            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "✅ Mascota registrada exitosamente");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "❌ Error al registrar: " + e.getMessage(), 
                                          "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * READ - Obtiene todas las mascotas con información legible
     * @return DefaultTableModel listo para asignar a JTable
     */
    public DefaultTableModel leer() {
        String sql = "SELECT m.id_Mascotas, m.nombre, r.nombre_Raza AS Raza, " +
                     "u.Nombre AS Dueño, m.sexo, m.peso, m.fecha_nacimiento " +
                     "FROM MASCOTAS m " +
                     "JOIN USUARIO u ON m.id_Usuario = u.id_usuario " +
                     "JOIN RAZA r ON m.id_Raza = r.id_Raza " +
                     "ORDER BY m.id_Mascotas";
        
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.setColumnIdentifiers(new Object[]{
            "ID", "Nombre Mascota", "Raza", "Dueño", "Sexo", "Peso (kg)", "F. Nacimiento"
        });

        try (Statement stmt = conexion.createStatement(); 
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                modelo.addRow(new Object[]{
                    rs.getInt("id_Mascotas"),
                    rs.getString("nombre"),
                    rs.getString("Raza"),
                    rs.getString("Dueño"),
                    rs.getString("sexo"),
                    rs.getDouble("peso"),
                    rs.getDate("fecha_nacimiento")
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "❌ Error al cargar mascotas: " + e.getMessage(),
                                          "Error", JOptionPane.ERROR_MESSAGE);
        }
        return modelo;
    }

    /**
     * UPDATE - Modifica datos de una mascota existente
     */
    public void actualizar(int idMascota, int idUsuario, int idRaza, String nombre,
                           String fechaNacimiento, String sexo, double peso) {
        String sql = "UPDATE MASCOTAS SET id_Usuario=?, id_Raza=?, nombre=?, " +
                     "fecha_nacimiento=?, sexo=?, peso=? WHERE id_Mascotas=?";
        
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setInt(1, idUsuario);
            pstmt.setInt(2, idRaza);
            pstmt.setString(3, nombre);
            pstmt.setString(4, fechaNacimiento);
            pstmt.setString(5, sexo);
            pstmt.setDouble(6, peso);
            pstmt.setInt(7, idMascota);
            
            int filas = pstmt.executeUpdate();
            if (filas > 0) {
                JOptionPane.showMessageDialog(null, "✅ Mascota actualizada correctamente");
            } else {
                JOptionPane.showMessageDialog(null, "⚠️ No se encontró la mascota", 
                                              "Advertencia", JOptionPane.WARNING_MESSAGE);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "❌ Error al actualizar: " + e.getMessage(),
                                          "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * DELETE - Elimina una mascota del sistema
     */
    public void eliminar(int idMascota) {
        // Verificar dependencias antes de eliminar
        if (tieneDependencias(idMascota)) {
            JOptionPane.showMessageDialog(null, 
                "⚠️ Esta mascota tiene registros asociados (vacunas, adopciones, etc.).\n" +
                "Elimine primero los registros relacionados.", 
                "No se puede eliminar", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String sql = "DELETE FROM MASCOTAS WHERE id_Mascotas=?";
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setInt(1, idMascota);
            int filas = pstmt.executeUpdate();
            
            if (filas > 0) {
                JOptionPane.showMessageDialog(null, "🗑️ Mascota eliminada correctamente");
            } else {
                JOptionPane.showMessageDialog(null, "⚠️ Mascota no encontrada",
                                              "Advertencia", JOptionPane.WARNING_MESSAGE);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "❌ Error al eliminar: " + e.getMessage(),
                                          "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Verifica si la mascota tiene registros en tablas relacionadas
     */
    private boolean tieneDependencias(int idMascota) {
        String[] tablas = {"MASCOTA_VACUNA", "RECORDATORIOS", "MASCOTA_ENFERMEDAD", "ADOPCION"};
        try {
            for (String tabla : tablas) {
                String sql = "SELECT COUNT(*) FROM " + tabla + " WHERE id_mascota=?";
                try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
                    pstmt.setInt(1, idMascota);
                    ResultSet rs = pstmt.executeQuery();
                    if (rs.next() && rs.getInt(1) > 0) return true;
                }
            }
        } catch (SQLException e) {
            System.err.println("Error verificando dependencias: " + e.getMessage());
        }
        return false;
    }

    /**
     * Método auxiliar: Obtener lista de usuarios para JComboBox
     */
    public DefaultComboBoxModel<String> obtenerUsuarios() {
        DefaultComboBoxModel<String> modelo = new DefaultComboBoxModel<>();
        String sql = "SELECT id_usuario, Nombre FROM USUARIO ORDER BY Nombre";
        try (Statement stmt = conexion.createStatement(); 
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                modelo.addElement(rs.getInt("id_usuario") + " - " + rs.getString("Nombre"));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error cargando usuarios: " + e.getMessage());
        }
        return modelo;
    }

    /**
     * Método auxiliar: Obtener lista de razas para JComboBox
     */
    public DefaultComboBoxModel<String> obtenerRazas() {
        DefaultComboBoxModel<String> modelo = new DefaultComboBoxModel<>();
        String sql = "SELECT id_Raza, nombre_Raza FROM RAZA ORDER BY nombre_Raza";
        try (Statement stmt = conexion.createStatement(); 
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                modelo.addElement(rs.getInt("id_Raza") + " - " + rs.getString("nombre_Raza"));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error cargando razas: " + e.getMessage());
        }
        return modelo;
    }
}
