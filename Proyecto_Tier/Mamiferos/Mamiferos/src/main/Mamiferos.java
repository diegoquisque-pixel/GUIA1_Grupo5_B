package main;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.net.URL;

public class Mamiferos extends JFrame {

    public JButton btnPerros, btnTigres, btnOsos, btnCaballos, btnGatos, btnMarsupiales;

    public Mamiferos() {
        setTitle("Mamiferos");
        setSize(800, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        getContentPane().setBackground(EstiloMamiferos.FONDO);

        JLabel lblLogo = new JLabel();
        lblLogo.setBounds(20, 15, 400, 90);

        try {
            URL url = getClass().getResource("/Imagenes/logo_TIER.png");
            if (url != null) {
                ImageIcon iconoOriginal = new ImageIcon(url);
                Image imgEscala = iconoOriginal.getImage().getScaledInstance(lblLogo.getWidth(), lblLogo.getHeight(), Image.SCALE_SMOOTH);
                lblLogo.setIcon(new ImageIcon(imgEscala));

            } else {
                System.out.println("No se encontro la imagen");
            }
        } catch (Exception e) {
            System.out.println("Error al cargar la imagen: " + e.getMessage());
        }
        add(lblLogo);

        btnPerros = crearBotonAnimal("PERROS", "Perro_Tier.png", 130, 120);
       
        btnTigres = crearBotonAnimal("TIGRES", "Tigre_Tier.png", 330, 120);
       
        btnOsos = crearBotonAnimal("OSOS", "Oso_Tier.png", 530, 120);
        
        btnCaballos = crearBotonAnimal("CABALLOS", "Caballo_Tier.png", 130, 310);
        
        btnGatos = crearBotonAnimal("GATOS", "Gato_Tier.png", 330, 310);
        
        btnMarsupiales = crearBotonAnimal("MARSUPIALES", "Koala_Tier.png", 530, 310);

        add(btnPerros);
        add(btnTigres);
        add(btnOsos);
        add(btnCaballos);
        add(btnGatos);
        add(btnMarsupiales);
    }
    
    public JButton crearBotonAnimal(String texto, String nombreImagen, int x, int y) {
        JButton boton = new JButton();
        
        
        boton.setBounds(x, y, 140, 140);
        boton.setContentAreaFilled(false);
        boton.setBorderPainted(false);
        boton.setFocusPainted(false);
        

        try {
            URL urlImg = getClass().getResource("/Imagenes/" + nombreImagen);
            if (urlImg != null) {
                ImageIcon cargador = new ImageIcon(urlImg);
                Image imgOriginal = cargador.getImage();
                
                ImageIcon iconoRedondo = new ImageIcon(recortarImagenCircular(imgOriginal));
                boton.setIcon(iconoRedondo);
                       
            } else {
                System.out.println("No se encontró la imagen:" + nombreImagen);
            }
        } catch (Exception e) {
            System.out.println("Error al procesar la imagen " + nombreImagen + ": " + e.getMessage());
        }

        JLabel lblTexto = new JLabel(texto, SwingConstants.CENTER);
        lblTexto.setBounds(x, y + 145, 140, 25);
        lblTexto.setFont(EstiloMamiferos.FUENTE_BOTONES);
        lblTexto.setForeground(EstiloMamiferos.TEXTO_PRINCIPAL);
        add(lblTexto);

        return boton;
    }
        
    private Image recortarImagenCircular(Image img){
    int diametro = 140;
    BufferedImage bi = new BufferedImage(diametro, diametro, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = bi.createGraphics();

        
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

      
        
        g2.setColor(EstiloMamiferos.BLANCO);
        g2.fillOval(5, 5, diametro - 10, diametro - 10);

        
        g2.setClip(new java.awt.geom.Ellipse2D.Float(5, 5, diametro - 10, diametro - 10));
        g2.drawImage(img, 5, 5, diametro - 10, diametro - 10, null);
        g2.setClip(null); 

        
        g2.setColor(EstiloMamiferos.BORDE_BOTON);
        g2.setStroke(new BasicStroke(5)); 
        g2.drawOval(5, 5, diametro - 10, diametro - 10);

        g2.dispose();
        return bi;
    }
    }
