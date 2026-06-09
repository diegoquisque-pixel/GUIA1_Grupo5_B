
package main;import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class Inicio extends JFrame {
    public Inicio() {

    setTitle("TIER");
    setSize(1200, 700);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null);
    setLayout(null);
    getContentPane().setBackground(new Color(245, 255, 245));

   
    try {

        ImageIcon logoOriginal =
                new ImageIcon(getClass().getResource("/img/logo.png"));

        Image logoEscalado =
                logoOriginal.getImage().getScaledInstance(
                        280,
                        90,
                        Image.SCALE_SMOOTH);

        JLabel logo = new JLabel(new ImageIcon(logoEscalado));
        logo.setBounds(10, 10, 300, 100);
        add(logo);

    } catch (Exception e) {

        JLabel logoTexto = new JLabel("TIER");
        logoTexto.setFont(new Font("Arial", Font.BOLD, 40));
        logoTexto.setForeground(new Color(230,130,145));
        logoTexto.setBounds(20,20,200,60);
        add(logoTexto);
    }

    JPanel menu = new JPanel();
    menu.setLayout(null);
    menu.setBounds(20, 140, 340, 480);
    menu.setBackground(new Color(220,145,145));
    menu.setBorder(new LineBorder(new Color(220,145,145),1,true));
    add(menu);

    JButton btnInicio = crearBotonInicio("⌂   Inicio");
    btnInicio.setBounds(15,15,300,50);
    menu.add(btnInicio);

    JButton btnBiblioteca =
            crearBotonMenu("📖 Biblioteca de animales");
    btnBiblioteca.setBounds(15,90,300,50);
    menu.add(btnBiblioteca);

    JButton btnAdopciones =
            crearBotonMenu("Adopciones");
    btnAdopciones.setBounds(15,150,300,50);
    menu.add(btnAdopciones);

    JButton btnMascota =
            crearBotonMenu("⚥ Tu mascota");
    btnMascota.setBounds(15,210,300,50);
    menu.add(btnMascota);

    JButton btnContacto =
            crearBotonMenu("☎ Contacto");
    btnContacto.setBounds(15,270,300,50);
    menu.add(btnContacto);

    JButton btnCerrar =
            crearBotonMenu("➜ Cerrar sesión");
    btnCerrar.setBounds(15,330,300,50);
    menu.add(btnCerrar);

    
    JPanel inicio = crearPanelInicio();
    inicio.setBounds(390,20,780,620);
    add(inicio);

  
    btnInicio.addActionListener(e -> {
        // ACA SE MANDA A LLAMAR DIEGO
    });

    btnBiblioteca.addActionListener(e -> {
        // ACA SE MANDA A LLAMAR DIEGO
   
    });

    btnAdopciones.addActionListener(e -> {
        // ACA SE MANDA A LLAMAR DIEGO

    });

    btnMascota.addActionListener(e -> {

          // ACA SE MANDA A LLAMAR DIEGO

    });

    btnContacto.addActionListener(e -> {

          // ACA SE MANDA A LLAMAR DIEGO

    });

    btnCerrar.addActionListener(e -> {

        int op = JOptionPane.showConfirmDialog(
                this,
                "¿Desea cerrar sesión?",
                "Cerrar sesión",
                JOptionPane.YES_NO_OPTION);

        if(op == JOptionPane.YES_OPTION){
            dispose();
        }
    });
}


private JPanel crearPanelInicio(){

    JPanel panel = new JPanel(null);
    panel.setBackground(new Color(245,245,245));

    JLabel bienvenida = new JLabel("¡Bienvenido!");
    bienvenida.setFont(
            new Font("Comic Sans MS", Font.BOLD, 42));

    bienvenida.setForeground(
            new Color(230,130,145));

    bienvenida.setBounds(180,10,350,60);
    panel.add(bienvenida);

    JLabel mensaje = new JLabel(
            "<html><center>" +
            "Gracias por ser parte de TIER, juntos<br>" +
            "hacemos el mundo un lugar mejor<br>" +
            "para los animales." +
            "</center></html>");

    mensaje.setFont(
            new Font("Comic Sans MS", Font.PLAIN, 20));

    mensaje.setBounds(170,70,350,100);
    panel.add(mensaje);

    JLabel animales = new JLabel("🐱 🐶");
    animales.setFont(
            new Font("Segoe UI Emoji", Font.PLAIN, 90));

    animales.setBounds(560,10,400,120);
    panel.add(animales);

    panel.add(crearTarjeta(
            "Biblioteca de animales",
            "Descubre y aprende sobre la diversidad de especies que habitan nuestro planeta.",
            "📖",
            new Color(235,190,190),
            60,
            180));

    panel.add(crearTarjeta(
            "Adopciones",
            "Encuentra a tu nuevo mejor amigo y cambia su vida para siempre.",
            "❤",
            new Color(210,225,240),
            300,
            180));

    panel.add(crearTarjeta(
            "Tu mascota",
            "Gestiona la información, salud y recuerdos de tu compañero peludo.",
            "🐾",
            new Color(205,170,120),
            540,
            180));

    return panel;
}


private JPanel crearTarjeta(
        String titulo,
        String descripcion,
        String icono,
        Color color,
        int x,
        int y){

    JPanel tarjeta = new JPanel(null);

    tarjeta.setBounds(x,y,190,220);
    tarjeta.setBackground(new Color(248,246,242));

    tarjeta.setBorder(
            new LineBorder(
                    new Color(225,145,145),
                    2,
                    true));

    JLabel lblIcono =
            new JLabel(icono,SwingConstants.CENTER);

    lblIcono.setOpaque(true);
    lblIcono.setBackground(color);

    lblIcono.setFont(
            new Font("Segoe UI Emoji",
                    Font.PLAIN,
                    35));

    lblIcono.setBounds(60,10,70,70);
    tarjeta.add(lblIcono);

    JLabel lblTitulo = new JLabel(
            "<html><center>"+titulo+"</center></html>");

    lblTitulo.setFont(
            new Font("Comic Sans MS",
                    Font.BOLD,
                    18));

    lblTitulo.setBounds(15,90,160,60);
    tarjeta.add(lblTitulo);

    JLabel lblDesc = new JLabel(
            "<html><center>"+descripcion+"</center></html>");

    lblDesc.setFont(
            new Font("Comic Sans MS",
                    Font.PLAIN,
                    14));

    lblDesc.setBounds(15,140,160,70);
    tarjeta.add(lblDesc);

    return tarjeta;
}

private JButton crearBotonInicio(String texto){

    JButton btn = new JButton(texto);

    btn.setFont(
            new Font("Comic Sans MS",
                    Font.PLAIN,
                    20));

    btn.setBackground(
            new Color(240,221,160));

    btn.setForeground(Color.BLACK);

    btn.setFocusPainted(false);
    btn.setBorderPainted(false);

    btn.setHorizontalAlignment(
            SwingConstants.LEFT);

    return btn;
}


private JButton crearBotonMenu(String texto){

    JButton btn = new JButton(texto);

    btn.setFont(
            new Font("Comic Sans MS",
                    Font.PLAIN,
                    20));

    btn.setForeground(Color.WHITE);

    btn.setContentAreaFilled(false);
    btn.setBorderPainted(false);
    btn.setFocusPainted(false);

    btn.setHorizontalAlignment(
            SwingConstants.LEFT);

    return btn;
}

}



