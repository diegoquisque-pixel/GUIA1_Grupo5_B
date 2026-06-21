import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;

public class DatosPersonalesApp extends JFrame {

    private final Color coral = new Color(212, 124, 115);
    private final Color coralOscuro = new Color(175, 82, 73);
    private final Color naranja = new Color(211, 138, 33);
    private final Color fondo = new Color(246, 238, 233);
    private final Color tarjeta = new Color(248, 218, 214);
    private final Color azulClaro = new Color(197, 217, 226);
    private final Color texto = new Color(40, 28, 25);

    private JTabbedPane tabs;
    private AvatarComponent avatar;
    private JLabel lblEstado;

    private JLabel lblNombrePerfil;
    private JLabel lblEdadPerfil;
    private JLabel lblCorreoPerfil;
    private JLabel lblIdiomaPerfil;
    private JLabel lblUbicacionPerfil;
    private JTextArea areaDescripcionPerfil;

    private JTextField txtNombre;
    private JTextField txtCorreo;
    private JPasswordField txtPassword;
    private JSpinner spinnerEdad;
    private JComboBox<String> comboIdioma;
    private JComboBox<String> comboUbicacion;
    private JTextArea txtDescripcion;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
            }
            new DatosPersonalesApp().setVisible(true);
        });
    }

    public DatosPersonalesApp() {
        setTitle("Datos personales");
        setSize(930, 650);
        setMinimumSize(new Dimension(850, 580));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(crearEncabezado(), BorderLayout.NORTH);

        tabs = new JTabbedPane();
        tabs.addTab("Perfil", crearPanelPerfil());
        tabs.addTab("Formulario", crearPanelFormulario());
        add(tabs, BorderLayout.CENTER);

        lblEstado = new JLabel(" Listo para ingresar o actualizar datos personales.");
        lblEstado.setBorder(new EmptyBorder(7, 10, 7, 10));
        add(lblEstado, BorderLayout.SOUTH);
    }

    private JComponent crearEncabezado() {
        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setBackground(coral);
        encabezado.setBorder(new EmptyBorder(12, 18, 12, 18));

        JLabel titulo = new JLabel("Datos personales");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));

        JLabel subtitulo = new JLabel("Formulario de perfil");
        subtitulo.setForeground(Color.WHITE);
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 13));

        JPanel textos = new JPanel(new GridLayout(2, 1));
        textos.setOpaque(false);
        textos.add(titulo);
        textos.add(subtitulo);

        JButton btnFoto = new JButton("Cambiar foto");
        btnFoto.addActionListener(e -> abrirImagenPerfil());

        encabezado.add(textos, BorderLayout.WEST);
        encabezado.add(btnFoto, BorderLayout.EAST);
        return encabezado;
    }

    private JComponent crearPanelPerfil() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(fondo);
        panel.setBorder(new EmptyBorder(25, 25, 25, 25));

        RoundedPanel tarjetaPerfil = new RoundedPanel(22, Color.WHITE, coral);
        tarjetaPerfil.setLayout(new BorderLayout(20, 20));
        tarjetaPerfil.setBorder(new EmptyBorder(25, 25, 25, 25));

        JPanel columnaIzquierda = new JPanel(new BorderLayout(10, 15));
        columnaIzquierda.setOpaque(false);
        columnaIzquierda.setPreferredSize(new Dimension(235, 0));

        avatar = new AvatarComponent();
        avatar.setPreferredSize(new Dimension(175, 175));
        avatar.setToolTipText("Clic derecho para cambiar o quitar la foto");
        avatar.setComponentPopupMenu(crearPopupAvatar());

        JButton btnCambiarFoto = new JButton("Editar foto de perfil");
        btnCambiarFoto.addActionListener(e -> abrirImagenPerfil());

        JButton btnFormulario = new JButton("Ir al formulario");
        btnFormulario.addActionListener(e -> tabs.setSelectedIndex(1));

        JPanel botonesFoto = new JPanel(new GridLayout(2, 1, 0, 8));
        botonesFoto.setOpaque(false);
        botonesFoto.add(btnCambiarFoto);
        botonesFoto.add(btnFormulario);

        columnaIzquierda.add(avatar, BorderLayout.NORTH);
        columnaIzquierda.add(botonesFoto, BorderLayout.CENTER);

        JPanel columnaDerecha = new JPanel(new BorderLayout(12, 16));
        columnaDerecha.setOpaque(false);

        JLabel titulo = new JLabel("Información personal");
        titulo.setForeground(coralOscuro);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        columnaDerecha.add(titulo, BorderLayout.NORTH);

        RoundedPanel datosCard = new RoundedPanel(16, tarjeta, coral);
        datosCard.setLayout(new GridBagLayout());
        datosCard.setBorder(new EmptyBorder(18, 18, 18, 18));

        lblNombrePerfil = new JLabel("Juan Manuel Morales");
        lblEdadPerfil = new JLabel("25 años");
        lblCorreoPerfil = new JLabel("juan.morales@email.com");
        lblIdiomaPerfil = new JLabel("Español");
        lblUbicacionPerfil = new JLabel("Guatemala");

        agregarDatoPerfil(datosCard, "Nombre", lblNombrePerfil, 0);
        agregarDatoPerfil(datosCard, "Edad", lblEdadPerfil, 1);
        agregarDatoPerfil(datosCard, "Correo", lblCorreoPerfil, 2);
        agregarDatoPerfil(datosCard, "Idioma", lblIdiomaPerfil, 3);
        agregarDatoPerfil(datosCard, "Ubicación", lblUbicacionPerfil, 4);

        areaDescripcionPerfil = new JTextArea("Soy una persona responsable, creativa y con interés en aprender.");
        areaDescripcionPerfil.setLineWrap(true);
        areaDescripcionPerfil.setWrapStyleWord(true);
        areaDescripcionPerfil.setEditable(false);
        areaDescripcionPerfil.setFont(new Font("Arial", Font.PLAIN, 13));
        areaDescripcionPerfil.setBackground(new Color(255, 245, 243));
        areaDescripcionPerfil.setBorder(new EmptyBorder(10, 10, 10, 10));

        RoundedPanel descripcionCard = new RoundedPanel(16, Color.WHITE, azulClaro);
        descripcionCard.setLayout(new BorderLayout(8, 8));
        descripcionCard.setBorder(new EmptyBorder(12, 12, 12, 12));
        JLabel lblDescripcion = new JLabel("Descripción");
        lblDescripcion.setFont(new Font("Arial", Font.BOLD, 14));
        descripcionCard.add(lblDescripcion, BorderLayout.NORTH);
        descripcionCard.add(new JScrollPane(areaDescripcionPerfil), BorderLayout.CENTER);

        JPanel centro = new JPanel(new GridLayout());
        centro.setOpaque(false);
        
        GridBagConstraints gbcCentro = new GridBagConstraints();
        gbcCentro.fill = GridBagConstraints.BOTH;
        
        gbcCentro.insets = new Insets(0, 0, 16, 0);
        
        gbcCentro.gridx = 0;
        gbcCentro.gridy = 0;
        gbcCentro.weightx = 1.0;
        gbcCentro.weighty = 0.0;
        centro.add(datosCard, gbcCentro);
        
        gbcCentro.gridy = 1;
        gbcCentro.weighty = 1.0;
        gbcCentro.insets = new Insets(0, 0, 0, 0);
        centro.add(descripcionCard, gbcCentro);
        
        columnaDerecha.add(centro, BorderLayout.CENTER);
        

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botones.setOpaque(false);
        JButton btnEditar = new JButton("Editar datos");
        JButton btnGuardar = new JButton("Guardar");
        btnEditar.addActionListener(e -> tabs.setSelectedIndex(1));
        btnGuardar.addActionListener(e -> guardarDatos());
        botones.add(btnEditar);
        botones.add(btnGuardar);
        columnaDerecha.add(botones, BorderLayout.SOUTH);

        tarjetaPerfil.add(columnaIzquierda, BorderLayout.WEST);
        tarjetaPerfil.add(columnaDerecha, BorderLayout.CENTER);
        panel.add(tarjetaPerfil, BorderLayout.CENTER);

        return panel;
    }

    private void agregarDatoPerfil(JPanel panel, String etiqueta, JLabel valor, int fila) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblEtiqueta = new JLabel(etiqueta + ":");
        lblEtiqueta.setFont(new Font("Arial", Font.BOLD, 13));
        lblEtiqueta.setForeground(texto);
        gbc.gridx = 0;
        gbc.gridy = fila;
        gbc.weightx = 0;
        panel.add(lblEtiqueta, gbc);

        valor.setFont(new Font("Arial", Font.PLAIN, 13));
        valor.setOpaque(true);
        valor.setBackground(new Color(255, 245, 243));
        valor.setBorder(new EmptyBorder(6, 10, 6, 10));
        gbc.gridx = 1;
        gbc.gridy = fila;
        gbc.weightx = 1;
        panel.add(valor, gbc);
        
       
            
            
    }

    private JComponent crearPanelFormulario() {
        JPanel fondoFormulario = new JPanel(new BorderLayout());
        fondoFormulario.setBackground(fondo);
        fondoFormulario.setBorder(new EmptyBorder(25, 25, 25, 25));

        RoundedPanel panel = new RoundedPanel(22, Color.WHITE, coral);
        panel.setLayout(new GridBagLayout());
        panel.setBorder(new EmptyBorder(25, 30, 25, 30));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(9, 8, 9, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titulo = new JLabel("Formulario", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setForeground(coralOscuro);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.weightx = 1;
        panel.add(titulo, gbc);
        gbc.gridwidth = 1;

        txtNombre = new JTextField("Juan Manuel Morales");
        spinnerEdad = new JSpinner(new SpinnerNumberModel(25, 1, 100, 1));
        txtCorreo = new JTextField("juan.morales@email.com");
        txtPassword = new JPasswordField("12345");
        comboIdioma = new JComboBox<>(new String[]{"Español", "Inglés", "Francés", "Portugués"});
        comboUbicacion = new JComboBox<>(new String[]{"Guatemala", "Mixco", "Antigua Guatemala", "Chimaltenango", "Otro"});
        txtDescripcion = new JTextArea("Soy una persona responsable, creativa y con interés en aprender.", 4, 20);
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setWrapStyleWord(true);

        agregarCampoFormulario(panel, gbc, "Nombre:", txtNombre, 1);
        agregarCampoFormulario(panel, gbc, "Edad:", spinnerEdad, 2);
        agregarCampoFormulario(panel, gbc, "Correo:", txtCorreo, 3);
        agregarCampoFormulario(panel, gbc, "Contraseña:", txtPassword, 4);
        agregarCampoFormulario(panel, gbc, "Idioma:", comboIdioma, 5);
        agregarCampoFormulario(panel, gbc, "Ubicación:", comboUbicacion, 6);
        agregarCampoFormulario(panel, gbc, "Descripción:", new JScrollPane(txtDescripcion), 7);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botones.setOpaque(false);
        JButton btnLimpiar = new JButton("Limpiar");
        JButton btnGuardar = new JButton("Guardar");
        btnLimpiar.addActionListener(e -> limpiarFormulario());
        btnGuardar.addActionListener(e -> guardarDatos());
        botones.add(btnLimpiar);
        botones.add(btnGuardar);

        gbc.gridx = 0;
        gbc.gridy = 8;
        gbc.gridwidth = 2;
        gbc.weightx = 1;
        panel.add(botones, gbc);

        fondoFormulario.add(panel, BorderLayout.CENTER);
        return fondoFormulario;
    }

    private void agregarCampoFormulario(JPanel panel, GridBagConstraints gbc, String etiqueta, JComponent componente, int fila) {
        gbc.gridx = 0;
        gbc.gridy = fila;
        gbc.gridwidth = 1;
        gbc.weightx = 0;
        JLabel label = new JLabel(etiqueta);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        panel.add(label, gbc);

        gbc.gridx = 1;
        gbc.gridy = fila;
        gbc.weightx = 1;
        panel.add(componente, gbc);
    }

    private JPopupMenu crearPopupAvatar() {
        JPopupMenu popup = new JPopupMenu();
        JMenuItem itemCambiar = new JMenuItem("Cambiar imagen");
        JMenuItem itemQuitar = new JMenuItem("Quitar imagen");
        itemCambiar.addActionListener(e -> abrirImagenPerfil());
        itemQuitar.addActionListener(e -> {
            avatar.setImagen(null);
            lblEstado.setText(" Imagen de perfil restablecida.");
        });
        popup.add(itemCambiar);
        popup.add(itemQuitar);
        return popup;
    }

    private void abrirImagenPerfil() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Elegir imagen de perfil");
        int opcion = chooser.showOpenDialog(this);
        if (opcion == JFileChooser.APPROVE_OPTION) {
            File archivo = chooser.getSelectedFile();
            avatar.setImagen(new ImageIcon(archivo.getAbsolutePath()).getImage());
            lblEstado.setText(" Imagen cargada: " + archivo.getName());
        }
    }

    private void limpiarFormulario() {
        txtNombre.setText("");
        spinnerEdad.setValue(18);
        txtCorreo.setText("");
        txtPassword.setText("");
        comboIdioma.setSelectedIndex(0);
        comboUbicacion.setSelectedIndex(0);
        txtDescripcion.setText("");
        lblEstado.setText(" Formulario limpio.");
    }

    private void guardarDatos() {
        if (txtNombre != null) {
            String nombre = txtNombre.getText().trim();
            String edad = spinnerEdad.getValue().toString();
            String correo = txtCorreo.getText().trim();
            String idioma = comboIdioma.getSelectedItem().toString();
            String ubicacion = comboUbicacion.getSelectedItem().toString();
            String descripcion = txtDescripcion.getText().trim();

            lblNombrePerfil.setText(nombre.isEmpty() ? "Sin nombre" : nombre);
            lblEdadPerfil.setText(edad + " años");
            lblCorreoPerfil.setText(correo.isEmpty() ? "Sin correo" : correo);
            lblIdiomaPerfil.setText(idioma);
            lblUbicacionPerfil.setText(ubicacion);
            areaDescripcionPerfil.setText(descripcion.isEmpty() ? "Sin descripción." : descripcion);
        }

        JOptionPane.showMessageDialog(this,
                "Datos guardados correctamente.",
                "Guardar", JOptionPane.INFORMATION_MESSAGE);
        lblEstado.setText(" Datos guardados correctamente.");
    }

    static class RoundedPanel extends JPanel {
        private final int radio;
        private final Color colorFondo;
        private final Color colorBorde;

        RoundedPanel(int radio, Color colorFondo, Color colorBorde) {
            this.radio = radio;
            this.colorFondo = colorFondo;
            this.colorBorde = colorBorde;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(colorFondo);
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radio, radio);
            g2.setColor(colorBorde);
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radio, radio);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    static class AvatarComponent extends JComponent {
        private Image imagen;

        void setImagen(Image imagen) {
            this.imagen = imagen;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();
            int d = Math.min(w, h) - 10;
            int x = (w - d) / 2;
            int y = (h - d) / 2;

            g2.setColor(Color.WHITE);
            g2.fillOval(x, y, d, d);
            g2.setColor(new Color(197, 217, 226));
            g2.setStroke(new BasicStroke(5));
            g2.drawOval(x + 5, y + 5, d - 10, d - 10);

            Shape clip = g2.getClip();
            g2.setClip(new java.awt.geom.Ellipse2D.Double(x + 14, y + 14, d - 28, d - 28));
            if (imagen != null) {
                g2.drawImage(imagen, x + 14, y + 14, d - 28, d - 28, this);
            } else {
                g2.setColor(new Color(238, 216, 201));
                g2.fillOval(x + 14, y + 14, d - 28, d - 28);

                g2.setColor(new Color(82, 58, 50));
                g2.fillOval(x + 48, y + 32, 55, 42);

                g2.setColor(new Color(235, 176, 151));
                g2.fillOval(x + 50, y + 43, 52, 58);
                g2.fillRect(x + 66, y + 92, 20, 22);

                g2.setColor(new Color(74, 105, 115));
                g2.fillOval(x + 30, y + 108, 94, 70);

                g2.setColor(new Color(82, 58, 50));
                g2.fillArc(x + 47, y + 34, 58, 45, 0, 180);
            }
            g2.setClip(clip);
            g2.dispose();
        }
    }
}
