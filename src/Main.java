// Importes necesarios para la conexion
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

// Clase Main para la ejecucion del programa
public class Main {
    public static void main(String[] args) {
        // Creamos tres varias para la url donde estara la direccion de la base de datos
        String url = "jdbc:oracle:thin:@//localhost:1521/xe"; // Cambia según tu BD
        // El usurio de esa base de datos
        String usuario = "RIBERA";
        // La contraseña de la base de datos
        String contraseña = "ribera";


        // Un try-catch para intentar conectarnos a la base de datos
        try (Connection conn = DriverManager.getConnection(url, usuario, contraseña)){
            // Si conecta, mostramos un mensaje por consola
            System.out.println("Conexion exitosa");
        } catch (SQLException e) {
            // Si no se conecta, capturamos la excepcion
                e.printStackTrace();
        }
    }
}
