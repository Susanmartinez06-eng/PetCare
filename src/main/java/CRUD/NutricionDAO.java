/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CRUD;
import BdConexion.Conexion;
import ModeloPadre.Nutricion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author amy10
 */
public class NutricionDAO {
    public boolean registrar(Nutricion nutricion) {

        String sql = "INSERT INTO nutricion "
                + "(id_mascota, id_veterinario, tipo_alimentacion, "
                + "cantidad_diaria, objetivo, fecha_inicio, fecha_fin) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, nutricion.getIdMascota());
            ps.setInt(2, nutricion.getIdVeterinario());
            ps.setString(3, nutricion.getTipoAlimentacion());
            ps.setString(4, nutricion.getCantidadDiaria());
            ps.setString(5, nutricion.getObjetivo());
            ps.setDate(6, nutricion.getFechaInicio());
            ps.setDate(7, nutricion.getFechaFin());

            ps.executeUpdate();

            return true;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Error al registrar nutrición: " + e.getMessage());
            return false;
        }
    }

    public DefaultTableModel listar() {

        DefaultTableModel modelo = new DefaultTableModel(
                new String[]{
                    "ID", "Mascota", "Veterinario",
                    "Tipo de alimentación", "Cantidad diaria",
                    "Fecha de inicio", "Fecha de fin", "Objetivo"
                }, 0) {

            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        String sql = "SELECT n.id_nutricion, m.nombre AS mascota, "
                + "v.nombre AS veterinario, n.tipo_alimentacion, "
                + "n.cantidad_diaria, n.fecha_inicio, n.fecha_fin, "
                + "n.objetivo "
                + "FROM nutricion n "
                + "INNER JOIN mascotas m ON n.id_mascota = m.id_mascota "
                + "LEFT JOIN veterinarios v "
                + "ON n.id_veterinario = v.id_veterinario";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Object[] fila = {
                    rs.getInt("id_nutricion"),
                    rs.getString("mascota"),
                    rs.getString("veterinario"),
                    rs.getString("tipo_alimentacion"),
                    rs.getString("cantidad_diaria"),
                    rs.getDate("fecha_inicio"),
                    rs.getDate("fecha_fin"),
                    rs.getString("objetivo")
                };

                modelo.addRow(fila);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Error al mostrar nutrición: " + e.getMessage());
        }

        return modelo;
    }

    public boolean actualizar(Nutricion nutricion) {

        String sql = "UPDATE nutricion SET "
                + "id_mascota = ?, id_veterinario = ?, "
                + "tipo_alimentacion = ?, cantidad_diaria = ?, "
                + "objetivo = ?, fecha_inicio = ?, fecha_fin = ? "
                + "WHERE id_nutricion = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, nutricion.getIdMascota());
            ps.setInt(2, nutricion.getIdVeterinario());
            ps.setString(3, nutricion.getTipoAlimentacion());
            ps.setString(4, nutricion.getCantidadDiaria());
            ps.setString(5, nutricion.getObjetivo());
            ps.setDate(6, nutricion.getFechaInicio());
            ps.setDate(7, nutricion.getFechaFin());
            ps.setInt(8, nutricion.getIdNutricion());

            ps.executeUpdate();

            return true;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Error al actualizar nutrición: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int idNutricion) {

        String sql = "DELETE FROM nutricion WHERE id_nutricion = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idNutricion);

            ps.executeUpdate();

            return true;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Error al eliminar nutrición: " + e.getMessage());
            return false;
        }
    }
}
