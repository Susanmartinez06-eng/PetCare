/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.petcare360.servicio;

import com.petcare360.dao.PropietarioDAO;
import com.petcare360.modelo.Propietario;
import java.util.List;

public class PropietarioServicio {

    private final PropietarioDAO propietarioDAO;

    public PropietarioServicio() {
        propietarioDAO = new PropietarioDAO();
    }

    public boolean registrar(String nombre, String telefono,
            String correo, String direccion) {

        if (nombre == null || nombre.trim().isEmpty()) {
            return false;
        }

        Propietario propietario = new Propietario(
                nombre.trim(),
                telefono,
                correo,
                direccion
        );

        return propietarioDAO.registrar(propietario);
    }

    public List<Propietario> listar() {
        return propietarioDAO.listar();
    }

    public Propietario buscarPorId(int id) {
        if (id <= 0) {
            return null;
        }

        return propietarioDAO.buscarPorId(id);
    }

    public boolean actualizar(Propietario propietario) {
        if (propietario == null || propietario.getIdPropietario() <= 0) {
            return false;
        }

        return propietarioDAO.actualizar(propietario);
    }

    public boolean eliminar(int id) {
        if (id <= 0) {
            return false;
        }

        return propietarioDAO.eliminar(id);
    }
}
