package main;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import javax.swing.ImageIcon;
import javax.swing.JComponent;

/**
 * JComponent personalizado para mostrar una imagen dentro de un circulo.
 * Se usa en la ventana del menu de animales.
 */
public class ImagenCircular extends JComponent {

    private Image imagen;

    /**
     * Constructor: carga la imagen que se mostrara dentro del circulo.
     */
    public ImagenCircular(String rutaImagen) {
        ImageIcon icono = ImagenUtil.cargar(rutaImagen, 100, 100);
        this.imagen = icono.getImage();
    }

    /**
     * Metodo que dibuja el circulo celeste y despues la imagen del animal.
     */
    
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int tamano = Math.min(getWidth(), getHeight()) - 8;
        int x = (getWidth() - tamano) / 2;
        int y = (getHeight() - tamano) / 2;

        g2.setColor(Estilos.CELESTE);
        g2.fillOval(x, y, tamano, tamano);

        g2.setColor(Color.WHITE);
        g2.fillOval(x + 8, y + 8, tamano - 16, tamano - 16);

        g2.drawImage(imagen, x + 12, y + 12, tamano - 24, tamano - 24, this);

        g2.setColor(Estilos.CELESTE_OSCURO);
        g2.setStroke(new BasicStroke(2));
        g2.drawOval(x, y, tamano, tamano);
    }
}
