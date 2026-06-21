import java.sql.Connection;

public class pruebaconexion {

    public static void main(String[] args) {

        try {

            Connection con = Conexion.getConnection();

            if (con != null) {
                System.out.println("Conexion exitosa");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}