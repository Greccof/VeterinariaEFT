/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author grecco
 */
public class Gato extends Mascota {
    private boolean esInterior;

    public Gato(int idMascota, String nombre, int edad, int idDueno, boolean esInterior) {
        super(idMascota, nombre, edad, idDueno);
        this.esInterior = esInterior;
    }

    public boolean isEsInterior() {
        return esInterior;
    }

    @Override
    public String getTipo() {
        return "Gato";
    }

    @Override
    public int calcularCostoConsulta() {
        if (esInterior) {
            return 12000;
        } else {
            return 15000;
        }
    }
}
