/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.examen3eva;

/**
 *
 * @author santiago.guerrero1
 */
public class Vehiculo {

    // Atributos privados (Encapsulamiento)
    private String marca;
    private String modelo;
    private int anio;
    private double precioDia;

    // Constructor completo
    public Vehiculo(String marca, String modelo, int anio, double precioDia) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.precioDia = precioDia;
    }

    // Getters
    public String getMarca()       { return marca; }
    public String getModelo()      { return modelo; }
    public int    getAnio()        { return anio; }
    public double getPrecioDia()   { return precioDia; }

    // Setters
    public void setMarca(String marca)         { this.marca = marca; }
    public void setModelo(String modelo)       { this.modelo = modelo; }
    public void setAnio(int anio)              { this.anio = anio; }
    public void setPrecioDia(double precioDia) { this.precioDia = precioDia; }

    // ── Nuevo: precio semanal ────────────────────────────────────────────────
    public double calcularPrecioSemanal() {
        return precioDia * 7;
    }

    // Método mostrarInformacion (sobreescrito en las subclases)
    public void mostrarInformacion() {
        System.out.println(toString());
    }

    // ── Nuevo: toString() ────────────────────────────────────────────────────
    @Override
    public String toString() {
        return "Marca: "           + marca
             + "\nModelo: "        + modelo
             + "\nAno: "           + anio
             + "\nPrecio/dia: "    + String.format("%.2f", precioDia) + "E"
             + "\nPrecio/semana: " + String.format("%.2f", calcularPrecioSemanal()) + "E";
    }
}