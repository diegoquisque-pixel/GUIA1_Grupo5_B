import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class CRUDSeguimiento {

    private static final String TABLA = "SEGUIMIENTO_PERSONALIZADO";

    public CRUDSeguimiento() {
        crearTablaSiNoExiste();
    }

    public void crearTablaSiNoExiste() {
        String sql = "CREATE TABLE IF NOT EXISTS " + TABLA + " ("
                + "id_seguimiento INT AUTO_INCREMENT PRIMARY KEY,"
                + "id_usuario INT NULL,"
                + "especie VARCHAR(100) NOT NULL,"
                + "raza VARCHAR(100),"
                + "edad VARCHAR(50),"
                + "peso VARCHAR(50),"
                + "personalidad VARCHAR(150),"
                + "puede_comer TEXT,"
                + "no_le_des TEXT,"
                + "raciones VARCHAR(100),"
                + "recordatorio_comida VARCHAR(100),"
                + "recordatorio_paseo_juego VARCHAR(100),"
                + "recordatorio_vacunas VARCHAR(100),"
                + "fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP"
                + ")";

        try (Connection con = conectar();
             Statement st = con.createStatement()) {
            st.executeUpdate(sql);
        } catch (SQLException e) {
            javax.swing.JOptionPane.showMessageDialog(null, "No se pudo crear/verificar la tabla: " + e.getMessage());
        }
    }

    public int agregar(SeguimientoRegistro r) throws SQLException {
        String sql = "INSERT INTO " + TABLA + " "
                + "(especie, raza, edad, peso, personalidad, puede_comer, no_le_des, raciones, "
                + "recordatorio_comida, recordatorio_paseo_juego, recordatorio_vacunas) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            colocarDatos(ps, r);
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return 0;
    }

    public SeguimientoRegistro buscar(int id) throws SQLException {
        String sql = "SELECT * FROM " + TABLA + " WHERE id_seguimiento = ?";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    SeguimientoRegistro r = new SeguimientoRegistro();
                    r.setId(rs.getInt("id_seguimiento"));
                    r.setEspecie(rs.getString("especie"));
                    r.setRaza(rs.getString("raza"));
                    r.setEdad(rs.getString("edad"));
                    r.setPeso(rs.getString("peso"));
                    r.setPersonalidad(rs.getString("personalidad"));
                    r.setPuedeComer(rs.getString("puede_comer"));
                    r.setNoLeDes(rs.getString("no_le_des"));
                    r.setRaciones(rs.getString("raciones"));
                    r.setRecordatorioComida(rs.getString("recordatorio_comida"));
                    r.setRecordatorioPaseoJuego(rs.getString("recordatorio_paseo_juego"));
                    r.setRecordatorioVacunas(rs.getString("recordatorio_vacunas"));
                    return r;
                }
            }
        }
        return null;
    }

    public boolean modificar(SeguimientoRegistro r) throws SQLException {
        String sql = "UPDATE " + TABLA + " SET "
                + "especie = ?, raza = ?, edad = ?, peso = ?, personalidad = ?, "
                + "puede_comer = ?, no_le_des = ?, raciones = ?, "
                + "recordatorio_comida = ?, recordatorio_paseo_juego = ?, recordatorio_vacunas = ? "
                + "WHERE id_seguimiento = ?";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            colocarDatos(ps, r);
            ps.setInt(12, r.getId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM " + TABLA + " WHERE id_seguimiento = ?";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    public List<String> obtenerRecordatoriosVencidos() throws SQLException {
        List<String> avisos = new ArrayList<>();
        String sql = "SELECT id_seguimiento, especie, raza, recordatorio_comida, "
                + "recordatorio_paseo_juego, recordatorio_vacunas "
                + "FROM " + TABLA;

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            LocalDateTime ahora = LocalDateTime.now();
            while (rs.next()) {
                int id = rs.getInt("id_seguimiento");
                String mascota = texto(rs.getString("especie"));
                String raza = texto(rs.getString("raza"));
                if (!raza.isEmpty()) {
                    mascota += " - " + raza;
                }

                revisarFecha(avisos, id, mascota, "comida", rs.getString("recordatorio_comida"), ahora);
                revisarFecha(avisos, id, mascota, "paseo/juego", rs.getString("recordatorio_paseo_juego"), ahora);
                revisarFecha(avisos, id, mascota, "vacunas", rs.getString("recordatorio_vacunas"), ahora);
            }
        }
        return avisos;
    }

    private void colocarDatos(PreparedStatement ps, SeguimientoRegistro r) throws SQLException {
        ps.setString(1, texto(r.getEspecie()));
        ps.setString(2, texto(r.getRaza()));
        ps.setString(3, texto(r.getEdad()));
        ps.setString(4, texto(r.getPeso()));
        ps.setString(5, texto(r.getPersonalidad()));
        ps.setString(6, texto(r.getPuedeComer()));
        ps.setString(7, texto(r.getNoLeDes()));
        ps.setString(8, texto(r.getRaciones()));
        ps.setString(9, texto(r.getRecordatorioComida()));
        ps.setString(10, texto(r.getRecordatorioPaseoJuego()));
        ps.setString(11, texto(r.getRecordatorioVacunas()));
    }

    private void revisarFecha(List<String> avisos, int id, String mascota, String tipo, String textoFecha, LocalDateTime ahora) {
        LocalDateTime fecha = convertirFecha(textoFecha);
        if (fecha != null && !fecha.isAfter(ahora)) {
            avisos.add("ID " + id + " | " + mascota + " | Recordatorio de " + tipo + " | " + textoFecha.trim());
        }
    }

    private LocalDateTime convertirFecha(String textoFecha) {
        if (textoFecha == null || textoFecha.trim().isEmpty()) {
            return null;
        }

        String valor = textoFecha.trim();
        DateTimeFormatter[] formatosFechaHora = new DateTimeFormatter[] {
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"),
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"),
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"),
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")
        };

        for (DateTimeFormatter formato : formatosFechaHora) {
            try {
                return LocalDateTime.parse(valor, formato);
            } catch (DateTimeParseException e) {
                // intenta con el siguiente formato
            }
        }

        DateTimeFormatter[] formatosFecha = new DateTimeFormatter[] {
            DateTimeFormatter.ofPattern("yyyy-MM-dd"),
            DateTimeFormatter.ofPattern("dd/MM/yyyy")
        };

        for (DateTimeFormatter formato : formatosFecha) {
            try {
                return LocalDate.parse(valor, formato).atStartOfDay();
            } catch (DateTimeParseException e) {
                // intenta con el siguiente formato
            }
        }

        return null;
    }

    private Connection conectar() throws SQLException {
        Connection con = Conexion.getConnection();
        if (con == null) {
            throw new SQLException("No hay conexión con MySQL. Revisa usuario, contraseña, puerto y que MySQL esté encendido.");
        }
        return con;
    }

    private String texto(String valor) {
        return valor == null ? "" : valor.trim();
    }
}
