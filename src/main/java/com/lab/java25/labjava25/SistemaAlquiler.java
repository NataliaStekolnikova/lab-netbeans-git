/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lab.java25.labjava25;

public class SistemaAlquiler {

    public static void main(String[] args) {

        // ----- Prueba 1: instanciar 3 vehiculos e imprimir el total -----
        System.out.println("=== Prueba 1: crear 3 vehiculos ===");
        Vehiculo v1 = new Vehiculo("ABC-123", "Toyota", "Corolla", 2022, 45.00);
        Vehiculo v2 = new Vehiculo("XYZ-789", "Kia", "Rio", 2019, 30.00);
        Vehiculo v3 = new Vehiculo("JKL-456", "Ford", "Ranger", 2024, 80.00);
        System.out.println(v1);
        System.out.println(v2);
        System.out.println(v3);
        System.out.println("Total de vehiculos: " + Vehiculo.obtenerTotalVehiculos());

        // ----- Prueba 2: forzar tarifa negativa (probar setter) -----
        System.out.println();
        System.out.println("=== Prueba 2: tarifa negativa ===");
        try {
            v2.setTarifaDiaria(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Bloqueado: " + e.getMessage());
        }
        System.out.println("Tarifa de v2 sin cambios: $" + v2.getTarifaDiaria());

        // Caso limite extra: anio fuera de rango en el constructor
        try {
            Vehiculo malo = new Vehiculo("OLD-001", "Lada", "Niva", 1985, 20.00);
            System.out.println(malo);
        } catch (IllegalArgumentException e) {
            System.out.println("Bloqueado: " + e.getMessage());
        }
        System.out.println("Total de vehiculos (no cambia): " + Vehiculo.obtenerTotalVehiculos());

        // ----- Prueba 3: alquiler de 5 dias, normal vs descuento -----
        System.out.println();
        System.out.println("=== Prueba 3: alquiler de 5 dias ===");
        double normal = v1.calcularCostoAlquiler(5);
        double conDescuento = v1.calcularCostoAlquiler(5, 20);
        System.out.printf("Costo normal (5 dias):     $%.2f%n", normal);
        System.out.printf("Costo con 20%% descuento:   $%.2f%n", conDescuento);
        System.out.printf("Ahorro:                    $%.2f%n", normal - conDescuento);
        try {
            v1.calcularCostoAlquiler(5, 60);
        } catch (IllegalArgumentException e) {
            System.out.println("Bloqueado: " + e.getMessage());
        }

        // ----- Prueba 4: alquilar el mismo auto 2 veces seguidas -----
        System.out.println();
        System.out.println("=== Prueba 4: alquilar 2 veces seguidas ===");
        System.out.println("Primer alquiler de v1:  " + v1.alquilar());
        System.out.println("Segundo alquiler de v1: " + v1.alquilar());
        System.out.println(v1);

        // ----- Reto adicional: devolver con kilometraje -----
        System.out.println();
        System.out.println("=== Reto adicional: devolucion con km ===");
        double recargo1 = v1.devolver(320);
        System.out.printf("v1 devuelto con 320 km, recargo: $%.2f%n", recargo1);
        v1.alquilar();
        double recargo2 = v1.devolver(650);
        System.out.printf("v1 devuelto con 650 km, recargo: $%.2f%n", recargo2);
        System.out.println(v1);
    }
}
