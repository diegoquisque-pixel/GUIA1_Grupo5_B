package main;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/** Menu principal. Muestra opciones segun rol. */
public class MenuPrincipal extends JFrame {
    private UsuarioSesion usuario;

    public MenuPrincipal(UsuarioSesion usuario) {
        this.usuario = usuario;
        configurarVentana();
        crearComponentes();
    }

    private void configurarVentana() {
        setTitle("TierLiebe - Menu principal");
        setSize(760, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    private void crearComponentes() {
        JPanel fondo = new JPanel();
        Estilos.aplicarFondo(fondo);
        setContentPane(fondo);

        JLabel logo = new JLabel(ImagenUtil.cargar("/imagenes/logo_tier.png", 235, 80));
        logo.setBounds(260, 15, 235, 80);
        fondo.add(logo);

        JLabel titulo = new JLabel("Menu principal", SwingConstants.CENTER);
        titulo.setFont(Estilos.letraNegrita(28));
        titulo.setForeground(Estilos.TEXTO);
        titulo.setBounds(180, 95, 400, 40);
        fondo.add(titulo);

        JLabel sesion = new JLabel("Sesion: " + usuario.getNombre() + " | Rol: " + usuario.getRol(), SwingConstants.CENTER);
        sesion.setFont(Estilos.letra(14));
        sesion.setBounds(130, 135, 500, 25);
        fondo.add(sesion);

        JPanel panel = new JPanel();
        Estilos.aplicarPanel(panel);
        panel.setBounds(130, 175, 500, 230);
        fondo.add(panel);

        JButton btnMarinos = new JButton("Animales marinos");
        btnMarinos.setBounds(45, 30, 190, 45);
        Estilos.aplicarBotonPrincipal(btnMarinos);
        panel.add(btnMarinos);

        JButton btnAnfibios = new JButton("Anfibios");
        btnAnfibios.setBounds(265, 30, 190, 45);
        Estilos.aplicarBotonPrincipal(btnAnfibios);
        panel.add(btnAnfibios);

        JButton btnUsuario = new JButton("Mis datos y acciones");
        btnUsuario.setBounds(45, 95, 190, 45);
        Estilos.aplicarBotonSecundario(btnUsuario);
        panel.add(btnUsuario);

        JButton btnAdmin = new JButton("Modulo administrador CRUD");
        btnAdmin.setBounds(265, 95, 190, 45);
        Estilos.aplicarBotonSecundario(btnAdmin);
        panel.add(btnAdmin);
        btnAdmin.setEnabled(usuario.esAdmin());

        JButton btnSalir = new JButton("Cerrar sesion");
        btnSalir.setBounds(155, 165, 190, 40);
        Estilos.aplicarBotonPeligro(btnSalir);
        panel.add(btnSalir);

        btnMarinos.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) {
                new Marinos(usuario).setVisible(true);
                dispose();
            }
        });
        btnAnfibios.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) {
                new Anfibios(usuario).setVisible(true);
                dispose();
            }
        });
        btnUsuario.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) {
                new UsuarioDashboard(usuario).setVisible(true);
                dispose();
            }
        });
        btnAdmin.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) {
                new AdminDashboard(usuario).setVisible(true);
                dispose();
            }
        });
        btnSalir.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) {
                new HistorialDAO().registrar(usuario.getIdUsuario(), "LOGOUT", "El usuario cerro sesion.");
                new Login().setVisible(true);
                dispose();
            }
        });
    }
}
