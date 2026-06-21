package Main; // Asegúrate de que este paquete coincida con la ubicación de tu archivo

import Main.PrincipalAd; // Import explícito para evitar confusiones
import javax.swing.JOptionPane;

public class Administrador {

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    // Crear y mostrar la ventana principal
                    PrincipalAd ventana = new PrincipalAd();
                    ventana.setLocationRelativeTo(null); // Centrar en pantalla
                    ventana.setVisible(true);
                    
                } catch (Exception e) {
                    // Si falla la conexión a BD u otro error crítico al iniciar
                    System.err.println("Error fatal al iniciar aplicación: " + e.getMessage());
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(null, 
                        "Error al iniciar el sistema:\n" + e.getMessage(), 
                        "Error Crítico", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }
}