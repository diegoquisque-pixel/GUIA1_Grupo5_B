package main;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

/** Login funcional conectado a MySQL. */
public class Login extends JFrame {
    private JTextField txtCorreo;
    private JPasswordField txtContrasena;
    private JCheckBox chkMostrar;
    private AuthDAO authDAO;

    public Login() {
        authDAO = new AuthDAO();
        configurarVentana();
        crearComponentes();
    }

    private void configurarVentana() {
        setTitle("TierLiebe - Login");
        setSize(650, 440);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    private void crearComponentes() {
        JPanel fondo = new JPanel();
        Estilos.aplicarFondo(fondo);
        setContentPane(fondo);

        JLabel logo = new JLabel(ImagenUtil.cargar("/imagenes/logo_tier.png", 220, 75));
        logo.setBounds(215, 18, 220, 75);
        fondo.add(logo);

        JPanel panel = new JPanel();
        Estilos.aplicarPanel(panel);
        panel.setBounds(135, 105, 380, 250);
        fondo.add(panel);

        JLabel titulo = new JLabel("Inicio de sesion", SwingConstants.CENTER);
        titulo.setFont(Estilos.letraNegrita(25));
        titulo.setForeground(Estilos.TEXTO);
        titulo.setBounds(0, 15, 380, 35);
        panel.add(titulo);

        JLabel lblCorreo = new JLabel("Correo:");
        lblCorreo.setFont(Estilos.letraNegrita(13));
        lblCorreo.setBounds(35, 62, 130, 25);
        panel.add(lblCorreo);

        txtCorreo = new JTextField();
        txtCorreo.setBounds(35, 87, 310, 32);
        Estilos.aplicarCampo(txtCorreo);
        panel.add(txtCorreo);

        JLabel lblContrasena = new JLabel("Contrasena:");
        lblContrasena.setFont(Estilos.letraNegrita(13));
        lblContrasena.setBounds(35, 122, 130, 25);
        panel.add(lblContrasena);

        txtContrasena = new JPasswordField();
        txtContrasena.setBounds(35, 147, 310, 32);
        Estilos.aplicarCampoPassword(txtContrasena);
        panel.add(txtContrasena);

        chkMostrar = new JCheckBox("Mostrar contrasena");
        chkMostrar.setBackground(Color.WHITE);
        chkMostrar.setBounds(35, 182, 160, 25);
        panel.add(chkMostrar);

        JButton btnIngresar = new JButton("Ingresar");
        btnIngresar.setBounds(35, 210, 100, 32);
        Estilos.aplicarBotonPrincipal(btnIngresar);
        panel.add(btnIngresar);

        JButton btnRegistro = new JButton("Registrarse");
        btnRegistro.setBounds(145, 210, 110, 32);
        Estilos.aplicarBotonSecundario(btnRegistro);
        panel.add(btnRegistro);

        JButton btnSalir = new JButton("Salir");
        btnSalir.setBounds(265, 210, 80, 32);
        Estilos.aplicarBotonPeligro(btnSalir);
        panel.add(btnSalir);

        JLabel datos = new JLabel("Prueba: admin@tierliebe.com/admin123  |  usuario@tierliebe.com/user123", SwingConstants.CENTER);
        datos.setFont(Estilos.letra(11));
        datos.setBounds(30, 365, 590, 25);
        fondo.add(datos);

        chkMostrar.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) {
                txtContrasena.setEchoChar(chkMostrar.isSelected() ? (char) 0 : '*');
            }
        });

        btnIngresar.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) { iniciarSesion(); }
        });

        btnRegistro.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) {
                new RegistroUsuario(Login.this).setVisible(true);
            }
        });

        btnSalir.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) { System.exit(0); }
        });
    }

    private void iniciarSesion() {
        String correo = txtCorreo.getText().trim();
        String contrasena = new String(txtContrasena.getPassword()).trim();

        if (correo.isEmpty() || contrasena.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe escribir correo y contrasena.");
            return;
        }

        try {
            UsuarioSesion usuario = authDAO.login(correo, contrasena);
            if (usuario == null) {
                JOptionPane.showMessageDialog(this, "Usuario o contrasena incorrectos.");
                return;
            }
            new HistorialDAO().registrar(usuario.getIdUsuario(), "LOGIN", "El usuario ingreso al sistema.");
            JOptionPane.showMessageDialog(this, "Bienvenido, " + usuario.getNombre());
            new MenuPrincipal(usuario).setVisible(true);
            dispose();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "No se pudo conectar con MySQL.\n" + ex.getMessage(),
                    "Error de conexion", JOptionPane.ERROR_MESSAGE);
        }
    }
}
