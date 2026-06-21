package main;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class mascotaInfoInvitado extends JFrame {

    public JButton btnInicio, btnBiblioteca, btnAdopciones, btnMascota;

    public mascotaInfoInvitado() {

        setTitle("TIER - Biblioteca de Animales");
        setSize(850, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        getContentPane().setBackground(Color.decode("#F7F0EB"));

        
        JLabel lblLogo = new JLabel();
        lblLogo.setBounds(15, 10, 250, 65);
        cargarImagen(lblLogo, "/img/logo.png", 250, 65);
        add(lblLogo);

        JPanel barraMenu = new JPanel();
        barraMenu.setBounds(15, 85, 805, 40);
        barraMenu.setBackground(Color.decode("#E58D8D"));
        barraMenu.setLayout(new FlowLayout(FlowLayout.LEFT, 18, 5));

        btnInicio = crearBotonMenu("🏠 INICIO");
        btnBiblioteca = crearBotonMenu("🐾 BIBLIOTECA ANIMALES");
        btnAdopciones = crearBotonMenu("♡ ADOPCIONES");
        btnMascota = crearBotonMenu("🐱 TU MASCOTA");

        barraMenu.add(btnInicio);
        barraMenu.add(btnBiblioteca);
        barraMenu.add(btnAdopciones);
        barraMenu.add(btnMascota);

        add(barraMenu);

        JPanel panelInfo = new JPanel();
        panelInfo.setBounds(40, 145, 500, 380);
        panelInfo.setBackground(Color.WHITE);
        panelInfo.setBorder(new LineBorder(Color.decode("#EF8D8D"), 2));
        panelInfo.setLayout(null);

        JLabel lblTitulo1 = new JLabel("Que son las mascotas?");
        lblTitulo1.setBounds(15, 15, 350, 35);
        lblTitulo1.setFont(new Font("Comic Sans MS", Font.BOLD, 24));
        lblTitulo1.setForeground(Color.decode("#A9CCE3"));
        panelInfo.add(lblTitulo1);

        JTextArea txtInfo1 = crearAreaTexto(
                "Una mascota (o animal de compañía) es un animal doméstico que convive con los "
                        + "humanos principalmente para brindar compañía, afecto y entretenimiento. "
                        + "A diferencia de los animales de granja o de trabajo, no se crían para obtener "
                        + "beneficios económicos o alimentos.",
                15, 55, 460, 80);
        panelInfo.add(txtInfo1);

        JLabel lblTitulo2 = new JLabel("Que animales pueden ser una mascota");
        lblTitulo2.setBounds(15, 145, 450, 35);
        lblTitulo2.setFont(new Font("Comic Sans MS", Font.BOLD, 22));
        lblTitulo2.setForeground(Color.decode("#C97B30"));
        panelInfo.add(lblTitulo2);

        JTextArea txtInfo2 = crearAreaTexto(
                "Animales domésticos o silvestres en cautividad que conviven principalmente "
                        + "en el hogar, siempre que puedan mantenerse en buenas condiciones de bienestar.\n\n"
                        + "• Mamíferos grandes y pequeños: perros, gatos, hámsteres, conejos y cobayos.\n"
                        + "• Aves: loros, canarios, periquitos y agapornis.\n"
                        + "• Acuáticos: peces de agua dulce o salada.\n"
                        + "• Reptiles: tortugas de agua o tierra e iguanas.",
                15, 190, 460, 160);
        panelInfo.add(txtInfo2);

        add(panelInfo);

        JPanel panelImagenes = new JPanel();
        panelImagenes.setBounds(570, 145, 190, 350);
        panelImagenes.setBackground(Color.WHITE);
        panelImagenes.setBorder(new LineBorder(Color.decode("#EF8D8D"), 2));
        panelImagenes.setLayout(null);

        JLabel lblGato = new JLabel();
        lblGato.setBounds(90,30, 100, 85);
        cargarImagen(lblGato, "/img/gato.png", 80, 80);
        panelImagenes.add(lblGato);

        JLabel lblErizo = new JLabel();
        lblErizo.setBounds(15, 125, 80, 80);
        cargarImagen(lblErizo, "/img/erizo.png", 80, 80);
        panelImagenes.add(lblErizo);

        JLabel lblUron = new JLabel();
        lblUron.setBounds(90, 235, 80, 80);
        cargarImagen(lblUron, "/img/uron.png", 80, 80);
        panelImagenes.add(lblUron);

        add(panelImagenes);

        setVisible(true);
    }

    private JButton crearBotonMenu(String texto) {

        JButton boton = new JButton(texto);

        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createEmptyBorder(2, 5, 2, 5));
        boton.setContentAreaFilled(false);
        boton.setForeground(Color.WHITE);
        boton.setFont(new Font("Arial", Font.BOLD, 12));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        boton.addMouseListener(new java.awt.event.MouseAdapter() {

            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                boton.setForeground(Color.decode("#acd1e4"));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                boton.setForeground(Color.WHITE);
                boton.setBorder(BorderFactory.createEmptyBorder(2, 5, 2, 5));
            }

            @Override
            public void mousePressed(java.awt.event.MouseEvent e) {
                boton.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1));
            }

            @Override
            public void mouseReleased(java.awt.event.MouseEvent e) {
                boton.setBorder(BorderFactory.createEmptyBorder(2, 5, 2, 5));
            }
        });

        return boton;
    }

    private JTextArea crearAreaTexto(String contenido, int x, int y, int w, int h) {

        JTextArea area = new JTextArea(contenido);

        area.setBounds(x, y, w, h);
        area.setFont(new Font("Arial", Font.PLAIN, 13));
        area.setForeground(Color.BLACK);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setEditable(false);
        area.setOpaque(false);

        return area;
    }

    private void cargarImagen(JLabel label, String ruta, int w, int h) {

        try {

            ImageIcon icono = new ImageIcon(getClass().getResource(ruta));

            Image img = icono.getImage().getScaledInstance(
                    w, h, Image.SCALE_SMOOTH);

            label.setIcon(new ImageIcon(img));

        } catch (Exception e) {

            System.out.println("No se encontró la imagen: " + ruta);
        }
    }
}