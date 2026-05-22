/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.examen3eva;

/**
 *
 * @author santiago.guerrero1
 */
public class Motocicleta extends Vehiculo {

    private boolean tieneMaletero;

    public Motocicleta(String marca, String modelo, int anio, double precioDia, boolean tieneMaletero) {
        super(marca, modelo, anio, precioDia);
        this.tieneMaletero = tieneMaletero;
    }

    public boolean isTieneMaletero()               { return tieneMaletero; }
    public void setTieneMaletero(boolean maletero) { this.tieneMaletero = maletero; }

    @Override
    public String toString() {
        return "[MOTOCICLETA]\n" + super.toString()
             + "\nMaletero: " + (tieneMaletero ? "Si" : "No");
    }

    @Override
    public void mostrarInformacion() {
        System.out.println(toString());
    }
}

   