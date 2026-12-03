/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.petcare360.dao;

import com.petcare360.config.Conexion;
import com.petcare360.modelo.Mascota;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class MascotaDAO {

    // REGISTRAR MASCOTA
    public boolean registrar(Mascota mascota) {

        String sql = "INSERT INTO mascotas "
                + "(id_propietario, nombre, especie, raza, sexo, "
                + "fecha_nacimiento, peso, color, observaciones, estado) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setInt(1, mascota.getIdPropietario());
            consulta.setString(2, mascota.getNombre());
            consulta.setString(3, mascota.getEspecie());
            consulta.setString(4, mascota.getRaza());
            consulta.setString(5, mascota.getSexo());
            consulta.setDate(6, Date.valueOf(mascota.getFechaNacimiento()));
            consulta.setDouble(7, mascota.getPeso());
            consulta.setString(8, mascota.getColor());
            consulta.setString(9, mascota.getObservaciones());
            consulta.setBoolean(10, mascota.isEstado());

            return consulta.executeUpdate() > 0;

        } catch (SQLException | NullPointerException e) {
            System.out.println("Error al registrar mascota: " + e.getMessage());
            return false;
        }
    }

    // LISTAR MASCOTAS
    public List<Mascota> listar() {

        List<Mascota> lista = new ArrayList<>();

        String sql = "SELECT * FROM mascotas ORDER BY id_mascota";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement consulta = conexion.prepareStatement(sql);
             ResultSet resultado = consulta.executeQuery()) {

            while (resultado.next()) {

                Mascota mascota = new Mascota();

                mascota.setIdMascota(resultado.getInt("id_mascota"));
                mascota.setIdPropietario(resultado.getInt("id_propietario"));
                mascota.setNombre(resultado.getString("nombre"));
                mascota.setEspecie(resultado.getString("especie"));
                mascota.setRaza(resultado.getString("raza"));
                mascota.setSexo(resultado.getString("sexo"));

                Date fecha = resultado.getDate("fecha_nacimiento");

                if (fecha != null) {
                    mascota.setFechaNacimiento(fecha.toLocalDate());
                }

                mascota.setPeso(resultado.getDouble("peso"));
                mascota.setColor(resultado.getString("color"));
                mascota.setObservaciones(resultado.getString("observaciones"));
                mascota.setEstado(resultado.getBoolean("estado"));

                lista.add(mascota);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar mascotas: " + e.getMessage());
        }

        return lista;
    }

    // BUSCAR MASCOTA POR ID
    public Mascota buscarPorId(int id) {

        String sql = "SELECT * FROM mascotas WHERE id_mascota = ?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setInt(1, id);

            try (ResultSet resultado = consulta.executeQuery()) {

                if (resultado.next()) {

                    Mascota mascota = new Mascota();

                    mascota.setIdMascota(resultado.getInt("id_mascota"));
                    mascota.setIdPropietario(resultado.getInt("id_propietario"));
                    mascota.setNombre(resultado.getString("nombre"));
                    mascota.setEspecie(resultado.getString("especie"));
                    mascota.setRaza(resultado.getString("raza"));
                    mascota.setSexo(resultado.getString("sexo"));

                    Date fecha = resultado.getDate("fecha_nacimiento");

                    if (fecha != null) {
                        mascota.setFechaNacimiento(fecha.toLocalDate());
                    }

                    mascota.setPeso(resultado.getDouble("peso"));
                    mascota.setColor(resultado.getString("color"));
                    mascota.setObservaciones(resultado.getString("observaciones"));
                    mascota.setEstado(resultado.getBoolean("estado"));

                    return mascota;
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar mascota: " + e.getMessage());
        }

        return null;
    }

    // MODIFICAR MASCOTA
    public boolean actualizar(Mascota mascota) {

        String sql = "UPDATE mascotas SET "
                + "id_propietario=?, nombre=?, especie=?, raza=?, sexo=?, "
                + "fecha_nacimiento=?, peso=?, color=?, observaciones=?, estado=? "
                + "WHERE id_mascota=?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setInt(1, mascota.getIdPropietario());
            consulta.setString(2, mascota.getNombre());
            consulta.setString(3, mascota.getEspecie());
            consulta.setString(4, mascota.getRaza());
            consulta.setString(5, mascota.getSexo());
            consulta.setDate(6, Date.valueOf(mascota.getFechaNacimiento()));
            consulta.setDouble(7, mascota.getPeso());
            consulta.setString(8, mascota.getColor());
            consulta.setString(9, mascota.getObservaciones());
            consulta.setBoolean(10, mascota.isEstado());
            consulta.setInt(11, mascota.getIdMascota());

            return consulta.executeUpdate() > 0;

        } catch (SQLException | NullPointerException e) {
            System.out.println("Error al modificar mascota: " + e.getMessage());
            return false;
        }
    }

    // ELIMINAR MASCOTA
    public boolean eliminar(int id) {

        String sql = "DELETE FROM mascotas WHERE id_mascota = ?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setInt(1, id);

            return consulta.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar mascota: " + e.getMessage());
            return false;
        }
    }
}
