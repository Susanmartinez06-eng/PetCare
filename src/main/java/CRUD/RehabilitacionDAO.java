/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CRUD;
import BdConexion.Conexion;
import ModeloPadre.Rehabilitacion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author amy10
 */
public class RehabilitacionDAO {
     // REGISTRAR
    public boolean registrar(Rehabilitacion rehabilitacion) {

        String sql = "INSERT INTO rehabilitacion "
                + "(id_mascota, id_veterinario, tipo_sesion, "
                + "fecha_sesion, descripcion, progreso) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setInt(1, rehabilitacion.getIdMascota());
            consulta.setInt(2, rehabilitacion.getIdVeterinario());
            consulta.setString(3, rehabilitacion.getTipoSesion());
            consulta.setDate(4, rehabilitacion.getFechaSesion());
            consulta.setString(5, rehabilitacion.getDescripcion());
            consulta.setString(6, rehabilitacion.getProgreso());

            return consulta.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al registrar rehabilitación: " + e.getMessage());
            return false;
        }
    }

    // LISTAR
    public DefaultTableModel listar() {

        DefaultTableModel modelo = new DefaultTableModel();

        modelo.addColumn("ID");
        modelo.addColumn("Mascota");
        modelo.addColumn("Veterinario");
        modelo.addColumn("Tipo de sesión");
        modelo.addColumn("Fecha de sesión");
        modelo.addColumn("Descripción");
        modelo.addColumn("Progreso");

        String sql = "SELECT r.id_rehabilitacion, m.nombre AS mascota, "
                + "v.nombre AS veterinario, r.tipo_sesion, "
                + "r.fecha_sesion, r.descripcion, r.progreso "
                + "FROM rehabilitacion r "
                + "INNER JOIN mascotas m ON r.id_mascota = m.id_mascota "
                + "LEFT JOIN veterinarios v ON r.id_veterinario = v.id_veterinario "
                + "ORDER BY r.id_rehabilitacion";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement consulta = conexion.prepareStatement(sql);
             ResultSet resultado = consulta.executeQuery()) {

            while (resultado.next()) {

                Object[] fila = {
                    resultado.getInt("id_rehabilitacion"),
                    resultado.getString("mascota"),
                    resultado.getString("veterinario"),
                    resultado.getString("tipo_sesion"),
                    resultado.getDate("fecha_sesion"),
                    resultado.getString("descripcion"),
                    resultado.getString("progreso")
                };

                modelo.addRow(fila);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar rehabilitación: " + e.getMessage());
        }

        return modelo;
    }

    // ACTUALIZAR
    public boolean actualizar(Rehabilitacion rehabilitacion) {

        String sql = "UPDATE rehabilitacion SET "
                + "id_mascota=?, id_veterinario=?, tipo_sesion=?, "
                + "fecha_sesion=?, descripcion=?, progreso=? "
                + "WHERE id_rehabilitacion=?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setInt(1, rehabilitacion.getIdMascota());
            consulta.setInt(2, rehabilitacion.getIdVeterinario());
            consulta.setString(3, rehabilitacion.getTipoSesion());
            consulta.setDate(4, rehabilitacion.getFechaSesion());
            consulta.setString(5, rehabilitacion.getDescripcion());
            consulta.setString(6, rehabilitacion.getProgreso());
            consulta.setInt(7, rehabilitacion.getIdRehabilitacion());

            return consulta.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar rehabilitación: " + e.getMessage());
            return false;
        }
    }

    // ELIMINAR
    public boolean eliminar(int id) {

        String sql = "DELETE FROM rehabilitacion "
                + "WHERE id_rehabilitacion=?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setInt(1, id);

            return consulta.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar rehabilitación: " + e.getMessage());
            return false;
        }
    }
}
