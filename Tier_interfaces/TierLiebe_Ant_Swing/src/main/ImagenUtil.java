package main;

import java.awt.Image;
import java.net.URL;
import javax.swing.ImageIcon;

/**
 * Clase pequena para cargar imagenes que estan dentro de src/imagenes.
 */
public class ImagenUtil {

    /**
     * Carga una imagen del proyecto y la ajusta al ancho y alto enviados.
     * Ejemplo de ruta: "/imagenes/logo_tier.png".
     */
    public static ImageIcon cargar(String ruta, int ancho, int alto) {
        URL url = ImagenUtil.class.getResource(ruta);

        if (url == null) {
            return new ImageIcon();
        }

        ImageIcon icono = new ImageIcon(url);
        Image imagen = icono.getImage().getScaledInstance(ancho, alto, Image.SCALE_SMOOTH);
        return new ImageIcon(imagen);
    }
}
