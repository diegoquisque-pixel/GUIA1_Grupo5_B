



public class main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
           
            
                DatosMascotas ventana = new DatosMascotas();
                ventana.setLocationRelativeTo(null);
                ventana.setVisible(true);        
            }
        });
    }
}
