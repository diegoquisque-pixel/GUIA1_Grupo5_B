import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class MascotaInfoDAO {

    public static void crearTablaSiNoExiste() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS MASCOTAS_INFO ("
                + "id_info INT AUTO_INCREMENT PRIMARY KEY, "
                + "nombre_animal VARCHAR(100) NOT NULL UNIQUE, "
                + "informacion TEXT, "
                + "alimentacion TEXT, "
                + "consejos TEXT, "
                + "fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP, "
                + "fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP"
                + ") CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci";

        try (Connection cn = Conexion.getConnection(); Statement st = cn.createStatement()) {
            st.executeUpdate(sql);
        }
    }

    public static int insertar(String nombreAnimal, String informacion, String alimentacion, String consejos) throws SQLException {
        crearTablaSiNoExiste();
        String sql = "INSERT INTO MASCOTAS_INFO(nombre_animal, informacion, alimentacion, consejos) VALUES (?, ?, ?, ?)";

        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, nombreAnimal);
            ps.setString(2, informacion);
            ps.setString(3, alimentacion);
            ps.setString(4, consejos);
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return 0;
    }

    public static MascotaInfo buscar(String textoBusqueda) throws SQLException {
        crearTablaSiNoExiste();

        boolean esNumero = textoBusqueda.matches("\\d+");
        String sql = esNumero
                ? "SELECT * FROM MASCOTAS_INFO WHERE id_info = ? OR nombre_animal LIKE ? ORDER BY id_info DESC LIMIT 1"
                : "SELECT * FROM MASCOTAS_INFO WHERE nombre_animal LIKE ? ORDER BY id_info DESC LIMIT 1";

        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            if (esNumero) {
                ps.setInt(1, Integer.parseInt(textoBusqueda));
                ps.setString(2, "%" + textoBusqueda + "%");
            } else {
                ps.setString(1, "%" + textoBusqueda + "%");
            }

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new MascotaInfo(
                            rs.getInt("id_info"),
                            rs.getString("nombre_animal"),
                            rs.getString("informacion"),
                            rs.getString("alimentacion"),
                            rs.getString("consejos")
                    );
                }
            }
        }
        return null;
    }

    public static boolean actualizar(int idInfo, String nombreAnimal, String informacion, String alimentacion, String consejos) throws SQLException {
        crearTablaSiNoExiste();
        String sql = "UPDATE MASCOTAS_INFO SET nombre_animal = ?, informacion = ?, alimentacion = ?, consejos = ? WHERE id_info = ?";

        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, nombreAnimal);
            ps.setString(2, informacion);
            ps.setString(3, alimentacion);
            ps.setString(4, consejos);
            ps.setInt(5, idInfo);
            return ps.executeUpdate() > 0;
        }
    }

    public static boolean eliminar(String textoBusqueda) throws SQLException {
        MascotaInfo mascota = buscar(textoBusqueda);
        if (mascota == null) {
            return false;
        }
        return eliminarPorId(mascota.getIdInfo());
    }

    public static boolean eliminarPorId(int idInfo) throws SQLException {
        crearTablaSiNoExiste();
        String sql = "DELETE FROM MASCOTAS_INFO WHERE id_info = ?";

        try (Connection cn = Conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, idInfo);
            return ps.executeUpdate() > 0;
        }
    }
}
