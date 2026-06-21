package main;

import java.awt.Image;
import java.net.URL;
import javax.swing.ImageIcon;

/** Utilidad para cargar imagenes desde src/imagenes. */
public class ImagenUtil {
    public static ImageIcon cargar(String ruta, int ancho, int alto) {
        URL url = ImagenUtil.class.getResource(ruta);
        if (url == null) {
            return null;
        }
        ImageIcon original = new ImageIcon(url);
        Image escalada = original.getImage().getScaledInstance(ancho, alto, Image.SCALE_SMOOTH);
        return new ImageIcon(escalada);
    }
}
