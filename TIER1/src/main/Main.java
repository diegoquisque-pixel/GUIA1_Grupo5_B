
package main;

import main.Controlador;
import main.Login;

public class Main {

    public static void main(String[] args) {

        Login vista = new Login();

        new Controlador(vista);

        vista.setVisible(true);
    }
}