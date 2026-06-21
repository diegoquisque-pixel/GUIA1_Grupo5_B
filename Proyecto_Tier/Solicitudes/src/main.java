



public class main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
           
            
                solicitud ventana = new solicitud();
                ventana.setLocationRelativeTo(null);
                ventana.setVisible(true);        
            }
        });
    }
}