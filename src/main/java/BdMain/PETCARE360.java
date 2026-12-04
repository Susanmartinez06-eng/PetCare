/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package BdMain;

import BdConexion.Conexion;
import java.sql.Connection;
import javax.swing.JOptionPane;

/**
 *
 * @author Dell Optiplex 7050
 */
public class PETCARE360 {

    public static void main(String[] args) {

        /**System.out.println("================================");
        System.out.println("          PETCARE 360");
        System.out.println(" Sistema Integral Veterinario");
        System.out.println("================================");
        System.out.println("Proyecto iniciado correctamente.");*/
        
       try (Connection c = Conexion.conectar()) {
           JOptionPane.showMessageDialog(null, "Conexion exitosa a la base de datos");     
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al conectar: " + e.getMessage());     
        }
    }
    
}
