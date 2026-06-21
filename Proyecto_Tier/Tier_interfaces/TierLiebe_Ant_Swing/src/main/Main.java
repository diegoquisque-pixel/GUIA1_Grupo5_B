package main;

import javax.swing.SwingUtilities;

/**
 * Clase principal del proyecto.
 *
 * Aqui se inicia el programa. La idea es igual al ejemplo de Mundial:
 * desde el main se llama a las demas clases, pero en este caso son ventanas
 * hechas con Java Swing.
 */
public class Main {

    /**
     * Metodo main: es el primer metodo que Java ejecuta.
     * Llama a la ventana PantallaCarga para empezar el proyecto.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                PantallaCarga carga = new PantallaCarga();
                carga.setVisible(true);
            }
        });
    }
}
