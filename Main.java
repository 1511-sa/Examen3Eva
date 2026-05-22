/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.examen3eva;

/**
 *
 * @author santiago.guerrero1
 */

import java.util.ArrayList;
import java.util.Scanner;


import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // Crear 2 objetos Coche
        Coche coche1 = new Coche("Toyota", "Corolla", 2022, 45.0, 5);
        Coche coche2 = new Coche("Ford", "Focus", 2020, 38.5, 4);

        // Crear 2 objetos Motocicleta
        Motocicleta moto1 = new Motocicleta("Yamaha", "MT-07", 2021, 30.0, false);
        Motocicleta moto2 = new Motocicleta("Honda", "CB500F", 2023, 27.5, true);

        // Guardar todos en un ArrayList de tipo Vehiculo (Polimorfismo)
        ArrayList<Vehiculo> flota = new ArrayList<>();
        flota.add(coche1);
        flota.add(coche2);
        flota.add(moto1);
        flota.add(moto2);
       

        // Recorrer la coleccion y mostrar informacion usando polimorfismo
        System.out.println("========== FLOTA DE VEHICULOS ==========\n");

        for (Vehiculo vehiculo : flota) {
            vehiculo.mostrarInformacion();
            System.out.println("-------------------\n");
        }
    }
}