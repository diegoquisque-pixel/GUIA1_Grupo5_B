
package main;


import main.Estilo;
import javax.swing.*;

public class Login extends JFrame {

    public JTextField txtCorreo;
    public JPasswordField txtPassword;
    public JTextField txtCodigo;

    public JButton btnLogin;

    public JRadioButton rbUsuario;
    public JRadioButton rbAdmin;

    public Login() {

        setTitle("TIFRO");
        setSize(600, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        getContentPane().setBackground(Estilo.FONDO);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(100, 40, 380, 340);
        panel.setBackground(Estilo.PANEL_FONDO);

        JLabel lblCorreo = new JLabel("CORREO PERSONAL:");
        lblCorreo.setBounds(20, 20, 200, 30);
        lblCorreo.setForeground(Estilo.TEXTO_PRINCIPAL);

        txtCorreo = new JTextField();
        txtCorreo.setBounds(20, 50, 320, 35);
        txtCorreo.setBackground(Estilo.CAMPO_CORREO);

        JLabel lblPassword = new JLabel("CONTRASEÑA:");
        lblPassword.setBounds(20, 95, 200, 30);
        lblPassword.setForeground(Estilo.TEXTO_PRINCIPAL);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(20, 125, 320, 35);
        txtPassword.setBackground(Estilo.CAMPO_CONTRASENA);

        rbUsuario = new JRadioButton("Usuario");
        rbUsuario.setBounds(20, 175, 100, 30);
        rbUsuario.setBackground(Estilo.PANEL_FONDO);
        rbUsuario.setForeground(Estilo.TEXTO_PRINCIPAL);

        rbAdmin = new JRadioButton("Administrador");
        rbAdmin.setBounds(140, 175, 140, 30);
        rbAdmin.setBackground(Estilo.PANEL_FONDO);
        rbAdmin.setForeground(Estilo.TEXTO_PRINCIPAL);

        ButtonGroup grupo = new ButtonGroup();
        grupo.add(rbUsuario);
        grupo.add(rbAdmin);

        JLabel lblCodigo = new JLabel("CÓDIGO TRABAJADOR:");
        lblCodigo.setBounds(20, 215, 180, 30);
        lblCodigo.setForeground(Estilo.TEXTO_PRINCIPAL);

        txtCodigo = new JTextField();
        txtCodigo.setBounds(20, 245, 320, 35);
        txtCodigo.setBackground(Estilo.CAMPO_CORREO);
        txtCodigo.setEnabled(false);

        rbUsuario.addActionListener(e -> txtCodigo.setEnabled(false));

        rbAdmin.addActionListener(e -> txtCodigo.setEnabled(true));

        btnLogin = new JButton("Iniciar Sesión");
        btnLogin.setBounds(100, 290, 160, 35);
        btnLogin.setBackground(Estilo.BOTON);
        btnLogin.setForeground(java.awt.Color.WHITE);

        panel.add(lblCorreo);
        panel.add(txtCorreo);

        panel.add(lblPassword);
        panel.add(txtPassword);

        panel.add(rbUsuario);
        panel.add(rbAdmin);

        panel.add(lblCodigo);
        panel.add(txtCodigo);

        panel.add(btnLogin);

        add(panel);
    }
}