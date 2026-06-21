import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Conexion {

    private static final String DB_NAME = "tierliebe_db";
    private static final String SERVER_URL = "jdbc:mysql://localhost:3306/?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String DB_URL = "jdbc:mysql://localhost:3306/" + DB_NAME + "?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";

    private static final String USER = "root";
    // Cambia esta contraseña si tu MySQL usa otra, por ejemplo: "12345".
    private static final String PASSWORD = "admin";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("No se encontró el driver de MySQL. Revisa que mysql-connector-j esté agregado en Libraries.", e);
        }

        crearBaseSiNoExiste();
        return DriverManager.getConnection(DB_URL, USER, PASSWORD);
    }

    private static void crearBaseSiNoExiste() throws SQLException {
        try (Connection cn = DriverManager.getConnection(SERVER_URL, USER, PASSWORD);
             Statement st = cn.createStatement()) {
            st.executeUpdate("CREATE DATABASE IF NOT EXISTS " + DB_NAME + " CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci");
        }
    }
}
