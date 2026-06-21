
package main;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class Inicio extends JFrame {

    public Inicio() {
        setTitle("TIER");
        setSize(950, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(null);

        JPanel menu = new JPanel();
        menu.setLayout(null);
        menu.setBackground(new Color(223,145,145));
        menu.setBounds(0,0,230,550);
        add(menu);

        JLabel logo = new JLabel();
        logo.setBounds(10,10,210,65);
        try{
            ImageIcon img = new ImageIcon(getClass().getResource("/img/logo.png"));
            Image imagen = img.getImage().getScaledInstance(200,70,Image.SCALE_SMOOTH);
            logo.setIcon(new ImageIcon(imagen));
        }catch(Exception e){
            logo.setText("TIER");
        }

        menu.add(logo);

        JButton btnInicio = new JButton("🏠  Inicio");
        btnInicio.setBounds(15,110,190,42);
        btnInicio.setBackground(new Color(245,205,205));
        btnInicio.setForeground(Color.WHITE);
        btnInicio.setFont(new Font("Segoe Print", Font.BOLD, 15));
        btnInicio.setFocusPainted(false);
        btnInicio.setBorder(BorderFactory.createLineBorder(
        new Color(220,140,140),2,true));
       
        menu.add(btnInicio);
       

        JButton btnBiblioteca = new JButton("Biblioteca de animales");
        btnBiblioteca.setBounds(15,170,190,40);
        btnBiblioteca.setBackground(new Color(245,205,205));
        btnBiblioteca.setForeground(Color.WHITE);
        btnBiblioteca.setFont(new Font("Segoe Print", Font.BOLD, 15));
        btnInicio.setFocusPainted(false);
        btnBiblioteca.setBorder(BorderFactory.createLineBorder(
        new Color(220,140,140),2,true));
        menu.add(btnBiblioteca);
        

        JButton btnAdopciones = new JButton("Adopciones");
        btnAdopciones.setBounds(15,220,190,40);
         btnAdopciones.setBackground(new Color(245,205,205));
        btnAdopciones.setForeground(Color.WHITE);
        btnAdopciones.setFont(new Font("Segoe Print", Font.BOLD, 15));
        btnAdopciones.setFocusPainted(false);
        btnAdopciones.setBorder(BorderFactory.createLineBorder(
        new Color(220,140,140),2,true));
        menu.add(btnAdopciones);


        JButton btnMascota = new JButton("Tu mascota");
        btnMascota.setBounds(15,270,190,40);
        btnMascota.setBackground(new Color(245,205,205));
        btnMascota.setForeground(Color.WHITE);
        btnMascota.setFont(new Font("Segoe Print", Font.BOLD, 15));
        btnMascota.setFocusPainted(false);
        btnMascota.setBorder(BorderFactory.createLineBorder(
        new Color(220,140,140),2,true));
        menu.add(btnMascota);
       


        JButton btnContacto = new JButton("Contacto");
        btnContacto.setBounds(15,320,190,40);
        btnContacto.setBackground(new Color(245,205,205));
        btnContacto.setForeground(Color.WHITE);
        btnContacto.setFont(new Font("Segoe Print", Font.BOLD, 15));
        btnContacto.setFocusPainted(false);
        btnContacto.setBorder(BorderFactory.createLineBorder(
        new Color(220,140,140),2,true));
        menu.add(btnContacto);
        

        JButton btnCerrar = new JButton("Cerrar sesión");
        btnCerrar.setBounds(15,460,190,40);
        btnCerrar.setBackground(new Color(245,205,205));
        btnCerrar.setForeground(Color.WHITE);
        btnCerrar.setFont(new Font("Segoe Print", Font.BOLD, 15));
        btnCerrar.setFocusPainted(false);
        btnCerrar.setBorder(BorderFactory.createLineBorder(
        new Color(220,140,140),2,true));
        menu.add(btnCerrar);
        

        JPanel principal = new JPanel();
        principal.setLayout(null);
        principal.setBackground(Color.WHITE);
        principal.setBounds(230,0,720,550);
        add(principal);

        JLabel titulo = new JLabel("¡Bienvenida!");
        
        titulo.setFont(new Font("Segoe Print", Font.BOLD, 40));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        
        titulo.setForeground(new Color(232,145,145));
        titulo.setBounds(20,10,390,50);
        principal.add(titulo);

        JLabel texto = new JLabel(
        "<html><center>Gracias por ser parte de TIER, juntos<br>"
        + "hacemos el mundo un lugar mejor<br>"
        + "para los animales.</center></html>");

        texto.setFont(new Font("Segoe Print", Font.PLAIN, 12));
        texto.setHorizontalAlignment(SwingConstants.CENTER);
        texto.setBounds(120,55,250,80);
        principal.add(texto);

        // IMAGEN PRINCIPAL
        JLabel mascotas = new JLabel();
        mascotas.setBounds(470,0,220,150);
        try{
            ImageIcon img = new ImageIcon(getClass().getResource("/img/mascotas.png"));
            Image imagen = img.getImage().getScaledInstance(180,160,Image.SCALE_SMOOTH);
            mascotas.setIcon(new ImageIcon(imagen));
        }catch(Exception e){
            mascotas.setText("Mascotas");
        }

        principal.add(mascotas);

        JPanel card1 = new JPanel();
        card1.setLayout(null);
        card1.setBorder(new LineBorder(Color.LIGHT_GRAY));
        card1.setBounds(70,180,150,190);
        card1.setBackground(new Color(252,250,250));
        card1.setOpaque(true);
        
        card1.setBorder(BorderFactory.createLineBorder(
                new Color(234,143,143),2));

        JLabel libro = new JLabel();
       
        libro.setBounds(50,10,50,50);


        try{
            ImageIcon img = new ImageIcon(getClass().getResource("/img/libro.png"));
            Image imagen = img.getImage().getScaledInstance(50,50,Image.SCALE_SMOOTH);
            libro.setIcon(new ImageIcon(imagen));
        }catch(Exception e){}

        card1.add(libro);

        JLabel l1 = new JLabel("Biblioteca");
        l1.setBounds(45,70,100,20);
        card1.add(l1);
        l1.setText("Biblioteca de");
l1.setFont(new Font("Segoe Print", Font.BOLD, 15));
l1.setBounds(18,70,120,20);

JLabel l1b = new JLabel("animales");
l1b.setFont(new Font("Segoe Print", Font.BOLD, 15));
l1b.setBounds(35,90,90,20);
card1.add(l1b);

        JLabel l2 = new JLabel(
            "<html><center>Descubre y aprende<br>sobre diferentes<br>especies.</center></html>");
        l2.setBounds(10,100,150,70);
        card1.add(l2);
        
        l2.setText(
        "<html><center>Descubre y aprende<br>"
        + "sobre la diversidad de<br>"
        + "especies que habitan<br>"
        + "nuestro planeta.</center></html>");
        l2.setFont(new Font("Segoe Print", Font.PLAIN, 11));
        l2.setBounds(5,115,200,100);

        principal.add(card1);

        // TARJETA 2
        JPanel card2 = new JPanel();
        card2.setLayout(null);
        card2.setBorder(new LineBorder(Color.LIGHT_GRAY));
        card2.setBounds(270,180,150,190);
        card2.setBackground(new Color(252,250,250));
        card2.setOpaque(true);
        card2.setBorder(BorderFactory.createLineBorder(
                new Color(234,143,143),2));

        JLabel corazon = new JLabel();
        corazon.setBounds(50,10,50,50);

        try{
            ImageIcon img = new ImageIcon(getClass().getResource("/img/corazon.png"));
            Image imagen = img.getImage().getScaledInstance(50,50,Image.SCALE_SMOOTH);
            corazon.setIcon(new ImageIcon(imagen));
        }catch(Exception e){}

        card2.add(corazon);

        JLabel a1 = new JLabel("Adopciones");
        a1.setBounds(45,70,100,20);
        a1.setFont(new Font("Segoe Print", Font.BOLD, 15));

        card2.add(a1);

        JLabel a2 = new JLabel(
            "<html><center>Encuentra un nuevo<br>amigo y cambia su<br>vida para siempre.</center></html>");
        a2.setBounds(10,100,150,70);
        card2.add(a2);
        a2.setText(
        "<html><center>Encuentra a tu nuevo<br>"
        + "mejor amigo y cambia<br>"
        + "su vida para siempre.</center></html>");

        a2.setFont(new Font("Segoe Print", Font.PLAIN, 11));

        principal.add(card2);

        // TARJETA 3
        JPanel card3 = new JPanel();
        card3.setLayout(null);
        card3.setBorder(new LineBorder(Color.LIGHT_GRAY));
        card3.setBounds(470,180,150,190);
        card3.setBackground(new Color(252,250,250));
        card3.setOpaque(true);
        card3.setBorder(BorderFactory.createLineBorder(
                new Color(234,143,143),2));


        JLabel mascota = new JLabel();
        mascota.setBounds(50,10,50,50);
        try{
            ImageIcon img = new ImageIcon(getClass().getResource("/img/mascota.png"));
            Image imagen = img.getImage().getScaledInstance(50,50,Image.SCALE_SMOOTH);
            mascota.setIcon(new ImageIcon(imagen));
        }catch(Exception e){}

        card3.add(mascota);

        JLabel m1 = new JLabel("Tu mascota");
        m1.setBounds(45,70,100,20);
        m1.setFont(new Font("Segoe Print", Font.BOLD, 15));

        card3.add(m1);

        JLabel m2 = new JLabel(
            "<html><center>Gestiona información,<br>salud y recuerdos de<br>tu mascota.</center></html>");
        m2.setBounds(10,100,150,70);
        card3.add(m2);
        m2.setText(
        "<html><center>Gestiona la información,<br>"
        + "salud y recuerdos de tu<br>"
        + "compañero peludo.</center></html>");

        m2.setFont(new Font("Segoe Print", Font.PLAIN, 11));

        principal.add(card3);

        // EVENTO CERRAR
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

}