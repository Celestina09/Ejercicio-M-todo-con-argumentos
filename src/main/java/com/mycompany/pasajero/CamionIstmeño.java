/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pasajero;

/**
 *
 * @author celestina
 */

        
public class CamionIstmeño {
    private int numeroUnidad;
    private int capacidad;
    private int totalPasajeros;
    private double ingresosTotales;
    private int contadorFolio;
    private int pasajerosTehuantepec;
    private int pasajerosSalinaCruz;
    public double precioTehuantepec;
    public double precioSalinaCruz;

    
    public CamionIstmeño(int numeroUnidad, int capacidad) {
        this.numeroUnidad = numeroUnidad;
        this.capacidad = capacidad;
        this.totalPasajeros = 0;
        this.ingresosTotales = 0;
        this.contadorFolio = 0;
        this.pasajerosTehuantepec = 0;
        this.pasajerosSalinaCruz = 0;
        this.precioTehuantepec = 0;
        this.precioSalinaCruz = 0;
    }

    
    public void abordar(Pasajero p) {
        if (totalPasajeros < capacidad) {
            contadorFolio++;
            double precio = 0;

            if (p.getDestino().equalsIgnoreCase("Tehuantepec")) {
                precio = precioTehuantepec;
                pasajerosTehuantepec++;
            } else if (p.getDestino().equalsIgnoreCase("Salina Cruz")) {
                precio = precioSalinaCruz;
                pasajerosSalinaCruz++;
            }

            
            if (precio < 10) {
                precio = 10;
            }

            ingresosTotales += precio;
            totalPasajeros++;

            System.out.println("Folio: " + contadorFolio + " | Pasajero: " + p.getNombre() + " | Destino: " + p.getDestino() + " | Precio: $" + precio);
        } else {
            System.out.println("El camión está lleno. No se puede abordar a " + p.getNombre());
        }
    }

    
    public void abordar(String nombre, String destino) {
        Pasajero p = new Pasajero(nombre, destino);
        abordar(p);
    }

    
    public double calcularIngresos() {
        return ingresosTotales;
    }

    
    public void mostrarResumen() {
        System.out.println("\n--- Resumen del Camión ---");
        System.out.println("Número de unidad: " + numeroUnidad);
        System.out.println("Capacidad: " + capacidad);
        System.out.println("Total pasajeros: " + totalPasajeros);
        System.out.println("Pasajeros a Tehuantepec: " + pasajerosTehuantepec);
        System.out.println("Pasajeros a Salina Cruz: " + pasajerosSalinaCruz);
        System.out.println("Ingresos totales: $" + ingresosTotales);
    }
}