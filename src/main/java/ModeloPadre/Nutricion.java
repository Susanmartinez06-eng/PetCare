/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ModeloPadre;

import java.sql.Date;

/**
 *
 * @author amy10
 */
public class Nutricion {
     private int idNutricion;
    private int idMascota;
    private int idVeterinario;
    private String tipoAlimentacion;
    private String cantidadDiaria;
    private String objetivo;
    private Date fechaInicio;
    private Date fechaFin;

    public int getIdNutricion() {
        return idNutricion;
    }

    public void setIdNutricion(int idNutricion) {
        this.idNutricion = idNutricion;
    }

    public int getIdMascota() {
        return idMascota;
    }

    public void setIdMascota(int idMascota) {
        this.idMascota = idMascota;
    }

    public int getIdVeterinario() {
        return idVeterinario;
    }

    public void setIdVeterinario(int idVeterinario) {
        this.idVeterinario = idVeterinario;
    }

    public String getTipoAlimentacion() {
        return tipoAlimentacion;
    }

    public void setTipoAlimentacion(String tipoAlimentacion) {
        this.tipoAlimentacion = tipoAlimentacion;
    }

    public String getCantidadDiaria() {
        return cantidadDiaria;
    }

    public void setCantidadDiaria(String cantidadDiaria) {
        this.cantidadDiaria = cantidadDiaria;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public void setObjetivo(String objetivo) {
        this.objetivo = objetivo;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }
    
}
