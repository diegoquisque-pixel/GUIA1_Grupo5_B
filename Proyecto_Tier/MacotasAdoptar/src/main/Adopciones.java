package main;

import javax.swing.*;
import java.awt.*;

public class Adopciones extends JFrame {

    public JPanel panelListaMascotas;

    public Adopciones() {
        setTitle("TIER Nuestras Mascotas");
        setSize(850, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        getContentPane().setBackground(Color.decode("#f4eade"));

        JLabel lblLogo = new JLabel();
        lblLogo.setBounds(15, 10, 250, 65);
        cargarImagenDirecta(lblLogo, "src/Imagenes/Logo_Tier.png", 250, 65);
        add(lblLogo);

        JLabel lblNavbar = new JLabel();
        lblNavbar.setBounds(15, 85, 805, 40);
        cargarImagenDirecta(lblNavbar, "src/Imagenes/Biblioteca_Tier.png", 805, 40);
        add(lblNavbar);

        JLabel lblTitulo = new JLabel("Nuestras Mascotas", SwingConstants.CENTER);
        lblTitulo.setBounds(15, 135, 805, 35);
        lblTitulo.setFont(EstiloAdopciones.FUENTE_SUBTITULO);
        lblTitulo.setForeground(Color.decode("#8a5a44"));
        add(lblTitulo);

        panelListaMascotas = new JPanel();
        panelListaMascotas.setLayout(null);
        panelListaMascotas.setBackground(new Color(0, 0, 0, 0));
        panelListaMascotas.setBounds(15, 175,780, 420);
        add(panelListaMascotas);

        JPanel tarjeta1 = crearTarjetaMascota(
                "src/Imagenes/Golden_Tier.png",
                "src/Imagenes/MarcoRosa_Tier.png",
                "src/Imagenes/InfoRosa_Tier.png",
                "src/Imagenes/AdoptarRosa_Tier.png",
                "Nombre: Max\nEdad: 2 años\nPersonalidad: Muy juguetón, le encantan las pelotas y correr en el parque.", 180);

        JPanel tarjeta2 = crearTarjetaMascota(
                "src/Imagenes/Gatito_Tier.png",
                "src/Imagenes/MarcoAzul_Tier.png",
                "src/Imagenes/InfoAzul_Tier.png",
                "src/Imagenes/AdoptarAzul_Tier.png",
                "Nombre: Luna\nEdad: 5 meses\nPersonalidad: Tranquila, ronronea mucho cuando", 180);

        panelListaMascotas.add(tarjeta1);
        panelListaMascotas.add(tarjeta2);
    }

    private JPanel crearTarjetaMascota(String rutaFoto, String rutaMarco, String rutaInfo, String rutaAdoptar, String datosTexto, int posY) {
        JPanel panelTarjeta = new JPanel();
        panelTarjeta.setBounds(120, posY, 600, 160);
        panelTarjeta.setLayout(null);
        panelTarjeta.setOpaque(false);

        JLabel lblFoto = new JLabel();
        lblFoto.setBounds(15, 15, 110, 110);
        cargarImagenDirecta(lblFoto, rutaFoto, 100, 100);

        JLabel lblMarco = new JLabel();
        lblMarco.setBounds(10, 10, 120, 120);
        cargarImagenDirecta(lblMarco, rutaMarco, 120, 128);
        panelTarjeta.add(lblFoto);
        panelTarjeta.add(lblMarco);

        JLabel lblFondoInfo = new JLabel();
        lblFondoInfo.setBounds(145, 15, 280, 110);
        cargarImagenDirecta(lblFondoInfo, rutaInfo, 280, 110);

        JTextArea txtInfo = new JTextArea(datosTexto);
        txtInfo.setBounds(15, 10, 250, 90);
        txtInfo.setFont(EstiloAdopciones.FUENTE_INFO_MASCOTA);
        txtInfo.setForeground(EstiloAdopciones.TEXTO_NEGRO);
        txtInfo.setLineWrap(true);
        txtInfo.setWrapStyleWord(true);
        txtInfo.setEditable(false); // Fijo para el usuario de ad
        txtInfo.setOpaque(false);

        lblFondoInfo.add(txtInfo);

        panelTarjeta.add(lblFondoInfo);

        JButton btnAdoptar = new JButton();
        btnAdoptar.setBounds(440, 15, 110, 110);
        btnAdoptar.setBorder(null);
        btnAdoptar.setContentAreaFilled(false);
        btnAdoptar.setFocusPainted(false);
        btnAdoptar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        try {
            ImageIcon iconBoton = new ImageIcon(rutaAdoptar);
            Image imgEscalada = iconBoton.getImage().getScaledInstance(110, 110, Image.SCALE_SMOOTH);
            btnAdoptar.setIcon(new ImageIcon(imgEscalada));
        } catch (Exception e) {
            System.out.println("Error en botón imagen: " + e.getMessage());
        }

        btnAdoptar.addActionListener(e
                -> {
            JOptionPane.showMessageDialog(this,
                    "¡Has Adoptado!\nGracias por darle un hogar lleno de amor.",
                    "TIER - Adopción Exitosa",
                    JOptionPane.INFORMATION_MESSAGE);
        });
        panelTarjeta.add(btnAdoptar);
        return panelTarjeta;
    }

    private void cargarImagenDirecta(JLabel label, String ruta, int w, int h) {
        try {
            ImageIcon iconoOriginal = new ImageIcon(ruta);
            if (iconoOriginal.getImageLoadStatus() == java.awt.MediaTracker.COMPLETE) {
                Image img = iconoOriginal.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
                label.setIcon(new ImageIcon(img));
            } else {
                System.out.println("No se encontró la imagen en: " + ruta);
            }
        } catch (Exception e) {
            System.out.println("Error gráfico:" + e.getMessage());
        }
        
    }
}
