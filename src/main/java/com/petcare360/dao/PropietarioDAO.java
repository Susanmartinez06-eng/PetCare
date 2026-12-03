/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.petcare360.dao;

import com.petcare360.config.Conexion;
import com.petcare360.modelo.Propietario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PropietarioDAO {

    // REGISTRAR PROPIETARIO
    public boolean registrar(Propietario propietario) {

        String sql = "INSERT INTO propietarios "
                + "(nombre, telefono, correo, direccion, estado) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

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

    // MOSTRAR TODOS LOS PROPIETARIOS
    public List<Propietario> listar() {

        List<Propietario> lista = new ArrayList<>();

        String sql = "SELECT * FROM propietarios ORDER BY id_propietario";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement consulta = conexion.prepareStatement(sql);
             ResultSet resultado = consulta.executeQuery()) {

            while (resultado.next()) {

                Propietario propietario = new Propietario();

                propietario.setIdPropietario(
                        resultado.getInt("id_propietario"));

                propietario.setNombre(resultado.getString("nombre"));
                propietario.setTelefono(resultado.getString("telefono"));
                propietario.setCorreo(resultado.getString("correo"));
                propietario.setDireccion(resultado.getString("direccion"));
                propietario.setEstado(resultado.getBoolean("estado"));

                lista.add(propietario);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar: " + e.getMessage());
        }

        return lista;
    }

    // BUSCAR PROPIETARIO POR ID
    public Propietario buscarPorId(int id) {

        String sql = "SELECT * FROM propietarios WHERE id_propietario = ?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setInt(1, id);

            try (ResultSet resultado = consulta.executeQuery()) {

                if (resultado.next()) {

                    Propietario propietario = new Propietario();

                    propietario.setIdPropietario(
                            resultado.getInt("id_propietario"));

                    propietario.setNombre(resultado.getString("nombre"));
                    propietario.setTelefono(resultado.getString("telefono"));
                    propietario.setCorreo(resultado.getString("correo"));
                    propietario.setDireccion(resultado.getString("direccion"));
                    propietario.setEstado(resultado.getBoolean("estado"));

                    return propietario;
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar: " + e.getMessage());
        }

        return null;
    }

    // ACTUALIZAR PROPIETARIO
    public boolean actualizar(Propietario propietario) {

        String sql = "UPDATE propietarios SET nombre=?, telefono=?, "
                + "correo=?, direccion=?, estado=? "
                + "WHERE id_propietario=?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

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

    // ELIMINAR PROPIETARIO
    public boolean eliminar(int id) {

        String sql = "DELETE FROM propietarios WHERE id_propietario=?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setInt(1, id);

            return consulta.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar: " + e.getMessage());
            return false;
        }
    }
}
