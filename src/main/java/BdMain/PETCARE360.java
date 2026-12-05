/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package BdMain;

import BdConexion.Conexion;
import Formularios.InicioSesion;
import java.sql.Connection;
import javax.swing.JOptionPane;

/**
 *
 * @author Dell Optiplex 7050
 */
public class PETCARE360 {

    public static void main(String[] args) {

           java.awt.EventQueue.invokeLater(() -> {
            InicioSesion login = new InicioSesion();
            login.setLocationRelativeTo(null);
            login.setVisible(true);
        });
        
       try (Connection c = Conexion.conectar()) {
           JOptionPane.showMessageDialog(null, "Conexion exitosa a la base de datos");     
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al conectar: " + e.getMessage());     
        }
    }
    
}
