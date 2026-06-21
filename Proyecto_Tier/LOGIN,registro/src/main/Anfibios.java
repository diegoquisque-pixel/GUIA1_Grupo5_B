package main;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Interfaz de anfibios con el mismo estilo que Marinos.
 * No usa imagenes circulares ni tarjetas redondas.
 */
public class Anfibios extends JFrame {
    private UsuarioSesion usuario;
    private JPanel fondo;

    public Anfibios(UsuarioSesion usuario) {
        this.usuario = usuario;
        configurarVentana();
        crearComponentes();
    }

    private void configurarVentana() {
        setTitle("TIER - Anfibios");
        setSize(800, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    private void crearComponentes() {
        fondo = new JPanel();
        Estilos.aplicarFondo(fondo);
        setContentPane(fondo);

        JLabel lblLogo = new JLabel(ImagenUtil.cargar("/imagenes/logo_TIER.png", 400, 90));
        lblLogo.setBounds(20, 15, 400, 90);
        fondo.add(lblLogo);

        JLabel titulo = new JLabel("Anfibios", SwingConstants.RIGHT);
        titulo.setFont(Estilos.letraNegrita(25));
        titulo.setForeground(Estilos.TEXTO);
        titulo.setBounds(430, 35, 320, 40);
        fondo.add(titulo);

        crearBotonAnimal("SALAMANDRA", "salamandra.png", 130, 120, "Salamandra");
        crearBotonAnimal("AJOLOTE", "ajolote.png", 330, 90, "Ajolote");
        crearBotonAnimal("SAPO", "sapo.png", 530, 120, "Sapo");
        crearBotonAnimal("TRITON", "triton.png", 210, 310, "Triton");
        crearBotonAnimal("OLM", "olm.png", 410, 310, "Olm");

        JButton volver = new JButton("Volver");
        volver.setBounds(20, 455, 120, 35);
        Estilos.aplicarBotonPeligro(volver);
        fondo.add(volver);
        volver.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) {
                new MenuPrincipal(usuario).setVisible(true);
                dispose();
            }
        });
    }

    private void crearBotonAnimal(String texto, String nombreImagen, int x, int y, final String especie) {
        JButton boton = new JButton();
        boton.setBounds(x, y, 140, 140);
        boton.setBackground(Estilos.BLANCO);
        boton.setBorder(BorderFactory.createLineBorder(Estilos.BORDE, 4, false));
        boton.setFocusPainted(false);
        try {
            URL urlImg = getClass().getResource("/imagenes/" + nombreImagen);
            if (urlImg != null) {
                ImageIcon iconoOriginal = new ImageIcon(urlImg);
                Image imgEscalada = iconoOriginal.getImage().getScaledInstance(110, 110, Image.SCALE_SMOOTH);
                boton.setIcon(new ImageIcon(imgEscalada));
            }
        } catch (Exception e) {
            System.out.println("Error imagen: " + e.getMessage());
        }
        fondo.add(boton);

        JLabel lblTexto = new JLabel(texto, SwingConstants.CENTER);
        lblTexto.setBounds(x - 10, y + 145, 160, 25);
        lblTexto.setFont(Estilos.letraNegrita(13));
        lblTexto.setForeground(Estilos.TEXTO);
        fondo.add(lblTexto);

        boton.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) {
                new HistorialDAO().registrar(usuario.getIdUsuario(), "VER_CATALOGO", "Reviso informacion de anfibio: " + especie);
                JOptionPane.showMessageDialog(Anfibios.this, "Seleccionaste: " + especie + "\nLa accion quedo guardada en historial_accion.");
            }
        });
    }
}
