package main;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.SwingConstants;
import javax.swing.Timer;

/**
 * Primera interfaz del proyecto.
 * Muestra una pantalla de carga parecida a la imagen de referencia.
 */
public class PantallaCarga extends JFrame {

    private JPanel fondo;
    private PanelRedondo cajaCarga;
    private JLabel logo;
    private JLabel titulo;
    private JLabel porcentaje;
    private JProgressBar barra;
    private Timer reloj;
    private int avance = 0;

    /**
     * Constructor: prepara la ventana y empieza la carga.
     */
    public PantallaCarga() {
        configurarVentana();
        crearComponentes();
        iniciarCarga();
    }

    /**
     * Configura el tamano, titulo y comportamiento de la ventana.
     */
    private void configurarVentana() {
        setTitle("TierLiebe - Cargando");
        setSize(500, 315);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    /**
     * Crea los componentes que se ven en pantalla.
     */
    private void crearComponentes() {
        fondo = new JPanel();
        fondo.setLayout(null);
        fondo.setBackground(Estilos.ROSADO);
        setContentPane(fondo);

        JPanel hoja = new JPanel();
        hoja.setLayout(null);
        hoja.setBackground(Color.WHITE);
        hoja.setBounds(27, 22, 435, 230);
        fondo.add(hoja);

        logo = new JLabel(ImagenUtil.cargar("/imagenes/logo_tier_grande.png", 190, 65));
        logo.setBounds(155, 25, 190, 65);
        hoja.add(logo);

        cajaCarga = new PanelRedondo(Estilos.CELESTE, 20);
        cajaCarga.setBounds(38, 120, 408, 120);
        hoja.add(cajaCarga);

        titulo = new JLabel("Cargando plataforma.....", SwingConstants.CENTER);
        titulo.setFont(Estilos.letraNegrita(18));
        titulo.setBounds(0, 18, 408, 28);
        cajaCarga.add(titulo);

        barra = new JProgressBar(0, 100);
        barra.setBounds(18, 74, 355, 18);
        barra.setStringPainted(false);
        barra.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        barra.setForeground(Estilos.BEIGE);
        barra.setBackground(Color.WHITE);
        cajaCarga.add(barra);

        porcentaje = new JLabel("0%", SwingConstants.RIGHT);
        porcentaje.setFont(Estilos.letraNegrita(12));
        porcentaje.setBounds(368, 70, 35, 25);
        cajaCarga.add(porcentaje);
    }

    /**
     * Empieza el movimiento de la barra de carga.
     * Cuando llega a 100 abre la clase MenuAnimales.
     */
    private void iniciarCarga() {
        reloj = new Timer(35, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                avance++;
                barra.setValue(avance);
                porcentaje.setText(avance + "%");

                if (avance >= 100) {
                    reloj.stop();
                    abrirMenu();
                }
            }
        });
        reloj.start();
    }

    /**
     * Cierra esta pantalla y llama a la siguiente interfaz.
     */
    private void abrirMenu() {
        MenuAnimales menu = new MenuAnimales();
        menu.setVisible(true);
        dispose();
    }
}
