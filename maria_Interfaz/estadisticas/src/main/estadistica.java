
package main;
import java.awt.*;
import javax.swing.*;

 

public class estadistica extends JFrame {

    public estadistica() {
        initComponents();
    }

    private void initComponents() {

        setTitle("Dashboard Administrador");
        setSize(700, 430);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel fondo = new JPanel();
        fondo.setLayout(null);
        fondo.setBackground(new Color(242, 236, 232));

       
        

        JPanel menu = new JPanel();
        menu.setLayout(null);
        menu.setBackground(new Color(226, 145, 145));
        menu.setBounds(0, 80, 165, 320);

        JLabel admin = new JLabel("ADMIN");
        admin.setForeground(Color.WHITE);
        admin.setBounds(15, 15, 100, 20);
        menu.add(admin);

        JButton btnInicio = new JButton("Inicio");
        btnInicio.setBounds(10, 40, 130, 25);
        menu.add(btnInicio);

        JButton btnPanel = new JButton("Panel de Control");
        btnPanel.setBounds(10, 75, 130, 25);
        menu.add(btnPanel);

        JButton btnAdop = new JButton("Adopciones");
        btnAdop.setBounds(10, 110, 130, 25);
        menu.add(btnAdop);

        JButton btnMascotas = new JButton("Mascotas");
        btnMascotas.setBounds(10, 145, 130, 25);
        menu.add(btnMascotas);

        JButton btnSolicitudes = new JButton("Solicitudes");
        btnSolicitudes.setBounds(10, 180, 130, 25);
        menu.add(btnSolicitudes);

        JSeparator linea = new JSeparator();
        linea.setBounds(10, 265, 140, 10);
        menu.add(linea);

        JButton btnCerrar = new JButton("Cerrar Sesión");
        btnCerrar.setBounds(10, 280, 140, 25);
        menu.add(btnCerrar);

        fondo.add(menu);


        JLabel estadisticas = new JLabel("Estadísticas");
        estadisticas.setFont(new Font("Arial", Font.BOLD, 20));
        estadisticas.setForeground(new Color(226,145,145));
        estadisticas.setBounds(210, 15, 150, 30);
        fondo.add(estadisticas);

        JLabel resumen = new JLabel("Resumen de la actividad y adopciones");
        resumen.setBounds(215, 45, 250, 20);
        fondo.add(resumen);


        JLabel usuario = new JLabel(
                new ImageIcon(getClass().getResource("/img/usuario.png")));
        usuario.setBounds(520, 10, 50, 50);
        fondo.add(usuario);

        JLabel adminTxt = new JLabel("Administrador");
        adminTxt.setBounds(575, 25, 100, 20);
        fondo.add(adminTxt);

      

        JPanel card1 = crearTarjeta(
                "Adopciones\nrealizadas",
                "120",
                "Este mes 12%");
        card1.setBounds(200, 80, 135, 130);

        JPanel card2 = crearTarjeta(
                "Solicitudes\nrecibidas",
                "35",
                "Este mes 8%");
        card2.setBounds(370, 80, 135, 130);

        JPanel card3 = crearTarjeta(
                "Mascotas\ndisponibles",
                "45",
                "En adopción 25%");
        card3.setBounds(540, 80, 135, 130);

        fondo.add(card1);
        fondo.add(card2);
        fondo.add(card3);



        JPanel grafica1 = new JPanel();
        grafica1.setLayout(null);
        grafica1.setBackground(Color.WHITE);
        grafica1.setBounds(205, 230, 200, 145);

        JLabel titulo1 = new JLabel("Adopciones por mes");
        titulo1.setFont(new Font("Arial", Font.BOLD, 14));
        titulo1.setBounds(15, 10, 180, 20);

        JLabel imgGrafica1 = new JLabel(
                new ImageIcon(getClass().getResource("/img/grafica_lineas.png")));
        imgGrafica1.setBounds(10, 10, 250, 70);

        grafica1.add(titulo1);
        grafica1.add(imgGrafica1);

        fondo.add(grafica1);

       

        JPanel grafica2 = new JPanel();
        grafica2.setLayout(null);
        grafica2.setBackground(Color.WHITE);
        grafica2.setBounds(445, 230, 200, 145);

        JLabel titulo2 = new JLabel("Adopciones por especie");
        titulo2.setFont(new Font("Arial", Font.BOLD, 14));
        titulo2.setBounds(10, 10, 180, 20);

        JLabel imgGrafica2 = new JLabel(
                new ImageIcon(getClass().getResource("/img/grafica_pastel.png")));
        imgGrafica2.setBounds(10, 30, 170, 100);

        grafica2.add(titulo2);
        grafica2.add(imgGrafica2);

        fondo.add(grafica2);

        add(fondo);
    }

    private JPanel crearTarjeta(String titulo,
                                String valor,
                                String descripcion) {

        JPanel card = new JPanel();
        card.setLayout(null);
        card.setBackground(Color.WHITE);

        JLabel lblTitulo = new JLabel(
                "<html><center>" + titulo + "</center></html>");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 14));
        lblTitulo.setBounds(15, 10, 110, 40);

        JLabel lblValor = new JLabel(valor, SwingConstants.CENTER);
        lblValor.setFont(new Font("Arial", Font.BOLD, 24));
        lblValor.setForeground(new Color(230,145,145));
        lblValor.setBounds(15, 55, 100, 30);

        JLabel lblDesc = new JLabel(descripcion);
        lblDesc.setFont(new Font("Arial", Font.PLAIN, 10));
        lblDesc.setBounds(20, 100, 100, 15);

        card.add(lblTitulo);
        card.add(lblValor);
        card.add(lblDesc);

        return card;
    }

    public static void main(String[] args) {
     
}
}
