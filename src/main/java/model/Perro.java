/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author grecco
 */
public class Perro extends Mascota {
    private String tamano;

    public Perro(int idMascota, String nombre, int edad, int idDueno, String tamano) {
        super(idMascota, nombre, edad, idDueno);
        this.tamano = tamano;
    }

    public String getTamano() {
        return tamano;
    }

    @Override
    public String getTipo() {
        return "Perro";
    }

    @Override
    public int calcularCostoConsulta() {
        if (tamano.equals("Pequeño")) {
            return 10000;
        } else if (tamano.equals("Mediano")) {
            return 15000;
        } else {
            return 20000;
        }
    }
}
