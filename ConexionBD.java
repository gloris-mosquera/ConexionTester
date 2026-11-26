import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private String url;
    private String usuario;
    private String contrasena;

    public ConexionBD(String url, String usuario, String contrasena) {
        this.url = url;
        this.usuario = usuario;
        this.contrasena = contrasena;
    }

    public void probarConexion() throws ClassNotFoundException, SQLException {

        Class.forName("org.sqlite.JDBC");

        try (Connection conexion = DriverManager.getConnection(url, usuario, contrasena)) {

            if (conexion != null && !conexion.isClosed()) {
                System.out.println("Conexion exitosa");
            }
        }
    }
}
