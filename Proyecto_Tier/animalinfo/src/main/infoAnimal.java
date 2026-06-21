
package main;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.LineBorder;
    

public class infoAnimal extends JFrame {

    public infoAnimal() {
        initComponents();
    }

    private void initComponents() {

        setTitle("Biblioteca de Animales");
        setSize(740, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel fondo = new JPanel();
        fondo.setLayout(null);
        fondo.setBackground(new Color(245, 239, 235));

        

        JLabel logo = new JLabel();

        try {
            logo.setIcon(new ImageIcon(
                    getClass().getResource("/img/logo.png")));
            
            
        } catch (Exception e) {
            logo.setText("LOGO");
        }

        logo.setBounds(10, 2, 310, 70);
        fondo.add(logo);


        JPanel menu = new JPanel();
        menu.setLayout(null);
        menu.setBackground(new Color(227, 136, 136));
        menu.setBounds(0, 75, 740, 35);

        JButton btnMascota = new JButton("Tu mascota");
        btnMascota.setBounds(40, 5, 110, 25);

        JButton btnAdopciones = new JButton("Adopciones");
        btnAdopciones.setBounds(165, 5, 120, 25);

        JButton btnBiblioteca = new JButton("Biblioteca de animales");
        btnBiblioteca.setBounds(280, 5, 170, 25);

        JButton btnRedes = new JButton("Redes Sociales");
        btnRedes.setBounds(460, 5, 130, 25);

        JButton btnContactos = new JButton("Contactos");
        btnContactos.setBounds(570, 5, 110, 25);

        JButton[] botonesMenu = {
            btnMascota,
            btnAdopciones,
            btnBiblioteca,
            btnRedes,
            btnContactos
        };

        for (JButton b : botonesMenu) {
            b.setBorderPainted(false);
            b.setFocusPainted(false);
            b.setContentAreaFilled(true);
            b.setForeground(Color.black);
            menu.add(b);
            
           b.setBackground(new Color(227, 136, 136));
            b.setCursor(new Cursor(Cursor.HAND_CURSOR));
            
            
            
            
        }

        fondo.add(menu);


        JLabel animal = new JLabel();

        try {
            animal.setIcon(new ImageIcon(
                    getClass().getResource("/img/loro.png")));
        } catch (Exception e) {
            animal.setText("Imagen Animal");
        }

        animal.setBounds(20, 145, 220, 220);
        animal.setBorder(new LineBorder(
                new Color(150, 80, 120), 3, true));

        fondo.add(animal);



        JButton btnInformacion = new JButton("INFORMACIÓN");
        btnInformacion.setBounds(260, 120, 450, 85);
        btnInformacion.setFont(new Font("Arial", Font.BOLD, 20));
        btnInformacion.setBackground(new Color(233, 190, 200));
        btnInformacion.setFocusPainted(false);

        try {
            btnInformacion.setIcon(
                    new ImageIcon(
                            getClass().getResource("/img/libro.png")));
        } catch (Exception e) {
        }

        fondo.add(btnInformacion);

   

        JButton btnHabitat = new JButton("HÁBITAT");
        btnHabitat.setBounds(260, 215, 450, 85);
        btnHabitat.setFont(new Font("Arial", Font.BOLD, 20));
        btnHabitat.setBackground(new Color(233, 190, 200));
        btnHabitat.setFocusPainted(false);

        try {
            btnHabitat.setIcon(
                    new ImageIcon(
                            getClass().getResource("/img/jaula.png")));
        } catch (Exception e) {
        }

        fondo.add(btnHabitat);



        JButton btnConsejos = new JButton("CONSEJOS");
        btnConsejos.setBounds(260, 310, 450, 85);
        btnConsejos.setFont(new Font("Arial", Font.BOLD, 20));
        btnConsejos.setBackground(new Color(233, 190, 200));
        btnConsejos.setFocusPainted(false);

        try {
            btnConsejos.setIcon(
                    new ImageIcon(
                            getClass().getResource("/img/corazon.png")));
        } catch (Exception e) {
        }

        fondo.add(btnConsejos);

        add(fondo);
    }
}