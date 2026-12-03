/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.petcare360.servicio;

import com.petcare360.dao.MascotaDAO;
import com.petcare360.modelo.Mascota;
import java.util.List;

public class MascotaServicio {

    private final MascotaDAO mascotaDAO;

    public MascotaServicio() {
        mascotaDAO = new MascotaDAO();
    }

    // REGISTRAR
    public boolean registrar(Mascota mascota) {

        if (mascota == null) {
            return false;
        }

        if (mascota.getIdPropietario() <= 0) {
            return false;
        }

        if (mascota.getNombre() == null
                || mascota.getNombre().trim().isEmpty()) {
            return false;
        }

        if (mascota.getEspecie() == null
                || mascota.getEspecie().trim().isEmpty()) {
            return false;
        }

        if (mascota.getPeso() < 0) {
            return false;
        }

        return mascotaDAO.registrar(mascota);
    }

    // LISTAR
    public List<Mascota> listar() {
        return mascotaDAO.listar();
    }

    // BUSCAR
    public Mascota buscarPorId(int id) {

        if (id <= 0) {
            return null;
        }

        return mascotaDAO.buscarPorId(id);
    }

    // MODIFICAR
    public boolean actualizar(Mascota mascota) {

        if (mascota == null || mascota.getIdMascota() <= 0) {
            return false;
        }

        if (mascota.getNombre() == null
                || mascota.getNombre().trim().isEmpty()) {
            return false;
        }

        if (mascota.getEspecie() == null
                || mascota.getEspecie().trim().isEmpty()) {
            return false;
        }

        if (mascota.getPeso() < 0) {
            return false;
        }

        return mascotaDAO.actualizar(mascota);
    }

    // ELIMINAR
    public boolean eliminar(int id) {

        if (id <= 0) {
            return false;
        }

        return mascotaDAO.eliminar(id);
    }
}
