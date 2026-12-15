/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author grecco
 */
public abstract class Mascota implements Cobrable {
    private int idMascota;
    private String nombre;
    private int edad;
    private int idDueno;

    public Mascota(int idMascota, String nombre, int edad, int idDueno) {
        this.idMascota = idMascota;
        this.nombre = nombre;
        this.edad = edad;
        this.idDueno = idDueno;
    }

    public abstract String getTipo();

    public int getIdMascota() {
        return idMascota;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public int getIdDueno() {
        return idDueno;
    }

    @Override
    public String toString() {
        return nombre;
    }
}