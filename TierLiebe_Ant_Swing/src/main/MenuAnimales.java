package main;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;

/**
 * Segunda interfaz del proyecto.
 * Muestra los animales disponibles y permite abrir el panel de adopciones.
 */
public class MenuAnimales extends JFrame {

    private JPanel fondo;
    private JComboBox<String> comboAnimales;
    private JTextArea areaInformacion;
    private JList<String> listaAnimales;

    private String[] nombres = {
        "Salamandra", "Ajolote", "Sapo", "Triton", "Olm"
    };

    private String[] imagenes = {
        "/imagenes/salamandra.png",
        "/imagenes/ajolote.png",
        "/imagenes/sapo.png",
        "/imagenes/triton.png",
        "/imagenes/olm.png"
    };

    /**
     * Constructor: arma toda la ventana del menu.
     */
    public MenuAnimales() {
        configurarVentana();
        crearMenuSuperior();
        crearComponentes();
    }

    /**
     * Configura la ventana principal de animales.
     */
    private void configurarVentana() {
        setTitle("TierLiebe - Animales");
        setSize(840, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    /**
     * Crea el JMenu y los JMenuItem de la parte superior.
     */
    private void crearMenuSuperior() {
        JMenuBar barraMenu = new JMenuBar();

        JMenu menuArchivo = new JMenu("Archivo");
        JMenuItem itemPanel = new JMenuItem("Abrir panel de adopciones");
        JMenuItem itemSalir = new JMenuItem("Salir");

        itemPanel.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirPanelAdopciones();
            }
        });

        itemSalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        menuArchivo.add(itemPanel);
        menuArchivo.add(itemSalir);
        barraMenu.add(menuArchivo);
        setJMenuBar(barraMenu);
    }

    /**
     * Crea todos los JLabel, JButton, JComboBox, JList y JTextArea del menu.
     */
    private void crearComponentes() {
        fondo = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Estilos.BLANCO_CREMA);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.setColor(Estilos.ROSADO);
                g2.fillArc(570, -170, 420, 330, 180, 180);
                g2.fillArc(-160, -140, 420, 330, 0, 180);
            }
        };
        fondo.setLayout(null);
        setContentPane(fondo);

        JLabel logo = new JLabel(ImagenUtil.cargar("/imagenes/logo_tier.png", 195, 68));
        logo.setBounds(15, 10, 195, 68);
        fondo.add(logo);

        JLabel titulo = new JLabel("Menu de animales", SwingConstants.CENTER);
        titulo.setFont(Estilos.letraNegrita(26));
        titulo.setForeground(Estilos.TEXTO);
        titulo.setBounds(260, 20, 310, 40);
        fondo.add(titulo);

        JLabel subtitulo = new JLabel("Selecciona un animal para ver su informacion basica", SwingConstants.CENTER);
        subtitulo.setFont(Estilos.letra(14));
        subtitulo.setBounds(230, 60, 380, 25);
        fondo.add(subtitulo);

        crearTarjetasDeAnimales();
        crearPanelInformacion();
        crearBotonesInferiores();

        JLabel piedras = new JLabel(ImagenUtil.cargar("/imagenes/piedras.png", 165, 145));
        piedras.setBounds(650, 315, 165, 145);
        fondo.add(piedras);
    }

    /**
     * Crea las tarjetas redondas de cada animal.
     */
    private void crearTarjetasDeAnimales() {
        int[][] posiciones = {
            {85, 95}, {250, 90}, {415, 95}, {170, 245}, {335, 245}
        };

        for (int i = 0; i < nombres.length; i++) {
            ImagenCircular imagen = new ImagenCircular(imagenes[i]);
            imagen.setBounds(posiciones[i][0], posiciones[i][1], 115, 115);
            fondo.add(imagen);

            JLabel nombre = new JLabel(nombres[i].toUpperCase(), SwingConstants.CENTER);
            nombre.setFont(Estilos.letraNegrita(13));
            nombre.setBounds(posiciones[i][0], posiciones[i][1] + 112, 115, 25);
            fondo.add(nombre);
        }
    }

    /**
     * Crea el panel derecho donde aparece la lista y la informacion.
     */
    private void crearPanelInformacion() {
        PanelRedondo panel = new PanelRedondo(new Color(255, 255, 255), 25);
        panel.setBounds(590, 80, 225, 220);
        fondo.add(panel);

        JLabel etiqueta = new JLabel("Buscar animal");
        etiqueta.setFont(Estilos.letraNegrita(14));
        etiqueta.setBounds(15, 12, 180, 24);
        panel.add(etiqueta);

        comboAnimales = new JComboBox<String>(nombres);
        comboAnimales.setBounds(15, 40, 190, 28);
        panel.add(comboAnimales);

        areaInformacion = new JTextArea();
        areaInformacion.setLineWrap(true);
        areaInformacion.setWrapStyleWord(true);
        areaInformacion.setFont(Estilos.letra(12));
        areaInformacion.setText(obtenerInformacion(0));
        JScrollPane scroll = new JScrollPane(areaInformacion);
        scroll.setBounds(15, 80, 190, 80);
        panel.add(scroll);

        DefaultListModel<String> modelo = new DefaultListModel<String>();
        for (String nombre : nombres) {
            modelo.addElement(nombre);
        }
        listaAnimales = new JList<String>(modelo);
        JScrollPane scrollLista = new JScrollPane(listaAnimales);
        scrollLista.setBounds(15, 165, 90, 45);
        panel.add(scrollLista);

        JButton botonVer = new JButton("Ver info");
        botonVer.setBounds(115, 165, 90, 45);
        panel.add(botonVer);

        comboAnimales.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int posicion = comboAnimales.getSelectedIndex();
                areaInformacion.setText(obtenerInformacion(posicion));
            }
        });

        botonVer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarDialogoInformacion();
            }
        });
    }

    /**
     * Crea los botones principales de la parte inferior.
     */
    private void crearBotonesInferiores() {
        JButton botonPanel = new JButton("Panel de adopciones");
        botonPanel.setBounds(250, 425, 175, 35);
        fondo.add(botonPanel);

        JButton botonAyuda = new JButton("Ayuda");
        botonAyuda.setBounds(435, 425, 100, 35);
        fondo.add(botonAyuda);

        botonPanel.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirPanelAdopciones();
            }
        });

        botonAyuda.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(MenuAnimales.this,
                        "Esta pantalla sirve para ver animales y pasar al seguimiento de adopciones.",
                        "Ayuda", JOptionPane.INFORMATION_MESSAGE);
            }
        });
    }

    /**
     * Devuelve la informacion corta de cada animal.
     */
    private String obtenerInformacion(int posicion) {
        switch (posicion) {
            case 0:
                return "Salamandra: anfibio que vive en lugares humedos. Puede regenerar partes pequenas de su cuerpo.";
            case 1:
                return "Ajolote: anfibio acuatico. Es conocido por regenerar extremidades y por sus branquias externas.";
            case 2:
                return "Sapo: anfibio terrestre. Ayuda a controlar insectos y necesita agua para reproducirse.";
            case 3:
                return "Triton: anfibio parecido a una salamandra. Vive entre zonas acuaticas y terrestres.";
            case 4:
                return "Olm: anfibio de cuevas. Vive en agua subterranea y tiene poca pigmentacion.";
            default:
                return "Selecciona un animal.";
        }
    }

    /**
     * Abre una ventana pequena usando JDialog para mostrar mas datos.
     */
    private void mostrarDialogoInformacion() {
        int posicion = comboAnimales.getSelectedIndex();

        JDialog dialogo = new JDialog(this, "Informacion de " + nombres[posicion], true);
        dialogo.setSize(360, 230);
        dialogo.setLocationRelativeTo(this);
        dialogo.setLayout(null);

        JLabel imagen = new JLabel(new ImageIcon(ImagenUtil.cargar(imagenes[posicion], 90, 90).getImage()));
        imagen.setBounds(20, 35, 95, 95);
        dialogo.add(imagen);

        JTextArea texto = new JTextArea(obtenerInformacion(posicion) + "\n\nEstado: disponible para seguimiento.");
        texto.setLineWrap(true);
        texto.setWrapStyleWord(true);
        texto.setEditable(false);
        texto.setFont(Estilos.letra(13));
        JScrollPane scroll = new JScrollPane(texto);
        scroll.setBounds(125, 25, 195, 105);
        dialogo.add(scroll);

        JButton cerrar = new JButton("Cerrar");
        cerrar.setBounds(125, 145, 100, 30);
        dialogo.add(cerrar);

        cerrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dialogo.dispose();
            }
        });

        dialogo.setVisible(true);
    }

    /**
     * Llama a la tercera interfaz del proyecto: PanelAdopciones.
     */
    private void abrirPanelAdopciones() {
        PanelAdopciones panel = new PanelAdopciones();
        panel.setVisible(true);
        dispose();
    }
}
