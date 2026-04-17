import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:oracle:thin:@//localhost:1521/xe"; // Cambia según tu BD
        String usuario = "RIBERA";
        String contraseña = "ribera";

        try (Connection conn = DriverManager.getConnection(url, usuario, contraseña)){
            System.out.println("Conexion exitosa");
        } catch (SQLException e) {
                e.printStackTrace();
        }
    }
}
