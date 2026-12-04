/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CRUD;

import BdConexion.Conexion;
import ModeloPadre.Mascota;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class MascotaDAO {

    // VALIDACIÓN (antes estaba en el Servicio)
    private boolean esValida(Mascota m) {
        return m != null
                && m.getIdPropietario() > 0
                && m.getNombre() != null && !m.getNombre().trim().isEmpty()
                && m.getEspecie() != null && !m.getEspecie().trim().isEmpty()
                && m.getPeso() >= 0;
    }

    // CONVERTIR FILA DE LA BD EN OBJETO MASCOTA
    private Mascota mapear(ResultSet rs) throws SQLException {
        Mascota m = new Mascota();
        m.setIdMascota(rs.getInt("id_mascota"));
        m.setIdPropietario(rs.getInt("id_propietario"));
        m.setNombre(rs.getString("nombre"));
        m.setEspecie(rs.getString("especie"));
        m.setRaza(rs.getString("raza"));
        m.setSexo(rs.getString("sexo"));

        Date fecha = rs.getDate("fecha_nacimiento");
        if (fecha != null) {
            m.setFechaNacimiento(fecha.toLocalDate());
        }

        m.setPeso(rs.getDouble("peso"));
        m.setColor(rs.getString("color"));
        m.setObservaciones(rs.getString("observaciones"));
        m.setEstado(rs.getBoolean("estado"));
        return m;
    }

    // REGISTRAR
    public boolean registrar(Mascota mascota) {

        if (!esValida(mascota)) {
            return false;
        }

        String sql = "INSERT INTO mascotas "
                + "(id_propietario, nombre, especie, raza, sexo, "
                + "fecha_nacimiento, peso, color, observaciones, estado) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conexion = Conexion.conectar(); PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setInt(1, mascota.getIdPropietario());
            consulta.setString(2, mascota.getNombre());
            consulta.setString(3, mascota.getEspecie());
            consulta.setString(4, mascota.getRaza());
            consulta.setString(5, mascota.getSexo());
            consulta.setDate(6, mascota.getFechaNacimiento() != null
                    ? Date.valueOf(mascota.getFechaNacimiento()) : null);
            consulta.setDouble(7, mascota.getPeso());
            consulta.setString(8, mascota.getColor());
            consulta.setString(9, mascota.getObservaciones());
            consulta.setBoolean(10, mascota.isEstado());

            return consulta.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al registrar mascota: " + e.getMessage());
            return false;
        }
    }

    // LISTAR
    public List<Mascota> listar() {

        List<Mascota> lista = new ArrayList<>();
        String sql = "SELECT * FROM mascotas ORDER BY id_mascota";

        try (Connection conexion = Conexion.conectar(); PreparedStatement consulta = conexion.prepareStatement(sql); ResultSet resultado = consulta.executeQuery()) {

            while (resultado.next()) {
                lista.add(mapear(resultado));
            }

        } catch (SQLException e) {
            System.out.println("Error al listar mascotas: " + e.getMessage());
        }

        return lista;
    }

    // BUSCAR POR ID
    public Mascota buscarPorId(int id) {

        if (id <= 0) {
            return null;
        }

        String sql = "SELECT * FROM mascotas WHERE id_mascota = ?";

        try (Connection conexion = Conexion.conectar(); PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setInt(1, id);

            try (ResultSet resultado = consulta.executeQuery()) {
                if (resultado.next()) {
                    return mapear(resultado);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar mascota: " + e.getMessage());
        }

        return null;
    }

    // MODIFICAR
    public boolean actualizar(Mascota mascota) {

        if (!esValida(mascota) || mascota.getIdMascota() <= 0) {
            return false;
        }

        String sql = "UPDATE mascotas SET "
                + "id_propietario=?, nombre=?, especie=?, raza=?, sexo=?, "
                + "fecha_nacimiento=?, peso=?, color=?, observaciones=?, estado=? "
                + "WHERE id_mascota=?";

        try (Connection conexion = Conexion.conectar(); PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setInt(1, mascota.getIdPropietario());
            consulta.setString(2, mascota.getNombre());
            consulta.setString(3, mascota.getEspecie());
            consulta.setString(4, mascota.getRaza());
            consulta.setString(5, mascota.getSexo());
            consulta.setDate(6, mascota.getFechaNacimiento() != null
                    ? Date.valueOf(mascota.getFechaNacimiento()) : null);
            consulta.setDouble(7, mascota.getPeso());
            consulta.setString(8, mascota.getColor());
            consulta.setString(9, mascota.getObservaciones());
            consulta.setBoolean(10, mascota.isEstado());
            consulta.setInt(11, mascota.getIdMascota());

            return consulta.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al modificar mascota: " + e.getMessage());
            return false;
        }
    }

    // ELIMINAR
    public boolean eliminar(int id) {

        if (id <= 0) {
            return false;
        }

        String sql = "DELETE FROM mascotas WHERE id_mascota = ?";

        try (Connection conexion = Conexion.conectar(); PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setInt(1, id);
            return consulta.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar mascota: " + e.getMessage());
            return false;
        }
    }
}
