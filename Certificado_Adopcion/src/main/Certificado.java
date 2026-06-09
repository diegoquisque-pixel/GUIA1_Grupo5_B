package main;

import javax.swing.*;
import java.awt.*;

public class Certificado extends JFrame {

    public JTextField txtOtorgadoA, txtPorAdopcionDe, txtNombre, txtEspecieRaza, txtEdad, txtColorActitud, txtFecha;
    public JButton btnGuardar;

    public Certificado() {
        setTitle("TIER Certificado de Adopción");
        setSize(865, 580);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblFondo = new JLabel();
        lblFondo.setBounds(0, 0, 850, 540);
        cargarImagenDirecta(lblFondo, "src/Imagenes/Fondo_Tier.png", 850, 540);

        JLabel lblTitulo = new JLabel("Certificado de Adopcion", SwingConstants.CENTER);
        lblTitulo.setBounds(100, 55, 650, 60);
        lblTitulo.setFont(EstiloCertificado.FUENTE_TITULO);
        lblTitulo.setForeground(EstiloCertificado.TEXTO_NEGRO);
        lblFondo.add(lblTitulo);

        JLabel lblOtorgado = new JLabel("Orgado a :");
        lblOtorgado.setBounds(260, 150, 100, 25);
        lblOtorgado.setFont(EstiloCertificado.FUENTE_ETIQUETAS);
        lblOtorgado.setForeground(EstiloCertificado.TEXTO_NEGRO);
        lblFondo.add(lblOtorgado);

        JLabel lblPorAdopcion = new JLabel("Por la Adopcion de:");
        lblPorAdopcion.setBounds(580, 150, 180, 25);
        lblPorAdopcion.setFont(EstiloCertificado.FUENTE_ETIQUETAS);
        lblPorAdopcion.setForeground(EstiloCertificado.TEXTO_NEGRO);
        lblFondo.add(lblPorAdopcion);

        txtOtorgadoA = crearCampoTexto(140, 180, 270, 35);
        lblFondo.add(txtOtorgadoA);
        
        txtPorAdopcionDe = crearCampoTexto(500, 180, 270, 35);
        lblFondo.add(txtPorAdopcionDe);

        JLabel icnPatita = new JLabel();
        icnPatita.setBounds(140, 250, 22, 22);
        cargarImagenDirecta(icnPatita, "src/Imagenes/Patita_Tier.png", 22, 22);
        lblFondo.add(icnPatita);
        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(170, 250, 90, 25);
        lblNombre.setFont(EstiloCertificado.FUENTE_ETIQUETAS);
        lblNombre.setForeground(EstiloCertificado.TEXTO_NEGRO);
        lblFondo.add(lblNombre);
        txtNombre = crearCampoLinea(250, 250, 180, 25);
        lblFondo.add(txtNombre);

        JLabel icnGato = new JLabel();
        icnGato.setBounds(450, 250, 22, 22);
        cargarImagenDirecta(icnGato, "src/Imagenes/Gato_Tier.png", 22, 22);
        lblFondo.add(icnGato);
        JLabel lblEspecie = new JLabel("Especie/Raza:");
        lblEspecie.setBounds(480, 250, 130, 25);
        lblEspecie.setFont(EstiloCertificado.FUENTE_ETIQUETAS);
        lblEspecie.setForeground(EstiloCertificado.TEXTO_NEGRO);
        lblFondo.add(lblEspecie);
        txtEspecieRaza = crearCampoLinea(610, 250, 160, 25);
        lblFondo.add(txtEspecieRaza);



        JLabel icnPerrito = new JLabel();
        icnPerrito.setBounds(140, 290, 22, 22);
        cargarImagenDirecta(icnPerrito, "src/Imagenes/Perrito_Tier.png", 22, 22);
        lblFondo.add(icnPerrito);
        JLabel lblColor = new JLabel("Color/Actitud:");
        lblColor.setBounds(170, 290, 130, 25);
        lblColor.setFont(EstiloCertificado.FUENTE_ETIQUETAS);
        lblColor.setForeground(EstiloCertificado.TEXTO_NEGRO);
        lblFondo.add(lblColor);
        txtColorActitud = crearCampoLinea(300, 290, 330, 25);
        lblFondo.add(txtColorActitud);

        JLabel icnCarpeta = new JLabel();
        icnCarpeta.setBounds(650, 290, 22, 22);
        cargarImagenDirecta(icnCarpeta, "src/Imagenes/Carpeta_Tier.png", 22, 22);
        lblFondo.add(icnCarpeta);
        JLabel lblEdad = new JLabel("Edad: ");
        lblEdad.setBounds(680, 290, 60, 25);
        lblEdad.setFont(EstiloCertificado.FUENTE_ETIQUETAS);
        lblEdad.setForeground(EstiloCertificado.TEXTO_NEGRO);
        lblFondo.add(lblEdad);
        txtEdad = crearCampoLinea(730, 290, 40, 25);
        lblFondo.add(txtEdad);

        JLabel icnCalendario = new JLabel();
        icnCalendario.setBounds(140, 330, 22, 22);
        cargarImagenDirecta(icnCalendario, "src/Imagenes/Calendario_Tier.png", 22, 22);
        lblFondo.add(icnCalendario);
        JLabel lblFecha = new JLabel("Fecha de adopcion:");
        lblFecha.setBounds(170, 330, 180, 25);
        lblFecha.setFont(EstiloCertificado.FUENTE_ETIQUETAS);
        lblFecha.setForeground(EstiloCertificado.TEXTO_NEGRO);
        lblFondo.add(lblFecha);
        txtFecha = crearCampoLinea(340, 330, 290, 25);
        lblFondo.add(txtFecha);

        String textoLetraAcuerdo = "\"Este certificado confirma que [Nombre de la Mascota] ha encontrado un hogar amoroso y permanente con [Nombre del Adoptante]. Juntos prometen cuidarse mutuamente con carino, respeto y felicidad.\"";
        JLabel lblCertificación = new JLabel("<html><center>" + textoLetraAcuerdo + "</center></html>", SwingConstants.CENTER);
        lblCertificación.setBounds(120, 380, 620, 45);
        lblCertificación.setFont(EstiloCertificado.FUENTE_CERTIFICACION);
        lblCertificación.setForeground(EstiloCertificado.TEXTO_NEGRO);
        lblFondo.add(lblCertificación);

        JLabel lblFirmaAdoptante = new JLabel("Firma del adoptante", SwingConstants.CENTER);
        lblFirmaAdoptante.setBounds(220, 460, 180, 20);
        lblFirmaAdoptante.setFont(EstiloCertificado.FUENTE_ETIQUETAS);
        lblFirmaAdoptante.setForeground(EstiloCertificado.TEXTO_FIRMAS);
        lblFondo.add(lblFirmaAdoptante);

        JLabel lblFirmaRefugio = new JLabel("Firma del refugio", SwingConstants.CENTER);
        lblFirmaRefugio.setBounds(540, 460, 180, 20);
        lblFirmaRefugio.setFont(EstiloCertificado.FUENTE_ETIQUETAS);
        lblFirmaRefugio.setForeground(EstiloCertificado.TEXTO_FIRMAS);
        lblFondo.add(lblFirmaRefugio);
        lblFondo.add(crearLineaFirma(210, 455, 200));
        lblFondo.add(crearLineaFirma(530, 455, 200));

        JLabel icnSello = new JLabel();
        icnSello.setBounds(115, 430, 75, 75);
        cargarImagenDirecta(icnSello, "src/Imagenes/Sello_Tier.png", 75, 75);
        lblFondo.add(icnSello);

        add(lblFondo);

    }


    private JTextField crearCampoTexto(int x, int y, int w, int h) {
        JTextField campo = new JTextField();
        campo.setBounds(x, y, w, h);
        campo.setFont(EstiloCertificado.FUENTE_CAMPOS);
        campo.setForeground(EstiloCertificado.TEXTO_NEGRO);
        campo.setHorizontalAlignment(JTextField.CENTER);
        campo.setBorder(null);
        campo.setOpaque(false);

        return campo;
    }

    private JTextField crearCampoLinea(int x, int y, int w, int h) {
        JTextField campo = new JTextField();
        campo.setBounds(x, y, w, h);
        campo.setFont(EstiloCertificado.FUENTE_CAMPOS);
        campo.setForeground(EstiloCertificado.TEXTO_NEGRO);
        campo.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, EstiloCertificado.LINEAS_Y_BANDERINES));
        campo.setOpaque(false);
        return campo;
    }

    private JComponent crearLineaFirma(int x, int y, int ancho) {
        JSeparator linea = new JSeparator();
        linea.setBounds(x, y, ancho, 2);
        linea.setForeground(EstiloCertificado.LINEAS_Y_BANDERINES);
        return linea;
    }

    private void cargarImagenDirecta(JLabel label, String ruta, int w, int h) {

        try {
            ImageIcon iconoOriginal = new ImageIcon(ruta);
            if (iconoOriginal.getImageLoadStatus() == MediaTracker.COMPLETE) {
                Image img = iconoOriginal.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
                label.setIcon(new ImageIcon(img));
            } else {
                System.out.println("No se pudo leer la imagen en:" + ruta);
}
} catch (Exception e) {
            System.out.println("Error en gráfico: " + e.getMessage());
        }

    }
}

