
package aves;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;


public class Aves extends JFrame {
    
    private final Color Crema = new Color(251, 243, 237);
    private final Color rosa = new Color(224,130, 122);
    private final Color borde = new Color(173,216, 230);
    private final Color texto= new Color(40,28, 25);
    
    public Aves(){
        setTitle("TIER- CATALOGO DE AVES");
        setSize(1150, 680);
        setMinimumSize(new Dimension(950, 600));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        JPanel headerCompleto = new JPanel(new BorderLayout());
        headerCompleto.setBackground(Color.white);
        
        JPanel infoLogo = new JPanel(new GridLayout(2,1));
        infoLogo.setOpaque(false);
        infoLogo.setBorder(new EmptyBorder(12, 25, 12, 25));
        
        JLabel logo = new JLabel("T I E R ♡");
        logo.setFont(new Font("Comforta", Font.BOLD, 28));
        logo.setForeground(rosa);
        
        JLabel slogan = new JLabel("El corazon que late por los que no hablan");
        slogan.setFont(new Font("Hey comic", Font.ITALIC, 13));
        slogan.setForeground(Color.GRAY);
        
        infoLogo.add(logo);
        infoLogo.add(slogan);
        headerCompleto.add(infoLogo, BorderLayout.WEST);
        
        JPanel menuBarra = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 8));
        menuBarra.setBackground(rosa);
        menuBarra.setBorder(new EmptyBorder(5, 20, 5, 20));
        
        String[] opciones = {"Tu mascota", "Adopciones", "Biblioteca de animales", "Redes Sociales", "Contactos", "Politicas y privacidad"};
        for (String op : opciones) {
        JButton boton = new JButton(op);
        boton.setFont(new Font("Arial", Font.BOLD, 12));
        boton.setForeground(Color.white);
        boton.setFocusPainted(false);
        boton.setContentAreaFilled(false);
        
        if(op.equals ("Tu mascota")) {
            boton.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Color.WHITE, 1, true),
                    BorderFactory.createEmptyBorder(5, 12, 5, 12)
            ));
            
          }else{
              boton.setBorder(BorderFactory.createEmptyBorder(5, 12, 5, 12));
          }          
           menuBarra.add(boton);
          } 
           headerCompleto.add(menuBarra, BorderLayout.SOUTH);
           add(headerCompleto, BorderLayout.NORTH);

        
            JPanel panelContenido = new JPanel(new FlowLayout(FlowLayout.CENTER,35, 40 ));
            panelContenido.setBackground(Crema);
            panelContenido.setBorder(new EmptyBorder(30, 20, 30, 20));
        
            String[] listaAves = {
              "Amazona auropalliata", 
              "Ara ararauna", 
              "Canario silvestre", 
              "Ara ambiguus", 
              "Rhytipterna holerythra", 
              "Trochilidae"
             };
            
            for (String nombre : listaAves) {
                JPanel ficha = new JPanel(new BorderLayout(0, 10));
                ficha.setOpaque(false);
                
                JPanel circuloImg = new JPanel(){
                @Override
                protected void paintComponent(Graphics g) {   
                    super.paintComponent(g);
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    
                    
                    int d = Math.min(getWidth(), getHeight()) - 10;
                    int x = (getWidth() - d) / 2;
                    int y = (getHeight() - d) / 2;
                     
                    
                    g2.setStroke(new BasicStroke(6));
                    g2.setColor(borde);
                    g2.drawOval(x, y, d, d);
                    
           
                    g2.dispose();
                    
                    
                }
                
              }; 
                
                
                  circuloImg.setOpaque(false);
                  circuloImg.setPreferredSize(new Dimension(160, 160));
                  circuloImg.setLayout(new GridBagLayout());
                  
                   JLabel lblFoto = new JLabel();
                   
                 try {
                String nombreArchivo = nombre.replace(" ", "") + ".png"; 
                String rutaCarpeta = System.getProperty("user.dir") + "/src/Imagenes/" + nombreArchivo;
                
                ImageIcon iconoOriginal = new ImageIcon(rutaCarpeta);
                
                if (iconoOriginal.getImageLoadStatus() == java.awt.MediaTracker.COMPLETE) {
                    int diametroEfectivo = 144; // El tamaño de la foto dentro del anillo
                    
                    // Creamos el lienzo circular transparente para la máscara
                    BufferedImage mascaraRedonda = new BufferedImage(diametroEfectivo, diametroEfectivo, BufferedImage.TYPE_INT_ARGB);
                    Graphics2D g2d = mascaraRedonda.createGraphics();
                    
                    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2d.fillOval(0, 0, diametroEfectivo, diametroEfectivo);
                    
                    // Truco para obligar a la imagen a recortarse en el circulo anterior
                    g2d.setComposite(java.awt.AlphaComposite.SrcIn);
                    g2d.drawImage(iconoOriginal.getImage(), 0, 0, diametroEfectivo, diametroEfectivo, null);
                    g2d.dispose();
                    
                    lblFoto.setIcon(new ImageIcon(mascaraRedonda));
                } else {
                    // Si el archivo no carga, se muestra el indicador blanco por defecto
                    lblFoto.setOpaque(true);
                    lblFoto.setBackground(Color.WHITE);
                    lblFoto.setPreferredSize(new Dimension(144, 144));
                }
            } catch (Exception e) {
                lblFoto.setIcon(null);
            }
            
            circuloImg.add(lblFoto);
            
                   JLabel lblNombre = new JLabel("<html><center>" + nombre + "</center></html>", SwingConstants.CENTER);
                   lblNombre.setFont(new Font("Hey comic", Font.BOLD, 13));
                   lblNombre.setForeground(texto);
                   lblNombre.setPreferredSize(new Dimension(160, 35));
                   
                   ficha.add(circuloImg, BorderLayout.CENTER);
                   ficha.add(lblNombre, BorderLayout.SOUTH);
                   panelContenido.add(ficha);
                   
            }
                   JScrollPane scroll = new JScrollPane(panelContenido);
                   scroll.setBorder(null);
                   add(scroll, BorderLayout.CENTER);
                   
             }
     
             public static void main(String[]args){
                 Aves prueba = new Aves();
                 prueba.setVisible(true);
             }
                   
}        

                   
                   
                  

                  
                  
                
              
 
    
        
        
        
        
        
        
        
        
                
        
    



  
 