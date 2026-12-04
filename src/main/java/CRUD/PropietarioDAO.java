/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CRUD;

import BdConexion.Conexion;
import ModeloPadre.Propietario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PropietarioDAO {

    // CONVERTIR FILA DE LA BD EN OBJETO PROPIETARIO
    private Propietario mapear(ResultSet rs) throws SQLException {
        Propietario p = new Propietario();
        p.setIdPropietario(rs.getInt("id_propietario"));
        p.setNombre(rs.getString("nombre"));
        p.setTelefono(rs.getString("telefono"));
        p.setCorreo(rs.getString("correo"));
        p.setDireccion(rs.getString("direccion"));
        p.setEstado(rs.getBoolean("estado"));
        return p;
    }

    // REGISTRAR (recibe datos sueltos, antes estaba en el Servicio)
    public boolean registrar(String nombre, String telefono,
            String correo, String direccion) {

        if (nombre == null || nombre.trim().isEmpty()) {
            return false;
        }

        Propietario propietario = new Propietario(
                nombre.trim(), telefono, correo, direccion);

        return registrar(propietario);
    }

    // REGISTRAR (recibe el objeto completo)
    public boolean registrar(Propietario propietario) {

        if (propietario == null
                || propietario.getNombre() == null
                || propietario.getNombre().trim().isEmpty()) {
            return false;
        }

        String sql = "INSERT INTO propietarios "
                + "(nombre, telefono, correo, direccion, estado) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = Conexion.conectar(); PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setString(1, propietario.getNombre());
            consulta.setString(2, propietario.getTelefono());
            consulta.setString(3, propietario.getCorreo());
            consulta.setString(4, propietario.getDireccion());
            consulta.setBoolean(5, propietario.isEstado());

            return consulta.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al registrar: " + e.getMessage());
            return false;
        }
    }

    // LISTAR
    public List<Propietario> listar() {

        List<Propietario> lista = new ArrayList<>();
        String sql = "SELECT * FROM propietarios ORDER BY id_propietario";

        try (Connection conexion = Conexion.conectar(); PreparedStatement consulta = conexion.prepareStatement(sql); ResultSet resultado = consulta.executeQuery()) {

            while (resultado.next()) {
                lista.add(mapear(resultado));
            }

        } catch (SQLException e) {
            System.out.println("Error al listar: " + e.getMessage());
        }

        return lista;
    }

    // BUSCAR POR ID
    public Propietario buscarPorId(int id) {

        if (id <= 0) {
            return null;
        }

        String sql = "SELECT * FROM propietarios WHERE id_propietario = ?";

        try (Connection conexion = Conexion.conectar(); PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setInt(1, id);

            try (ResultSet resultado = consulta.executeQuery()) {
                if (resultado.next()) {
                    return mapear(resultado);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar: " + e.getMessage());
        }

        return null;
    }

    // ACTUALIZAR
    public boolean actualizar(Propietario propietario) {

        if (propietario == null || propietario.getIdPropietario() <= 0) {
            return false;
        }

        String sql = "UPDATE propietarios SET nombre=?, telefono=?, "
                + "correo=?, direccion=?, estado=? "
                + "WHERE id_propietario=?";

        try (Connection conexion = Conexion.conectar(); PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setString(1, propietario.getNombre());
            consulta.setString(2, propietario.getTelefono());
            consulta.setString(3, propietario.getCorreo());
            consulta.setString(4, propietario.getDireccion());
            consulta.setBoolean(5, propietario.isEstado());
            consulta.setInt(6, propietario.getIdPropietario());

            return consulta.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar: " + e.getMessage());
            return false;
        }
    }

    // ELIMINAR
    public boolean eliminar(int id) {

        if (id <= 0) {
            return false;
        }

        String sql = "DELETE FROM propietarios WHERE id_propietario=?";

        try (Connection conexion = Conexion.conectar(); PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setInt(1, id);
            return consulta.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar: " + e.getMessage());
            return false;
        }
    }
}
