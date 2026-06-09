
package main;


import main.Administrador;
import main.Usuario;
import main.Login;

import javax.swing.JOptionPane;

public class Controlador {

    private Login vista;

    public Controlador(
            Login vista) {

        this.vista = vista;

        vista.btnLogin.addActionListener(
                e -> iniciarSesion());
    }

    private void iniciarSesion() {

        String correo =
                vista.txtCorreo.getText();

        String password =
                String.valueOf(
                        vista.txtPassword
                                .getPassword());

        if(vista.rbUsuario.isSelected()) {

            Usuario usuario =
                    new Usuario(
                            correo,
                            password);

            if(usuario.getCorreo()
                    .equals(
                    "tiermascotas@gmail.com")
                    &&
                    usuario.getContraseña()
                            .equals("TIER")) {

                JOptionPane.showMessageDialog(
                        null,
                        "Bienvenido Usuario");

            } else {

                JOptionPane.showMessageDialog(
                        null,
                        "Datos incorrectos");
            }
        }

        if(vista.rbAdmin.isSelected()) {

            Administrador admin =
                    new Administrador(
                            correo,
                            password,
                            vista.txtCodigo.getText());

            if(admin.getCorreo()
                    .equals(
                    "admintier@gmail.com")
                    &&
                    admin.getContraseña()
                            .equals("admin1234")
                    &&
                    admin.getCodigoTrabajador()
                            .equals("TIER0034")) {

                JOptionPane.showMessageDialog(
                        null,
                        "Bienvenido Administrador");

            } else {

                JOptionPane.showMessageDialog(
                        null,
                        "Datos incorrectos");
            }
        }
    }
}
