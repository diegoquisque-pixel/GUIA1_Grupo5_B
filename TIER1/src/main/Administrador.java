
package main;


public class Administrador extends Usuario {

    private String codigoTrabajador;

    public Administrador(String correo,
                         String contraseña,
                         String codigoTrabajador) {

        super(correo, contraseña);
        this.codigoTrabajador = codigoTrabajador;
    }

    public String getCodigoTrabajador() {
        return codigoTrabajador;
    }
}
