/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CRUD;
import BdConexion.Conexion;
import ModeloPadre.Veterinario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author amy10
 */
public class VeterinarioDAO {
     // CONVERTIR FILA DE LA BD EN OBJETO VETERINARIO
    private Veterinario mapear(ResultSet rs) throws SQLException {

        Veterinario v = new Veterinario();

        v.setIdVeterinario(rs.getInt("id_veterinario"));
        v.setIdUsuario(rs.getInt("id_usuario"));
        v.setNombre(rs.getString("nombre"));
        v.setEspecialidad(rs.getString("especialidad"));
        v.setTelefono(rs.getString("telefono"));
        v.setEstado(rs.getBoolean("estado"));

        return v;
    }

    // REGISTRAR
    public boolean registrar(Veterinario veterinario) {

        String sql = "INSERT INTO veterinarios "
                + "(id_usuario, nombre, especialidad, telefono, estado) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setInt(1, veterinario.getIdUsuario());
            consulta.setString(2, veterinario.getNombre());
            consulta.setString(3, veterinario.getEspecialidad());
            consulta.setString(4, veterinario.getTelefono());
            consulta.setBoolean(5, veterinario.isEstado());

            return consulta.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al registrar veterinario: " + e.getMessage());
            return false;
        }
    }

    // LISTAR
    public List<Veterinario> listar() {

        List<Veterinario> lista = new ArrayList<>();

        String sql = "SELECT * FROM veterinarios ORDER BY id_veterinario";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement consulta = conexion.prepareStatement(sql);
             ResultSet resultado = consulta.executeQuery()) {

            while (resultado.next()) {
                lista.add(mapear(resultado));
            }

        } catch (SQLException e) {
            System.out.println("Error al listar veterinarios: " + e.getMessage());
        }

        return lista;
    }

    // BUSCAR POR ID
    public Veterinario buscarPorId(int id) {

        if (id <= 0) {
            return null;
        }

        String sql = "SELECT * FROM veterinarios "
                + "WHERE id_veterinario = ?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setInt(1, id);

            try (ResultSet resultado = consulta.executeQuery()) {

                if (resultado.next()) {
                    return mapear(resultado);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar veterinario: " + e.getMessage());
        }

        return null;
    }

    // MODIFICAR
    public boolean actualizar(Veterinario veterinario) {

        if (veterinario.getIdVeterinario() <= 0) {
            return false;
        }

        String sql = "UPDATE veterinarios SET "
                + "id_usuario=?, nombre=?, especialidad=?, telefono=?, estado=? "
                + "WHERE id_veterinario=?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setInt(1, veterinario.getIdUsuario());
            consulta.setString(2, veterinario.getNombre());
            consulta.setString(3, veterinario.getEspecialidad());
            consulta.setString(4, veterinario.getTelefono());
            consulta.setBoolean(5, veterinario.isEstado());
            consulta.setInt(6, veterinario.getIdVeterinario());

            return consulta.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al modificar veterinario: " + e.getMessage());
            return false;
        }
    }

    // ELIMINAR
    public boolean eliminar(int id) {

        if (id <= 0) {
            return false;
        }

        String sql = "DELETE FROM veterinarios "
                + "WHERE id_veterinario = ?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setInt(1, id);

            return consulta.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar veterinario: " + e.getMessage());
            return false;
        }
    }

    
}
