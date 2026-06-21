package main;

import java.awt.*;
import javax.swing.*;
// Imports necesarios para el mapa real
import org.jxmapviewer.JXMapViewer;
import org.jxmapviewer.OSMTileFactoryInfo;
import org.jxmapviewer.input.PanMouseInputListener;
import org.jxmapviewer.input.ZoomMouseWheelListenerCursor;
import org.jxmapviewer.viewer.DefaultTileFactory;
import org.jxmapviewer.viewer.Waypoint;
import org.jxmapviewer.viewer.GeoPosition;
import org.jxmapviewer.viewer.WaypointPainter;
import java.util.Set;
import java.util.HashSet;
import org.jxmapviewer.viewer.DefaultWaypoint;

public class mapa extends JFrame { // El nombre de la clase coincide con el archivo

    private JPanel panelPrincipal;
    private JXMapViewer mapViewer; 

    public mapa() {
        initComponents();
    }

    private void initComponents() {
        setTitle("TIER - Mapa de Ayuda");
        setSize(900, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        panelPrincipal = new JPanel();
        panelPrincipal.setLayout(null);
        panelPrincipal.setBackground(new Color(240, 235, 232));

        // --- LOGO ---
        try {
            ImageIcon logoOriginal = new ImageIcon(getClass().getResource("/img/logo.png"));
            Image logoEscalado = logoOriginal.getImage().getScaledInstance(250, 70, Image.SCALE_SMOOTH);
            JLabel logo = new JLabel(new ImageIcon(logoEscalado));
            logo.setBounds(10, 10, 250, 70);
            panelPrincipal.add(logo);
        } catch (Exception e) {
            System.out.println("Logo no encontrado");
        }

        // --- CONTENEDOR PRINCIPAL ---
        JPanel contenedor = new JPanel();
        contenedor.setLayout(null);
        contenedor.setBounds(10, 80, 860, 430);
        contenedor.setBackground(Color.WHITE);
        panelPrincipal.add(contenedor);

        // --- TÍTULOS Y DESCRIPCIÓN ---
        JLabel lblAyuda = new JLabel("<html><center>Centros de ayuda<br>para mascotas</center></html>");
        lblAyuda.setFont(new Font("Arial", Font.BOLD, 22));
        lblAyuda.setBounds(40, 10, 220, 60);
        contenedor.add(lblAyuda);

        JLabel lblInfo = new JLabel("<html>Encuentra clínicas, farmacias y lugares<br>de adopción cerca de ti.</html>");
        lblInfo.setBounds(30, 70, 250, 40);
        contenedor.add(lblInfo);

        // --- BOTONES DE NAVEGACIÓN ---
        JButton btnClinicas = crearBoton("Clínicas veterinarias", new Color(208, 225, 240), "/img/veterinaria.png", 120);
        contenedor.add(btnClinicas);

        JButton btnFarmacias = crearBoton("Farmacias veterinarias", new Color(247, 231, 205), "/img/farmacia.png", 175);
        contenedor.add(btnFarmacias);

        JButton btnAdopcion = crearBoton("Centros de adopción", new Color(241, 225, 225), "/img/adopcion.png", 230);
        contenedor.add(btnAdopcion);

        JButton btnUbicacion = crearBoton("Tu ubicación", new Color(248, 225, 225), "/img/ubicacion.png", 280);
        contenedor.add(btnUbicacion);

        // ---------------- MAPA REAL FUNCIONAL ---------------- //
        mapViewer = new JXMapViewer();
        mapViewer.setBounds(280, 10, 560, 410); 
        
        // Configurar OpenStreetMap con HTTPS explícito
        org.jxmapviewer.viewer.TileFactoryInfo info = new OSMTileFactoryInfo(
                "OpenStreetMap",
                "https://tile.openstreetmap.org"
        );

DefaultTileFactory tileFactory = new DefaultTileFactory(info);


        mapViewer.setTileFactory(tileFactory);
        

        // Ubicación inicial: Ciudad de Guatemala
GeoPosition centro = new GeoPosition(14.6349, -90.5069);
        mapViewer.setAddressLocation(centro);
        mapViewer.setZoom(13); // Aumenté un poco el zoom para ver mejor la ciudad

        // Habilitar movimiento con mouse y zoom con rueda
        PanMouseInputListener panListener = new PanMouseInputListener(mapViewer);
        mapViewer.addMouseListener(panListener);
        mapViewer.addMouseMotionListener(panListener);
        mapViewer.addMouseWheelListener(new ZoomMouseWheelListenerCursor(mapViewer));

        // Agregar un marcador (pin) en el centro
        Set<Waypoint> waypoints = new HashSet<>();
        waypoints.add(new DefaultWaypoint(centro));
        
        WaypointPainter<Waypoint> painter = new WaypointPainter<>();
        painter.setWaypoints(waypoints);
        mapViewer.setOverlayPainter(painter);

        contenedor.add(mapViewer);
        add(panelPrincipal);
    }

    // Método auxiliar para crear botones limpios
    private JButton crearBoton(String texto, Color color, String iconPath, int y) {
        JButton btn = new JButton(texto);
        btn.setBounds(25, y, 230, 45);
        btn.setBackground(color);
        btn.setFocusPainted(false);
        try {
            btn.setIcon(new ImageIcon(getClass().getResource(iconPath)));
        } catch (Exception e) {
            // Si no encuentra el icono, deja el botón solo con texto
        }
        return btn;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new mapa().setVisible(true);
        });
    }
}