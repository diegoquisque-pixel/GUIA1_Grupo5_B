
package main;
import java.awt.*;
import javax.swing.*;

public class mapa  extends JFrame{


    private JPanel panelPrincipal;

    public mapa() {
        initComponents();
    }

    private void initComponents() {

        setTitle("TIER");
        setSize(780, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        panelPrincipal = new JPanel();
        panelPrincipal.setLayout(null);
        panelPrincipal.setBackground(new Color(240, 235, 232));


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


        JPanel contenedor = new JPanel();
        contenedor.setLayout(null);
        contenedor.setBounds(10, 80, 730, 330);
        contenedor.setBackground(Color.WHITE);
        panelPrincipal.add(contenedor);


        JLabel lblAyuda = new JLabel(
                "<html><center>Centros de ayuda<br>para mascotas</center></html>");
        lblAyuda.setFont(new Font("Arial", Font.BOLD, 22));
        lblAyuda.setBounds(40, 10, 220, 60);
        contenedor.add(lblAyuda);

        JLabel lblInfo = new JLabel(
                "<html>Encuentra clínicas, farmacias y lugares<br>de adopción cerca de ti.</html>");
        lblInfo.setBounds(30, 70, 250, 40);
        contenedor.add(lblInfo);


        JButton btnClinicas = new JButton("  Clínicas veterinarias");
        btnClinicas.setBounds(25, 120, 230, 45);
        btnClinicas.setBackground(new Color(208, 225, 240));
        btnClinicas.setFocusPainted(false);
        btnClinicas.setIcon(new ImageIcon(
                getClass().getResource("/img/veterinaria.png")));
        contenedor.add(btnClinicas);


        JButton btnFarmacias = new JButton("  Farmacias veterinarias");
        btnFarmacias.setBounds(25, 175, 230, 45);
        btnFarmacias.setBackground(new Color(247, 231, 205));
        btnFarmacias.setFocusPainted(false);
        btnFarmacias.setIcon(new ImageIcon(
                getClass().getResource("/img/farmacia.png")));
        contenedor.add(btnFarmacias);


        JButton btnAdopcion = new JButton("  Centros de adopción");
        btnAdopcion.setBounds(25, 230, 230, 45);
        btnAdopcion.setBackground(new Color(241, 225, 225));
        btnAdopcion.setFocusPainted(false);
        btnAdopcion.setIcon(new ImageIcon(
                getClass().getResource("/img/adopcion.png")));
        contenedor.add(btnAdopcion);

        //---------------- UBICACION ----------------//

        JButton btnUbicacion = new JButton("  Tu ubicación");
        btnUbicacion.setBounds(25, 280, 230, 45);
        btnUbicacion.setBackground(new Color(248, 225, 225));
        btnUbicacion.setFocusPainted(false);
        btnUbicacion.setIcon(new ImageIcon(
                getClass().getResource("/img/ubicacion.png")));
        contenedor.add(btnUbicacion);


        JLabel lblMapa = new JLabel(
                new ImageIcon(getClass().getResource("/img/mapa.png")));
        lblMapa.setBounds(300, 10, 400, 300);
        contenedor.add(lblMapa);

        add(panelPrincipal);
    }

    public static void main(String[] args) {
    }
}
