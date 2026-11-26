import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class ConexionTester extends JFrame {

    private JTextField txtUrl;
    private JTextField txtUsuario;
    private JPasswordField txtContrasena;
    private JTextArea txtResultado;
    private JButton btnProbar;

    public ConexionTester() {

        setTitle("ConexionTester - Prueba JDBC");
        setSize(550, 430);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        JPanel panelDatos = new JPanel(new GridLayout(4, 2, 10, 12));

        JLabel lblTitulo = new JLabel("Configuracion de conexion");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));

        txtUrl = new JTextField("jdbc:sqlite:inventario.db");
        txtUsuario = new JTextField();
        txtContrasena = new JPasswordField();

        panelDatos.add(new JLabel("URL de conexion:"));
        panelDatos.add(txtUrl);

        panelDatos.add(new JLabel("Usuario:"));
        panelDatos.add(txtUsuario);

        panelDatos.add(new JLabel("Contrasena:"));
        panelDatos.add(txtContrasena);

        btnProbar = new JButton("Probar conexion");
        panelDatos.add(new JLabel("Accion:"));
        panelDatos.add(btnProbar);

        txtResultado = new JTextArea(8, 30);
        txtResultado.setEditable(false);
        txtResultado.setLineWrap(true);
        txtResultado.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(txtResultado);
        scroll.setBorder(
            BorderFactory.createTitledBorder("Resultado de la prueba")
        );

        JPanel panelTitulo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelTitulo.add(lblTitulo);

        panelPrincipal.add(panelTitulo, BorderLayout.NORTH);
        panelPrincipal.add(panelDatos, BorderLayout.CENTER);
        panelPrincipal.add(scroll, BorderLayout.SOUTH);

        add(panelPrincipal);

        btnProbar.addActionListener(e -> validarConexion());
    }

    private void validarConexion() {

        String url = txtUrl.getText().trim();
        String usuario = txtUsuario.getText().trim();
        String contrasena = new String(txtContrasena.getPassword());

        if (url.isEmpty()) {
            txtResultado.setForeground(Color.RED);
            txtResultado.setText("Error: ingrese la URL de conexion.");
            return;
        }

        try {

            ConexionBD conexion = new ConexionBD(
                url, usuario, contrasena
            );

            conexion.probarConexion();

            txtResultado.setForeground(new Color(0, 128, 0));
            txtResultado.setText(
                "CONEXION EXITOSA\n\n" +
                "La conexion con la base de datos se establecio correctamente.\n" +
                "Los recursos fueron cerrados automaticamente."
            );

        } catch (ClassNotFoundException e) {

            txtResultado.setForeground(Color.RED);
            txtResultado.setText(
                "ERROR: No se encontro el controlador JDBC.\n\n" +
                "Detalle tecnico: " + e.getMessage()
            );

        } catch (SQLException e) {

            txtResultado.setForeground(Color.RED);
            txtResultado.setText(
                "FALLO DE CONEXION\n\n" +
                "No fue posible conectar con la base de datos.\n\n" +
                "Detalle tecnico: " + e.getMessage()
            );

        } catch (Exception e) {

            txtResultado.setForeground(Color.RED);
            txtResultado.setText(
                "ERROR INESPERADO\n\n" + e.getMessage()
            );
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            ConexionTester ventana = new ConexionTester();
            ventana.setVisible(true);
        });
    }
}
