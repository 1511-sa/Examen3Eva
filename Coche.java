/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.examen3eva;

/**
 *
 * @author santiago.guerrero1
 */
public class Coche extends Vehiculo {

    private int numeroPuertas;

    public Coche(String marca, String modelo, int anio, double precioDia, int numeroPuertas) {
        super(marca, modelo, anio, precioDia);
        this.numeroPuertas = numeroPuertas;
    }

    public int getNumeroPuertas()              { return numeroPuertas; }
    public void setNumeroPuertas(int puertas)  { this.numeroPuertas = puertas; }

    @Override
    public String toString() {
        return "[COCHE]\n" + super.toString()
             + "\nPuertas: " + numeroPuertas;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println(toString());
    }
}