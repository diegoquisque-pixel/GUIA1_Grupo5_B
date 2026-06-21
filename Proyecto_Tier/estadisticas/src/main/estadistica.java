package main;

import java.awt.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import org.knowm.xchart.*;
import org.knowm.xchart.style.Styler;

/**
 * Dashboard conectado a la base de datos tierliebe_db.
 */
public class estadistica extends JFrame {

    private static final Color COLOR_ROSA_TIER = new Color(226, 145, 145); 
    private static final Color COLOR_FONDO = new Color(242, 236, 232);
    private static final Color COLOR_MENU = new Color(226, 145, 145);
    private static final Color COLOR_DESTACADO = new Color(230, 145, 145);

    // Variables para almacenar referencias a las tarjetas y poder actualizarlas
    private JLabel lblTotalAdop, lblTotalSolic, lblTotalMasc;

    public estadistica() {
        initComponents();
        cargarDatosReales(); // Cargar datos al iniciar
    }

    private void initComponents() {
        setTitle("Dashboard Administrador - TIER");
        setSize(900, 550);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel fondo = new JPanel();
        fondo.setLayout(null);
        fondo.setBackground(COLOR_FONDO);

        fondo.add(crearMenuLateral());
        fondo.add(crearEncabezadoSuperior());

        // Tarjetas (guardamos referencia a los labels de valor para actualizarlos después)
        fondo.add(crearTarjeta("Adopciones\nTotales", "0", "Cargando...", 200, 80));
        fondo.add(crearTarjeta("Solicitudes\nPendientes", "0", "Cargando...", 380, 80));
        fondo.add(crearTarjeta("Mascotas\nDisponibles", "0", "Cargando...", 560, 80));

        add(fondo);
    }

    /**
     * Consulta la base de datos tierliebe_db y actualiza la interfaz.
     */
    private void cargarDatosReales() {
        try (Connection conn = conexion.getConnection()) {

            // 1. Obtener totales para las tarjetas
            int totalAdopciones = obtenerTotal(conn, "SELECT COUNT(*) FROM ADOPCION");
            int totalUsuarios = obtenerTotal(conn, "SELECT COUNT(*) FROM USUARIO");
            int totalMascotas = obtenerTotal(conn, "SELECT COUNT(*) FROM MASCOTAS");

            actualizarTarjetas(totalAdopciones, totalUsuarios, totalMascotas);

            JPanel fondo = (JPanel) getContentPane().getComponent(0);

            // 2. Gráfico de Líneas (Usa List<Integer>)
            List<String> meses = new ArrayList<>();
            List<Integer> cantAdopciones = new ArrayList<>();
            String sqlMeses = "SELECT MONTH(fecha_publicacion) as mes, COUNT(*) as total "
                    + "FROM ADOPCION GROUP BY mes ORDER BY mes";
            obtenerDatosEnteros(conn, sqlMeses, meses, cantAdopciones);

            if (!meses.isEmpty()) {
                fondo.add(crearGraficoLineas("Adopciones Mensuales", meses, cantAdopciones, 200, 230));
            } else {
                JLabel lblSinDatos = new JLabel("No hay adopciones registradas aún", SwingConstants.CENTER);
                lblSinDatos.setForeground(Color.PINK);
                lblSinDatos.setFont(new Font("Arial", Font.TRUETYPE_FONT, 14));
                lblSinDatos.setBounds(200, 230, 300, 240);
                fondo.add(lblSinDatos);
            }

            // 3. Gráfico de Pastel (Usa List<Double>)
            List<String> especies = new ArrayList<>();
            List<Double> cantEspecies = new ArrayList<>();
            String sqlEspecies = "SELECT e.nombre_comun, COUNT(*) as total "
                    + "FROM MASCOTAS m "
                    + "JOIN RAZA r ON m.id_Raza = r.id_Raza "
                    + "JOIN ESPECIE e ON r.id_Especie = e.id_especie "
                    + "GROUP BY e.nombre_comun";
            obtenerDatosDecimales(conn, sqlEspecies, especies, cantEspecies);

            if (!especies.isEmpty()) {
                fondo.add(crearGraficoPastel("Distribución por Especie", especies, cantEspecies, 560, 230));
            } else {
                JLabel lblSinDatos = new JLabel("No hay mascotas registradas aún", SwingConstants.CENTER);
                lblSinDatos.setForeground(Color.GRAY);
                lblSinDatos.setFont(new Font("Arial", Font.ITALIC, 14));
                lblSinDatos.setBounds(560, 230, 300, 240);
                fondo.add(lblSinDatos);
            }

            repaint();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "Error BD: " + e.getMessage(),
                    "Error de Conexión", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    /**
     * Consulta SQL que devuelve datos enteros (para gráfico de líneas).
     */
    private void obtenerDatosEnteros(Connection conn, String sql,
            List<String> labels, List<Integer> values) throws SQLException {
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            String[] nombresMeses = {"", "Ene", "Feb", "Mar", "Abr", "May", "Jun", "Jul", "Ago", "Sep", "Oct", "Nov", "Dic"};
            while (rs.next()) {
                labels.add(nombresMeses[rs.getInt("mes")]);
                values.add(rs.getInt("total"));
            }
        }
    }

    /**
     * Consulta SQL que devuelve datos decimales (para gráfico de pastel).
     */
    private void obtenerDatosDecimales(Connection conn, String sql,
            List<String> labels, List<Double> values) throws SQLException {
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                labels.add(rs.getString(1)); // nombre_comun
                values.add(rs.getDouble(2)); // total
            }
        }
    }
    // --- MÉTODOS DE CONSULTA SQL ---

    private int obtenerTotal(Connection conn, String sql) throws SQLException {
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            return rs.next() ? rs.getInt(1) : 0;
        }
    }

    private void obtenerAdopcionesPorMes(Connection conn, List<String> meses, List<Integer> cantidades) throws SQLException {
        // Ajusta 'fecha_adopcion' según el nombre real de tu columna de fecha
        String sql = "SELECT MONTH(fecha_adopcion) as mes, COUNT(*) as total "
                + "FROM adopciones GROUP BY mes ORDER BY mes";
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            String[] nombresMeses = {"", "Ene", "Feb", "Mar", "Abr", "May", "Jun", "Jul", "Ago", "Sep", "Oct", "Nov", "Dic"};
            while (rs.next()) {
                meses.add(nombresMeses[rs.getInt("mes")]);
                cantidades.add(rs.getInt("total"));
            }
        }
    }

    private void obtenerMascotasPorEspecie(Connection conn, List<String> especies, List<Double> cantidades) throws SQLException {
        // Ajusta 'especie' y 'disponible' según tus columnas reales
        String sql = "SELECT especie, COUNT(*) as total FROM mascotas WHERE disponible=1 GROUP BY especie";
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                especies.add(rs.getString("especie"));
                cantidades.add((double) rs.getInt("total"));
            }
        }
    }

    // --- ACTUALIZACIÓN DE INTERFAZ ---
    private void actualizarTarjetas(int adopciones, int solicitudes, int disponibles) {
        // Buscamos los componentes en el panel principal para actualizar sus textos
        Component fondo = getContentPane().getComponent(0);
        int count = 0;
        for (Component c : ((JPanel) fondo).getComponents()) {
            if (c instanceof JPanel && ((JPanel) c).getBackground().equals(Color.WHITE) && count < 3) {
                JPanel card = (JPanel) c;
                for (Component comp : card.getComponents()) {
                    if (comp instanceof JLabel) {
                        JLabel lbl = (JLabel) comp;
                        if (lbl.getFont().getSize() == 28) { // El label del valor tiene tamaño 28
                            if (count == 0) {
                                lbl.setText(String.valueOf(adopciones));
                            } else if (count == 1) {
                                lbl.setText(String.valueOf(solicitudes));
                            } else if (count == 2) {
                                lbl.setText(String.valueOf(disponibles));
                            }
                        }
                    }
                }
                count++;
            }
        }
    }

    private JPanel crearGraficoLineas(String titulo, List<String> labels, List<Integer> data, int x, int y) {
        CategoryChart chart = new CategoryChartBuilder()
                .width(280).height(220).title(titulo)
                .xAxisTitle("Mes").yAxisTitle("Cantidad").build();

        // CONFIGURACIÓN DE ESTILO Y COLOR
        chart.getStyler().setPlotBackgroundColor(COLOR_FONDO);
        chart.getStyler().setSeriesColors(new Color[]{COLOR_ROSA_TIER}); // ¡ESTO CAMBIA EL COLOR DE LAS BARRAS!
        chart.getStyler().setDefaultSeriesRenderStyle(CategorySeries.CategorySeriesRenderStyle.Bar); // Asegura que sean barras

        chart.addSeries("Adopciones", labels, data.stream().map(Integer::doubleValue).toList());

        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Color.WHITE);
        p.setBounds(x, y, 300, 240);
        p.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        p.add(new XChartPanel<>(chart), BorderLayout.CENTER);
        return p;
    }

private JPanel crearGraficoPastel(String titulo, List<String> labels, List<Double> data, int x, int y) {
    PieChart chart = new PieChartBuilder().width(280).height(220).title(titulo).build();
    
    // 1. Configurar el estilo ANTES de agregar las series
    chart.getStyler().setLegendPosition(Styler.LegendPosition.OutsideE);
    chart.getStyler().setPlotBackgroundColor(COLOR_FONDO);
    
    // 2. Crear un array de colores rosados (uno por cada especie)
    Color[] coloresRosas = new Color[labels.size()];
    for (int i = 0; i < coloresRosas.length; i++) {
        // Usamos el mismo rosa para todos, o puedes variar la intensidad si quieres
        coloresRosas[i] = COLOR_ROSA_TIER; 
    }
    
    // 3. Asignar los colores al gráfico
    chart.getStyler().setSeriesColors(coloresRosas);
    
    // 4. Agregar las series SIN el tercer parámetro de color
    for(int i = 0; i < labels.size(); i++) {
        chart.addSeries(labels.get(i), data.get(i));
    }
    
    JPanel p = new JPanel(new BorderLayout());
    p.setBackground(Color.WHITE);
    p.setBounds(x, y, 300, 240);
    p.setBorder(BorderFactory.createLineBorder(new Color(200,200,200)));
    p.add(new XChartPanel<>(chart), BorderLayout.CENTER);
    return p;
}

    private JPanel crearMenuLateral() {
        JPanel menu = new JPanel();
        menu.setLayout(null);
        menu.setBackground(COLOR_MENU);
        menu.setBounds(0, 50, 165, 450);
        JLabel adminLabel = new JLabel("ADMIN");
        adminLabel.setForeground(Color.WHITE);
        adminLabel.setBounds(15, 15, 100, 20);
        menu.add(adminLabel);
        String[] opciones = {"Inicio", "Panel de Control", "Adopciones", "Mascotas", "Solicitudes"};
        int yPos = 40;
        for (String opcion : opciones) {
            JButton btn = new JButton(opcion);
            btn.setBounds(10, yPos, 130, 25);
            menu.add(btn);
            yPos += 35;
        }
        JSeparator linea = new JSeparator();
        linea.setBounds(10, 350, 140, 10);
        menu.add(linea);
        JButton btnCerrar = new JButton("Cerrar Sesión");
        btnCerrar.setBounds(10, 370, 140, 25);
        menu.add(btnCerrar);
        return menu;
    }

    private JPanel crearEncabezadoSuperior() {
        JPanel header = new JPanel();
        header.setLayout(null);
        header.setOpaque(false);
        header.setBounds(0, 0, 900, 70);
        JLabel estadisticas = new JLabel("Estadísticas en Tiempo Real");
        estadisticas.setFont(new Font("Arial", Font.BOLD, 20));
        estadisticas.setForeground(COLOR_DESTACADO);
        estadisticas.setBounds(210, 15, 300, 30);
        header.add(estadisticas);
        JLabel resumen = new JLabel("Datos actualizados de tierliebe_db");
        resumen.setBounds(215, 45, 250, 20);
        header.add(resumen);
        try {
            JLabel usuario = new JLabel(new ImageIcon(getClass().getResource("/img/usuario.png")));
            usuario.setBounds(750, 10, 50, 50);
            header.add(usuario);
        } catch (Exception e) {
        }
        JLabel adminTxt = new JLabel("Administrador");
        adminTxt.setBounds(805, 25, 100, 20);
        header.add(adminTxt);
        return header;
    }

    private JPanel crearTarjeta(String t, String v, String d, int x, int y) {
        JPanel card = new JPanel();
        card.setLayout(null);
        card.setBackground(Color.WHITE);
        card.setBounds(x, y, 150, 130);
        card.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        JLabel lblTitulo = new JLabel("<html><center>" + t + "</center></html>");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 12));
        lblTitulo.setBounds(10, 10, 130, 30);
        JLabel lblValor = new JLabel(v, SwingConstants.CENTER);
        lblValor.setFont(new Font("Arial", Font.BOLD, 28));
        lblValor.setForeground(COLOR_DESTACADO);
        lblValor.setBounds(10, 45, 130, 40);
        JLabel lblDesc = new JLabel(d);
        lblDesc.setFont(new Font("Arial", Font.PLAIN, 10));
        lblDesc.setForeground(Color.GRAY);
        lblDesc.setBounds(15, 95, 120, 20);
        card.add(lblTitulo);
        card.add(lblValor);
        card.add(lblDesc);
        return card;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new estadistica().setVisible(true));
    }
}
