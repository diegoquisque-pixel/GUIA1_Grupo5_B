package main;

import javax.swing.*;
import java.awt.*;

public class AdopcionesInfo extends JFrame {

    public AdopcionesInfo() {
        setTitle("MacotasAdoptar Info de Adopción");
        setSize(850, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        getContentPane().setBackground(Color.decode("#f4eade"));

        JLabel lblLogo = new JLabel();
        lblLogo.setBounds(15, 10, 250, 65);
        cargarImagen(lblLogo, "src/Imagenes/Logo_Tier.png", 250, 65);
        add(lblLogo);

        JLabel lblBarra = new JLabel();
        lblBarra.setBounds(15, 85, 805, 40);
        cargarImagen(lblBarra, "src/Imagenes/Barra_Tier.png", 805, 40);
        add(lblBarra);

        JLabel lblFondoInfo = new JLabel();
        lblFondoInfo.setBounds(15, 145, 520, 390);
        lblFondoInfo.setLayout(null);
        cargarImagen(lblFondoInfo, "src/Imagenes/Info_Tier.png", 520, 390);

JLabel lblTitulol = new JLabel("qué es la adopción");
        lblTitulol.setBounds(30, 20, 460, 35);
        lblTitulol.setFont(new Font("Retro Mother", Font.PLAIN, 26));
        lblTitulol.setForeground(Color.decode("#acd1e4"));
        lblFondoInfo.add(lblTitulol);

        JTextArea txtInfo1 = crearAreaTexto(
                "La adopción es un proceso legal y social que permite a una persona o pareja asumir la "
                + "responsabilidad parental total, permanente e irrevocable de un menor de edad. Este acto "
                + "crea un vínculo filial y de parentesco legal que es completamente equivalente a la relación biológica.",
                30, 65, 460, 90
        );
        lblFondoInfo.add(txtInfo1);

        JLabel lblTitulo2 = new JLabel("qué necesitas para adoptar");
        lblTitulo2.setBounds(30, 165, 460, 35);
        lblTitulo2.setFont(new Font("Retro Mother", Font.PLAIN, 26));
        lblTitulo2.setForeground(Color.decode("#c87e2d"));
        lblFondoInfo.add(lblTitulo2);

        JTextArea txtInfo2 = crearAreaTexto(
                "Adoptar una mascota requiere ser mayor de edad, presentar tu documento de identidad y un "
                + "comprobante de domicilio reciente. También debes comprometerte a brindar cuidados veterinarios, "
                + "alimentación adecuada, espacio seguro y firmar un contrato de adopción o tenencia responsable.",
                30, 210, 460, 110
        );
        lblFondoInfo.add(txtInfo2);

        add(lblFondoInfo);

        JLabel lblFondoPasos = new JLabel();
        lblFondoPasos.setBounds(550, 145, 270, 390);
        lblFondoPasos.setLayout(null);
        cargarImagen(lblFondoPasos, "src/Imagenes/Pasos_Tier.png", 270, 390);

        JLabel lblTituloPasos = new JLabel("pasos");
        lblTituloPasos.setBounds(25, 20, 220, 35);
        lblTituloPasos.setFont(new Font("Retro Mother", Font.PLAIN, 26));
        lblTituloPasos.setForeground(Color.decode("#acd1e4"));
        lblFondoPasos.add(lblTituloPasos);

        JTextArea txtPasos = crearAreaTexto(
                "Elegir une mascote disponible\n"
                + "Completar la solicitud de adopción\n"
                + "Presentar documentos requeridos\n"
                + "Realizar entrevista o evaluación\n"
                + "Firmar el compromiso de adopción\n"
                + "Recibir la mascota\n"
                + "Seguimiento por parte de la fundación.",
                25, 65, 220, 300
        );

        lblFondoPasos.add(txtPasos);

        add(lblFondoPasos);
    }

    private JTextArea crearAreaTexto(String contenido, int x, int y, int w, int h) {
        JTextArea area = new JTextArea(contenido);
        area.setBounds(x, y, w, h);
        area.setFont(new Font("Letter for Learners Regular", Font.PLAIN, 18));
        area.setForeground(Color.BLACK);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setEditable(false);
        area.setOpaque(false);
        return area;
    }

    private void cargarImagen(JLabel label, String ruta, int w, int h) {
        try {
            ImageIcon iconoOriginal = new ImageIcon(ruta);
            if (iconoOriginal.getImageLoadStatus() == java.awt.MediaTracker.COMPLETE) {
                Image img = iconoOriginal.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
                label.setIcon(new ImageIcon(img));
            } else {
                System.out.println("No se encontró la imagen en: " + ruta);
            }
        } catch (Exception e) {
            System.out.println("Error gráfico:" + e.getMessage());
        }
    }
}
