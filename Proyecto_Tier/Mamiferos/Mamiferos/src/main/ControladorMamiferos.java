

package main;

import javax.swing.JOptionPane;

public class ControladorMamiferos {
private Mamiferos vista;


public ControladorMamiferos (Mamiferos vista) {
this.vista = vista;


this.vista.btnPerros.addActionListener(e -> seleccionarMamifero ("Perros"));
this.vista.btnTigres.addActionListener(e -> seleccionarMamifero ("Tigres"));
this.vista.btnOsos.addActionListener(e -> seleccionarMamifero("Osos"));
this.vista.btnCaballos.addActionListener(e -> seleccionarMamifero ("Caballos"));
this.vista.btnGatos.addActionListener(e -> seleccionarMamifero ("Gatos"));
this.vista.btnMarsupiales.addActionListener(e -> seleccionarMamifero ("Marsupiales"));
}


private void seleccionarMamifero (String nombreMamifero) {
JOptionPane.showMessageDialog(null, "Has seleccionado el mamífero:" + nombreMamifero);
}
}
