
package reptiles1;

/**
 *
 * @author kewin
 */
public class Reptiles1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
          java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
           
            
                Reptilesinterfaz ventana = new Reptilesinterfaz();
                ventana.setLocationRelativeTo(null);
                ventana.setVisible(true);        
            }
        });
    }
}

