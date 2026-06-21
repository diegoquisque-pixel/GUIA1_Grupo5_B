public class Main {

   
    public static void main(String[] args) {
         java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
           
            
                seguimiento ventana = new seguimiento();
                ventana.setLocationRelativeTo(null);
                ventana.setVisible(true);        
            }
        });
    }
}

        
    

   