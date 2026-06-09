
package main;
import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;


public class biblioteca extends JFrame {

    JPanel panelPrincipal;

    public biblioteca() {

        setTitle("Biblioteca Animales");
        setSize(1365, 768);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(null);

        panelPrincipal = new JPanel();
        panelPrincipal.setBounds(0, 0, 1365, 768);
        panelPrincipal.setBackground(new Color(245, 241, 238));
        panelPrincipal.setLayout(null);
        add(panelPrincipal);


ImageIcon logoOriginal =
        new ImageIcon("src/img/logo.png");

Image logoEscalado =
        logoOriginal.getImage().getScaledInstance(
                250,
                70,
                Image.SCALE_SMOOTH
        );

JLabel logo = new JLabel(new ImageIcon(logoEscalado));
logo.setBounds(10, 10, 250, 70);
panelPrincipal.add(logo);


        JPanel barra = new JPanel();
        barra.setBounds(20, 95, 1300, 50);
        barra.setBackground(new Color(223,145,145));
        barra.setLayout(null);
        panelPrincipal.add(barra);

        
        JLabel inicio = new JLabel("⌂ INICIO");
        inicio.setForeground(Color.WHITE);
        inicio.setFont(new Font("Comic Sans MS", Font.BOLD, 12));
        inicio.setBounds(15, 10, 100, 30);
        barra.add(inicio);

        JSeparator sep1 = new JSeparator(SwingConstants.VERTICAL);
        sep1.setBounds(135, 8, 10, 30);
        sep1.setForeground(Color.WHITE);
        barra.add(sep1);

        JLabel biblioteca = new JLabel("📖 BIBLIOTECA ANIMALES");
        biblioteca.setForeground(Color.WHITE);
        biblioteca.setFont(new Font("Comic Sans MS", Font.BOLD, 12));
        biblioteca.setBounds(155, 10, 220, 30);
        barra.add(biblioteca);

        JSeparator sep2 = new JSeparator(SwingConstants.VERTICAL);
        sep2.setBounds(390, 8, 10, 30);
        sep2.setForeground(Color.WHITE);
        barra.add(sep2);

        JLabel adopcion = new JLabel("♡ ADOPCIONES");
        adopcion.setForeground(Color.WHITE);
        adopcion.setFont(new Font("Comic Sans MS", Font.BOLD, 12));
        adopcion.setBounds(420, 10, 180, 30);
        barra.add(adopcion);

        JSeparator sep3 = new JSeparator(SwingConstants.VERTICAL);
        sep3.setBounds(600, 8, 10, 30);
        sep3.setForeground(Color.WHITE);
        barra.add(sep3);

        // Mascota
        JLabel mascota = new JLabel("🐰 TU MASCOTA");
        mascota.setForeground(Color.WHITE);
        mascota.setFont(new Font("Comic Sans MS", Font.BOLD, 12));
        mascota.setBounds(620, 10, 180, 30);
        barra.add(mascota);

 

        JPanel banner = new JPanel();
        banner.setBounds(60, 205, 1160, 210);
        banner.setLayout(null);
        banner.setBackground(new Color(244, 238, 223));
        banner.setBorder(new LineBorder(
                new Color(212,150,140),
                2,
                true
        ));

        panelPrincipal.add(banner);

        // Decoraciones suaves
        JPanel deco1 = new JPanel();
        deco1.setBounds(930, 0, 230, 210);
        deco1.setBackground(new Color(210,145,120));
        banner.add(deco1);

        JPanel deco2 = new JPanel();
        deco2.setBounds(770, 0, 170, 210);
        deco2.setBackground(new Color(176,209,204));
        banner.add(deco2);

        // Título
        JLabel titulo1 = new JLabel("BIBLIOTECA");
        titulo1.setFont(new Font("Comic Sans MS", Font.BOLD, 30));
        titulo1.setForeground(new Color(227,120,130));
        titulo1.setBounds(60, 40, 250, 40);
        banner.add(titulo1);

        JLabel titulo2 = new JLabel("ANIMALES");
        titulo2.setFont(new Font("Comic Sans MS", Font.BOLD, 30));
        titulo2.setForeground(new Color(150,190,230));
        titulo2.setBounds(290, 40, 220, 40);
        banner.add(titulo2);

        JLabel descripcion = new JLabel(
                "<html>Descubre, aprende y sorpréndete con la diversidad de<br>" +
                "especies que habitan en nuestro planeta.</html>"
        );

        descripcion.setFont(new Font("Comic Sans MS", Font.PLAIN, 18));
        descripcion.setBounds(80, 95, 500, 70);
        banner.add(descripcion);


        crearTarjeta("🐾", 60, 455,
                new Color(247, 205, 205));

        crearTarjeta("🦜", 250, 455,
                new Color(242, 224, 170));

        crearTarjeta("🐟", 440, 455,
                new Color(210, 230, 240));

        crearTarjeta("🦎", 630, 455,
                new Color(240, 210, 170));

        crearTarjeta("🐸", 820, 455,
                new Color(245, 238, 210));
    }


    public void crearTarjeta(String emoji,
                              int x,
                              int y,
                              Color color) {

        JPanel tarjeta = new JPanel();
        tarjeta.setBounds(x, y, 150, 180);
        tarjeta.setBackground(color);
        tarjeta.setLayout(null);
        tarjeta.setBorder(new LineBorder(
                new Color(230,230,230),
                1,
                true
        ));

        panelPrincipal.add(tarjeta);

        JLabel icono = new JLabel(
                emoji,
                SwingConstants.CENTER
        );

        icono.setFont(new Font(
                "Segoe UI Emoji",
                Font.PLAIN,
                60
        ));

        icono.setBounds(25, 45, 100, 80);
        tarjeta.add(icono);
    }

    public static void main(String[] args) {
    }
}
