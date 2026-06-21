
package main;
import java.awt.*;
import javax.swing.*;


public class personal extends JFrame {

    public personal() {
        initComponents();
    }

    private void initComponents() {

        setTitle("Bienvenida Equipo TIER");
        setSize(640, 390);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        JPanel fondo = new JPanel();
        fondo.setLayout(null);
        fondo.setBackground(new Color(245,239,235));

      

        ImageIcon iconLogo = new ImageIcon(
        getClass().getResource("/img/logo.png"));

Image imgLogo = iconLogo.getImage().getScaledInstance(
        130, 80, Image.SCALE_SMOOTH);

JLabel logo = new JLabel(new ImageIcon(imgLogo));

logo.setBounds(10, 5, 120, 50);

fondo.add(logo);

        

        JPanel menu = new JPanel();
        menu.setBackground(new Color(229,136,136));
        menu.setBounds(0, 65, 625, 28);
        menu.setLayout(null);

        String[] opciones = {
            "TU MASCOTA",
            "ADOPCIONES",
            "BIBLIOTECA ANIMALES",
            "REDES SOCIALES",
            "CONTACTOS",
            "POLÍTICAS Y PRIVACIDAD"
        };

        int x = 10;

        for (String texto : opciones) {

            JLabel lbl = new JLabel(texto);
            lbl.setForeground(Color.WHITE);
            lbl.setFont(new Font("Arial", Font.PLAIN, 12));

            lbl.setBounds(x, 5, 80, 20);
            menu.add(lbl);

            x += 95;
        }

        fondo.add(menu);

    

        JLabel titulo = new JLabel("BIENVENIDO AL EQUIPO");
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        titulo.setForeground(new Color(199,110,130));
        titulo.setBounds(35, 105, 360, 35);

        fondo.add(titulo);

        JLabel corazon = new JLabel("❤");
        corazon.setFont(new Font("Arial", Font.BOLD, 40));
        corazon.setForeground(Color.RED);
        corazon.setBounds(360, 95, 60, 50);

        fondo.add(corazon);

       

        JLabel imagenEquipo = new JLabel(
                new ImageIcon(getClass().getResource("/img/equipo.png")));

        imagenEquipo.setBounds(30, 145, 370, 180);

        fondo.add(imagenEquipo);


        JPanel mensaje = new JPanel();
        mensaje.setLayout(null);
        mensaje.setBackground(new Color(236,187,194));

        mensaje.setBounds(425, 105, 185, 240);

        JLabel bienvenida = new JLabel(
                "<html><center><b>¡Bienvenido/a al equipo TIER!</b></center></html>");

        bienvenida.setBounds(15, 10, 150, 40);
        bienvenida.setFont(new Font("Arial", Font.BOLD, 16));

        mensaje.add(bienvenida);

        JLabel texto = new JLabel(
                "<html><center>"
                + "Nos emociona mucho tenerte con nosotros.<br><br>"
                + "Tu talento y dedicación son fundamentales "
                + "para seguir cumpliendo nuestra misión "
                + "de cuidar a quienes no tienen voz.<br><br>"
                + "Sabemos que tu pasión por los animales "
                + "será un motor increíble para nuestro refugio."
                + "</center></html>");

        texto.setBounds(15, 55, 155, 165);
        texto.setFont(new Font("Arial", Font.BOLD, 12));

        mensaje.add(texto);

        fondo.add(mensaje);

        add(fondo);
    }
}

