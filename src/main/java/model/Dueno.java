/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author grecco
 */
public class Dueno {
    private int idDueno;
    private String nombre;
    private String telefono;
    private String email;

    public Dueno(int idDueno, String nombre, String telefono, String email) {
        this.idDueno = idDueno;
        this.nombre = nombre;
        this.telefono = telefono;
        this.email = email;
    }

    public int getIdDueno() {
        return idDueno;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
