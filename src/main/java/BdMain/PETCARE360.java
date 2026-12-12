
package BdMain;

import BdConexion.Conexion;
import Formularios.InicioSesion;
import java.sql.Connection;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class PETCARE360 {

    public static void main(String[] args) {

        try (Connection c = Conexion.conectar()) {

            if (c == null) {
                throw new Exception("No se pudo conectar a la base de datos.");
            }

            SwingUtilities.invokeLater(() -> {
                InicioSesion ventana = new InicioSesion();
                ventana.setLocationRelativeTo(null);
                ventana.setVisible(true);
            });

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                null,
                "Error al iniciar PETCARE 360:\n" + e.getMessage(),
                "Error de conexión",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
//jx