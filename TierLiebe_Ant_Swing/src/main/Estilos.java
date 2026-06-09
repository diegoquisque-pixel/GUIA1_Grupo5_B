package main;

import java.awt.Color;
import java.awt.Font;

/**
 * Clase para guardar colores y letras que se usan en las ventanas.
 * Asi no se repiten tantos valores en cada clase.
 */
public class Estilos {

    // Colores basados en la imagen de referencia del proyecto TierLiebe.
    public static final Color ROSADO = new Color(241, 168, 174);
    public static final Color ROSADO_CLARO = new Color(248, 202, 210);
    public static final Color CELESTE = new Color(200, 219, 229);
    public static final Color CELESTE_OSCURO = new Color(159, 197, 214);
    public static final Color BEIGE = new Color(245, 240, 215);
    public static final Color CAFE = new Color(199, 126, 45);
    public static final Color BLANCO_CREMA = new Color(255, 250, 245);
    public static final Color TEXTO = new Color(55, 55, 55);

    /**
     * Metodo para crear una letra sencilla y facil de leer.
     */
    public static Font letra(int tamano) {
        return new Font("Arial", Font.PLAIN, tamano);
    }

    /**
     * Metodo para crear una letra en negrita.
     */
    public static Font letraNegrita(int tamano) {
        return new Font("Arial", Font.BOLD, tamano);
    }
}
