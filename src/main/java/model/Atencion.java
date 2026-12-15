/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author grecco
 */
import java.time.LocalDate;

public class Atencion {
    private int idAtencion;
    private LocalDate fecha;
    private String motivo;
    private int costo;
    private int idMascota;

    public Atencion(int idAtencion, LocalDate fecha, String motivo, int costo, int idMascota) {
        this.idAtencion = idAtencion;
        this.fecha = fecha;
        this.motivo = motivo;
        this.costo = costo;
        this.idMascota = idMascota;
    }

    public int getIdAtencion() {
        return idAtencion;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public String getMotivo() {
        return motivo;
    }

    public int getCosto() {
        return costo;
    }

    public int getIdMascota() {
        return idMascota;
    }
}
