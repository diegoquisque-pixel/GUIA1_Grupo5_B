package main;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

/**
 * JPanel personalizado para dibujar cuadros con esquinas redondeadas.
 * Sigue siendo un JPanel, solo se pinta con forma redonda.
 */
public class PanelRedondo extends JPanel {

    private Color colorFondo;
    private int radio;

    /**
     * Constructor: recibe el color y el redondeado del panel.
     */
    public PanelRedondo(Color colorFondo, int radio) {
        this.colorFondo = colorFondo;
        this.radio = radio;
        setOpaque(false);
        setLayout(null);
    }

    /**
     * Metodo que dibuja el fondo redondeado del panel.
     */
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(colorFondo);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), radio, radio);
        super.paintComponent(g);
    }
}
