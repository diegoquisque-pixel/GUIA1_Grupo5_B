package main;

import javax.swing.JOptionPane;

public class Controlador {

    private Marinos vista;

    public Controlador Marinos(Marinos vista) {
        this.vista = vista;

        this.vista.btnTiburones.addActionListener(e -> seleccionarMarino("Tiburones"));
        this.vista.btnBallenas.addActionListener(e -> seleccionarMarino("Ballenas"));
        this.vista.btnPeces.addActionListener(e -> seleccionarMarino("Peces"));
        this.vista.btnCrustaceos.addActionListener(e -> seleccionarMarino("Crustáceos"));
        this.vista.btnCefalopodos.addActionListener(e -> seleccionarMarino("Cefalópodos"));
        this.vista.btnTortugas.addActionListener(e -> seleccionarMarino("Tortugas"));
        return null;
    }

    private void seleccionarMarino(String categoria) {
        JOptionPane.showMessageDialog(null, "Abriendo la categoría:" + categoria);
    }
}
