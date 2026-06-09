
package main;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class Mamiferos  extends JFrame {
    public JButton btnPerros, btnTigres,btnOsos, btnCaballos, btnGatos, btnMarsupiales;
    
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
                if (url != null){
                    ImageIcon iconoOriginal = new ImageIcon(url);
                    Image imgEscala = iconoOriginal.getImage().getScaledInstance(lblLogo.getWidth(), lblLogo.getHeight(), Image.SCALE_SMOOTH);
                    lblLogo.setIcon(new ImageIcon(imgEscala));               
                
        }else{
                System.out.println("No se encontro la imagen");
                }
    } catch (Exception e){
            System.out.println("Error al cargar la imagen: "+ e.getMessage());
    } 
        add(lblLogo);
        
     btnPerros = crearBotonAnimal("Perros", 130, 120);
        btnTigres = crearBotonAnimal("Tigres", 330, 120);
        btnOsos = crearBotonAnimal("Osos", 530, 120);
        btnCaballos = crearBotonAnimal("Caballos", 130, 310);
        btnGatos = crearBotonAnimal("Gatos", 330, 310);
        btnMarsupiales = crearBotonAnimal("Marsupiales", 530, 310);

        
        add(btnPerros); add(btnTigres); add(btnOsos);
        add(btnCaballos); add(btnGatos); add(btnMarsupiales);
    }

    public JButton crearBotonAnimal(String texto, int x, int y) {
        JButton boton = new JButton();
        boton.setBounds(x, y, 140, 140);
        boton.setBackground(EstiloMamiferos.BLANCO);
        boton.setBorder(BorderFactory.createLineBorder(EstiloMamiferos.BORDE_BOTON, 5, true));
        boton.setFocusPainted(false);

        // Texto debajo del botón aplicando estilos
        JLabel lblTexto = new JLabel(texto, SwingConstants.CENTER);
        lblTexto.setBounds(x, y + 145, 140, 25);
        lblTexto.setFont(EstiloMamiferos.FUENTE_BOTONES);
        lblTexto.setForeground(EstiloMamiferos.TEXTO_PRINCIPAL);
        add(lblTexto);

        return boton;
    }
}
