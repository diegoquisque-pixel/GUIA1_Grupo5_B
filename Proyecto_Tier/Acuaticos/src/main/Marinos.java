package main;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class Marinos extends JFrame {

    public JButton btnTiburones, btnBallenas, btnPeces, btnCrustaceos, btnCefalopodos, btnTortugas;

    public Marinos() {
        setTitle("TIER Marinos");
        setSize(800, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        getContentPane().setBackground(EstiloAcuaticos.FONDO);

        JLabel lblLogo = new JLabel();
        lblLogo.setBounds(20, 15, 400, 90);
        try {
            URL url = getClass().getResource("/Imagenes/logo_TIER.png");
            if (url != null) {
                ImageIcon iconoOriginal = new ImageIcon(url);
                Image imgEscalada = iconoOriginal.getImage().getScaledInstance(lblLogo.getWidth(), lblLogo.getHeight(), Image.SCALE_SMOOTH);
                lblLogo.setIcon(new ImageIcon(imgEscalada));
            }
        } catch (Exception e) {
            System.out.println("Error al cargar el logo: + e.getMessage()");
        }
        add(lblLogo);
        btnTiburones = crearBotonAnimal("TIBURONES", "Tiburon_Tier.png", 130, 120);
        btnBallenas = crearBotonAnimal("BALLENAS", "Ballena_Tier.png", 330, 90);
        btnPeces = crearBotonAnimal("PECES", "Pez_Tier.png", 530, 120);

        btnCrustaceos = crearBotonAnimal("CRUSTACEOS", "Crustaseo_Tier.png", 110, 310);
        btnCefalopodos = crearBotonAnimal("CEFALOPODOS", "Cefalopodo_Tier.png", 310, 310);
        btnTortugas = crearBotonAnimal("TORTUGAS", "Tortuga_Tier.png", 510, 310);

        add(btnTiburones);
        add(btnBallenas);
        add(btnPeces);
        add(btnCrustaceos);
        add(btnCefalopodos);
        add(btnTortugas);
    }

    private JButton crearBotonAnimal(String texto, String nombreImagen, int x, int y) {
        JButton boton = new JButton();
        boton.setBounds(x, y, 140, 140);
        boton.setBackground(EstiloAcuaticos.BLANCO);
        boton.setBorder(BorderFactory.createLineBorder(EstiloAcuaticos.BORDE_BOTON, 5, true));
        boton.setFocusPainted(false);

        try {
            URL urlImg = getClass().getResource("/Imagenes/" + nombreImagen);
            if (urlImg != null) {
                ImageIcon iconoOriginal = new ImageIcon(urlImg);
                Image imgEscalada = iconoOriginal.getImage().getScaledInstance(110, 110, Image.SCALE_SMOOTH);
                boton.setIcon(new ImageIcon(imgEscalada));
            } else {
                System.out.println("No se encontró la imagen:" + nombreImagen);
            }
        } catch (Exception e) {
            System.out.println("Error al procesar la imagen " + nombreImagen + ": " + e.getMessage());
        }
        JLabel lblTexto = new JLabel(texto, SwingConstants.CENTER);
        lblTexto.setBounds(x - 10, y + 145, 160, 25);
        lblTexto.setFont(EstiloAcuaticos.FUENTE_BOTONES);
        lblTexto.setForeground(EstiloAcuaticos.TEXTO_PRINCIPAL);
        add(lblTexto);
        return boton;
    }

}
