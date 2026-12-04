/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CRUD;

import BdConexion.Conexion;
import ModeloPadre.Rol;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author amy10
 */
public class RolDAO {
    public List<Rol> listar() {

        List<Rol> lista = new ArrayList<>();

        String sql = "SELECT id_rol, nombre, descripcion FROM roles";

        try {
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Rol rol = new Rol();

                rol.setIdRol(rs.getInt("id_rol"));
                rol.setNombre(rs.getString("nombre"));
                rol.setDescripcion(rs.getString("descripcion"));

                lista.add(rol);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al listar roles: " + e.getMessage());
        }

        return lista;
    }
}
