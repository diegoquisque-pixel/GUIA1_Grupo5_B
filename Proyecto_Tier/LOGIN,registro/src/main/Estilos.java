package main;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.border.LineBorder;

/**
 * Colores, fuentes y metodos de diseno usados en todo el proyecto.
 * El estilo es rectangular y uniforme, sin imagenes circulares.
 */
public class Estilos {
    public static final Color ROSADO = new Color(241, 168, 174);
    public static final Color ROSADO_CLARO = new Color(248, 202, 210);
    public static final Color CELESTE = new Color(200, 219, 229);
    public static final Color CELESTE_OSCURO = new Color(159, 197, 214);
    public static final Color BEIGE = new Color(245, 240, 215);
    public static final Color CAFE = new Color(199, 126, 45);
    public static final Color BLANCO = Color.WHITE;
    public static final Color FONDO = new Color(255, 250, 245);
    public static final Color TEXTO = new Color(55, 55, 55);
    public static final Color BORDE = new Color(183, 202, 211);
    public static final Color ERROR = new Color(185, 65, 65);

    public static Font letra(int tamano) {
        return new Font("Arial", Font.PLAIN, tamano);
    }

    public static Font letraNegrita(int tamano) {
        return new Font("Arial", Font.BOLD, tamano);
    }

    public static void aplicarFondo(JPanel panel) {
        panel.setLayout(null);
        panel.setBackground(FONDO);
    }

    public static void aplicarPanel(JPanel panel) {
        panel.setLayout(null);
        panel.setBackground(BLANCO);
        panel.setBorder(new LineBorder(BORDE, 2, false));
    }

    public static void aplicarBotonPrincipal(JButton boton) {
        boton.setBackground(CELESTE);
        boton.setForeground(TEXTO);
        boton.setFont(letraNegrita(13));
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setBorder(BorderFactory.createLineBorder(CELESTE_OSCURO, 2, false));
    }

    public static void aplicarBotonSecundario(JButton boton) {
        boton.setBackground(BEIGE);
        boton.setForeground(TEXTO);
        boton.setFont(letraNegrita(13));
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setBorder(BorderFactory.createLineBorder(CAFE, 2, false));
    }

    public static void aplicarBotonPeligro(JButton boton) {
        boton.setBackground(ROSADO_CLARO);
        boton.setForeground(TEXTO);
        boton.setFont(letraNegrita(13));
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setBorder(BorderFactory.createLineBorder(ROSADO, 2, false));
    }

    public static void aplicarCampo(JTextField campo) {
        campo.setFont(letra(13));
        campo.setBorder(BorderFactory.createLineBorder(BORDE, 1, false));
    }

    public static void aplicarCampoPassword(JPasswordField campo) {
        campo.setFont(letra(13));
        campo.setBorder(BorderFactory.createLineBorder(BORDE, 1, false));
    }

    public static void aplicarTabla(JTable tabla) {
        tabla.setRowHeight(28);
        tabla.setFont(letra(12));
        tabla.getTableHeader().setFont(letraNegrita(12));
        tabla.getTableHeader().setBackground(CELESTE);
        tabla.setSelectionBackground(BEIGE);
        tabla.setGridColor(BORDE);
    }
}
