package main;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

/** Ventana para registrar usuarios normales y guardarlos en MySQL. */
public class RegistroUsuario extends JDialog {
    private JTextField txtNombre;
    private JTextField txtCorreo;
    private JTextField txtTelefono;
    private JPasswordField txtContrasena;
    private JPasswordField txtConfirmar;
    private AuthDAO authDAO;

    public RegistroUsuario(JFrame padre) {
        super(padre, "TierLiebe - Registro", true);
        authDAO = new AuthDAO();
        configurarVentana();
        crearComponentes();
    }

    private void configurarVentana() {
        setSize(520, 440);
        setLocationRelativeTo(getParent());
        setResizable(false);
    }

    private void crearComponentes() {
        JPanel fondo = new JPanel();
        Estilos.aplicarFondo(fondo);
        setContentPane(fondo);

        JPanel panel = new JPanel();
        Estilos.aplicarPanel(panel);
        panel.setBounds(55, 30, 410, 340);
        fondo.add(panel);

        JLabel titulo = new JLabel("Crear cuenta de usuario", SwingConstants.CENTER);
        titulo.setFont(Estilos.letraNegrita(23));
        titulo.setForeground(Estilos.TEXTO);
        titulo.setBounds(0, 15, 410, 32);
        panel.add(titulo);

        JLabel lblNombre = new JLabel("Nombre:"); lblNombre.setBounds(35, 60, 120, 22); panel.add(lblNombre);
        txtNombre = new JTextField(); txtNombre.setBounds(150, 60, 220, 28); Estilos.aplicarCampo(txtNombre); panel.add(txtNombre);

        JLabel lblCorreo = new JLabel("Correo:"); lblCorreo.setBounds(35, 98, 120, 22); panel.add(lblCorreo);
        txtCorreo = new JTextField(); txtCorreo.setBounds(150, 98, 220, 28); Estilos.aplicarCampo(txtCorreo); panel.add(txtCorreo);

        JLabel lblTelefono = new JLabel("Telefono:"); lblTelefono.setBounds(35, 136, 120, 22); panel.add(lblTelefono);
        txtTelefono = new JTextField(); txtTelefono.setBounds(150, 136, 220, 28); Estilos.aplicarCampo(txtTelefono); panel.add(txtTelefono);

        JLabel lblPass = new JLabel("Contrasena:"); lblPass.setBounds(35, 174, 120, 22); panel.add(lblPass);
        txtContrasena = new JPasswordField(); txtContrasena.setBounds(150, 174, 220, 28); Estilos.aplicarCampoPassword(txtContrasena); panel.add(txtContrasena);

        JLabel lblConfirmar = new JLabel("Confirmar:"); lblConfirmar.setBounds(35, 212, 120, 22); panel.add(lblConfirmar);
        txtConfirmar = new JPasswordField(); txtConfirmar.setBounds(150, 212, 220, 28); Estilos.aplicarCampoPassword(txtConfirmar); panel.add(txtConfirmar);

        JButton btnGuardar = new JButton("Guardar usuario");
        btnGuardar.setBounds(90, 275, 140, 35);
        Estilos.aplicarBotonPrincipal(btnGuardar);
        panel.add(btnGuardar);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(245, 275, 95, 35);
        Estilos.aplicarBotonPeligro(btnCancelar);
        panel.add(btnCancelar);

        btnGuardar.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) { guardarUsuario(); }
        });
        btnCancelar.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) { dispose(); }
        });
    }

    private void guardarUsuario() {
        String nombre = txtNombre.getText().trim();
        String correo = txtCorreo.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String pass = new String(txtContrasena.getPassword()).trim();
        String confirmar = new String(txtConfirmar.getPassword()).trim();

        if (nombre.isEmpty() || correo.isEmpty() || pass.isEmpty() || confirmar.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete nombre, correo y contrasena.");
            return;
        }
        if (!correo.contains("@") || !correo.contains(".")) {
            JOptionPane.showMessageDialog(this, "Ingrese un correo valido.");
            return;
        }
        if (pass.length() < 4) {
            JOptionPane.showMessageDialog(this, "La contrasena debe tener al menos 4 caracteres.");
            return;
        }
        if (!pass.equals(confirmar)) {
            JOptionPane.showMessageDialog(this, "Las contrasenas no coinciden.");
            return;
        }

        try {
            if (authDAO.existeCorreo(correo)) {
                JOptionPane.showMessageDialog(this, "Ese correo ya esta registrado.");
                return;
            }
            authDAO.registrarUsuario(nombre, correo, pass, telefono);
            JOptionPane.showMessageDialog(this, "Usuario registrado correctamente. Ya puede iniciar sesion.");
            dispose();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "No se pudo guardar el usuario.\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
