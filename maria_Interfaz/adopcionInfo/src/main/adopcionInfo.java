
package main;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.LineBorder;
public class adopcionInfo extends JFrame {
    


    public adopcionInfo() {
        setTitle("TIER - Adopciones");
        setSize(780, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel fondo = new JPanel();
        fondo.setBackground(new Color(250,245,242));
        fondo.setLayout(null);

        ImageIcon logo = new ImageIcon("src/img/logo.png");
        JLabel lblLogo = new JLabel(logo);
        lblLogo.setBounds(20, 10, 70, 70);
        fondo.add(lblLogo);

       

        JPanel menu = new JPanel();
        menu.setBackground(new Color(234,150,150));
        menu.setBounds(20, 85, 720, 40);
        menu.setLayout(new GridLayout(1,4));

        JButton inicio = new JButton("🏠 INICIO");
        JButton biblioteca = new JButton("🐾 BIBLIOTECA ANIMALES");
        JButton adopciones = new JButton("♡ ADOPCIONES");
        JButton mascota = new JButton("🐱 TU MASCOTA");

        JButton[] botones = {inicio,biblioteca,adopciones,mascota};

        for(JButton b : botones){
            b.setBackground(new Color(234,150,150));
            b.setForeground(Color.WHITE);
            b.setBorderPainted(false);
            b.setFocusPainted(false);
            menu.add(b);
        }

        fondo.add(menu);

        JPanel info = new JPanel();
        info.setBounds(60,150,460,220);
        info.setBackground(Color.WHITE);
        info.setBorder(new LineBorder(new Color(255,140,140),2,true));
        info.setLayout(null);

        JLabel q1 = new JLabel("que es la adopcion");
        q1.setFont(new Font("Comic Sans MS", Font.BOLD, 24));
        q1.setForeground(new Color(180,210,240));
        q1.setBounds(15,10,250,30);

        JTextArea txt1 = new JTextArea(
                "La adopción es un proceso legal y social que permite "
                + "a una persona asumir la responsabilidad de una mascota."
        );
        txt1.setLineWrap(true);
        txt1.setWrapStyleWord(true);
        txt1.setEditable(false);
        txt1.setBounds(15,50,420,60);

        JLabel q2 = new JLabel("que necesitas para adoptar");
        q2.setFont(new Font("Comic Sans MS", Font.BOLD, 24));
        q2.setForeground(new Color(220,140,40));
        q2.setBounds(15,120,350,30);

        JTextArea txt2 = new JTextArea(
                "Ser mayor de edad, presentar identificación, "
                + "comprobante de domicilio y firmar el contrato de adopción."
        );
        txt2.setLineWrap(true);
        txt2.setWrapStyleWord(true);
        txt2.setEditable(false);
        txt2.setBounds(15,160,420,45);

        info.add(q1);
        info.add(txt1);
        info.add(q2);
        info.add(txt2);

        fondo.add(info);

        // PANEL DERECHO
        JPanel pasos = new JPanel();
        pasos.setBounds(555,150,150,220);
        pasos.setBackground(Color.WHITE);
        pasos.setBorder(new LineBorder(new Color(255,140,140),2,true));
        pasos.setLayout(null);

        JLabel lblPasos = new JLabel("pasos");
        lblPasos.setFont(new Font("Comic Sans MS", Font.BOLD, 24));
        lblPasos.setForeground(new Color(180,210,240));
        lblPasos.setBounds(25,10,100,30);

        JTextArea lista = new JTextArea(
                "• Elegir mascota\n\n"
              + "• Completar solicitud\n\n"
              + "• Presentar documentos\n\n"
              + "• Entrevista\n\n"
              + "• Firma de adopción\n\n"
              + "• Recibir mascota"
        );

        lista.setEditable(false);
        lista.setBounds(10,50,130,150);

        pasos.add(lblPasos);
        pasos.add(lista);

        fondo.add(pasos);

        add(fondo);
    }

   
}
    
