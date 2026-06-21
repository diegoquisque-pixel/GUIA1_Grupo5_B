package main;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BienvenidaAdmin extends JFrame {

    private JButton btnDatos;
    private JButton btnMascotas;
    private JButton btnInformacion;
    private JLabel lblAvatar;

    public BienvenidaAdmin() {

        setTitle("TIER - Administrador");
        setSize(850, 540);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        getContentPane().setBackground(new Color(245, 239, 236));

        JLabel lblEsquina1 = new JLabel();
        lblEsquina1.setBounds(0, 0, 240, 220);
        cargarImagen(lblEsquina1, "src/Imagenes/Esquina1_Tier.png", 240, 220);
        add(lblEsquina1);

        JLabel lblEsquina2 = new JLabel();
        lblEsquina2.setBounds(580, 320, 270, 220);
        cargarImagen(lblEsquina2, "src/Imagenes/Esquina2_Tier.png", 270, 220);
        add(lblEsquina2);
        add(lblEsquina1);
        add(lblEsquina2);

        getContentPane().setComponentZOrder(lblEsquina1, getContentPane().getComponentCount()-1);
        getContentPane().setComponentZOrder(lblEsquina2, getContentPane().getComponentCount()-1);
        
        
        JLabel lblLogo = new JLabel();
        lblLogo.setBounds(500, 15, 220, 70);
        cargarImagen(lblLogo, "src/Imagenes/Logo_Tier.png", 220, 70);
        add(lblLogo);

        lblAvatar = new JLabel();
        lblAvatar.setBounds(740, 15, 60, 60);
        cargarImagen(lblAvatar, "src/Imagenes/Usuario_Tier.png", 80, 80);
        lblAvatar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        lblAvatar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                JOptionPane.showMessageDialog(
                        null,
                        "Perfil del Administrador",
                        "Usuario",
                        JOptionPane.INFORMATION_MESSAGE
                );

                
            }
        });

        add(lblAvatar);

        JLabel lblBienvenido = new JLabel("Bienvenido de vuelta");
        lblBienvenido.setBounds(220, 140, 420, 50);
        lblBienvenido.setHorizontalAlignment(SwingConstants.CENTER);
        lblBienvenido.setFont(new Font("Comic Sans MS", Font.BOLD, 39));
        add(lblBienvenido);

        JLabel lblAdmin = new JLabel("Administrador");
        lblAdmin.setBounds(250, 200, 350, 40);
        lblAdmin.setHorizontalAlignment(SwingConstants.CENTER);
        lblAdmin.setFont(new Font("Comic Sans MS", Font.BOLD, 25));
        add(lblAdmin);

        
        btnDatos = new JButton("Datos");
        btnDatos.setBounds(110, 290, 230, 40);
        btnDatos.setBackground(new Color(236, 208, 124));
        btnDatos.setFocusPainted(false);
        btnDatos.setFont(new Font("Comic Sans MS", Font.BOLD, 20));

        btnDatos.addActionListener(e -> {
            JOptionPane.showMessageDialog(
                    null,
                    "Abrir ventana de Datos"
            );

       
        });

        add(btnDatos);

        btnMascotas = new JButton("Mascotas");
        btnMascotas.setBounds(430, 290, 230, 40);
        btnMascotas.setBackground(new Color(168, 205, 229));
        btnMascotas.setFocusPainted(false);
        btnMascotas.setFont(new Font("Comic Sans MS", Font.BOLD, 20));

        btnMascotas.addActionListener(e -> {
            JOptionPane.showMessageDialog(
                    null,
                    "Abrir ventana de Mascotas"
            );

        });

        add(btnMascotas);

        btnInformacion = new JButton("Información");
        btnInformacion.setBounds(270, 370, 260, 40);
        btnInformacion.setBackground(new Color(230, 145, 145));
        btnInformacion.setFocusPainted(false);
        btnInformacion.setFont(new Font("Comic Sans MS", Font.BOLD, 20));

        btnInformacion.addActionListener(e -> {
            JOptionPane.showMessageDialog(
                    null,
                    "Abrir ventana de Información"
            );

           
        });

        add(btnInformacion);
    }

    private void cargarImagen(JLabel label, String ruta, int ancho, int alto) {
        try {

            ImageIcon icono = new ImageIcon(ruta);

            Image imagen = icono.getImage().getScaledInstance(
                    ancho,
                    alto,
                    Image.SCALE_SMOOTH
            );

            label.setIcon(new ImageIcon(imagen));

        } catch (Exception e) {

            System.out.println("Error al cargar imagen: " + e.getMessage());

        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new BienvenidaAdmin().setVisible(true);
        });

    }
}