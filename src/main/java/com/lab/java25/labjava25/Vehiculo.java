/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lab.java25.labjava25;

/**
 *
 * @author natal
 */
public class Vehiculo {

    // ===== Constantes de reglas del negocio =====
    private static final int ANIO_MINIMO = 1990;
    private static final int ANIO_MAXIMO = 2026;
    private static final double DESCUENTO_MAXIMO = 50.0;      // porcentaje
    private static final int LIMITE_KM_SIN_RECARGO = 500;
    private static final double RECARGO_POR_KM_EXTRA = 0.25;  // por cada km sobre 500

    // ===== Estado global (de la clase, no del objeto) =====
    private static int totalVehiculos = 0;

    // ===== Atributos privados (estado de cada objeto) =====
    private String placa;
    private String marca;
    private String modelo;
    private int anio;
    private double tarifaDiaria;
    private boolean disponible;
    private int kilometraje;   // Reto adicional

    // ===== Constructor =====
    public Vehiculo(String placa, String marca, String modelo, int anio, double tarifaDiaria) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        setAnio(anio);                 // valida 1990..2026
        setTarifaDiaria(tarifaDiaria); // valida > 0
        this.disponible = true;
        this.kilometraje = 0;
        totalVehiculos++;              // solo si los datos fueron validos
    }

    // ===== Getters =====
    public String getPlaca() { return placa; }
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public int getAnio() { return anio; }
    public double getTarifaDiaria() { return tarifaDiaria; }
    public boolean isDisponible() { return disponible; }
    public int getKilometraje() { return kilometraje; }

    // ===== Setters con validacion (encapsulamiento estricto) =====
    public void setMarca(String marca) { this.marca = marca; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public void setAnio(int anio) {
        if (anio < ANIO_MINIMO || anio > ANIO_MAXIMO) {
            throw new IllegalArgumentException(
                "Anio invalido: " + anio + " (debe estar entre " + ANIO_MINIMO + " y " + ANIO_MAXIMO + ")");
        }
        this.anio = anio;
    }

    public void setTarifaDiaria(double tarifaDiaria) {
        if (tarifaDiaria <= 0) {
            throw new IllegalArgumentException(
                "Tarifa invalida: " + tarifaDiaria + " (debe ser mayor que 0)");
        }
        this.tarifaDiaria = tarifaDiaria;
    }
    // No hay setPlaca ni setDisponible: la placa no cambia y la disponibilidad
    // solo se modifica con alquilar() y devolver().

    // ===== Parte B: comportamiento =====

    /** Alquila el vehiculo si esta libre. Devuelve true si se pudo alquilar. */
    public boolean alquilar() {
        if (!disponible) {
            return false;          // ya estaba alquilado: no se cambia nada
        }
        disponible = false;
        return true;
    }

    /** Restaura la disponibilidad del vehiculo. */
    public void devolver() {
        disponible = true;
    }

    /** Reto adicional: devuelve el vehiculo, suma km y calcula el recargo. */
    public double devolver(int kmRecorridos) {
        if (kmRecorridos < 0) {
            throw new IllegalArgumentException("Los km recorridos no pueden ser negativos");
        }
        kilometraje += kmRecorridos;
        devolver();                // reutiliza el metodo sin parametros
        double recargo = 0.0;
        if (kmRecorridos > LIMITE_KM_SIN_RECARGO) {
            recargo = (kmRecorridos - LIMITE_KM_SIN_RECARGO) * RECARGO_POR_KM_EXTRA;
        }
        return recargo;
    }

    /** Costo normal: dias * tarifaDiaria. */
    public double calcularCostoAlquiler(int dias) {
        if (dias <= 0) {
            throw new IllegalArgumentException("Los dias deben ser mayores que 0");
        }
        return dias * tarifaDiaria;
    }

    /** Sobrecarga: costo con descuento (0 a 50 %). */
    public double calcularCostoAlquiler(int dias, double porcentajeDescuento) {
        if (porcentajeDescuento < 0 || porcentajeDescuento > DESCUENTO_MAXIMO) {
            throw new IllegalArgumentException(
                "Descuento invalido: " + porcentajeDescuento + "% (permitido 0-50%)");
        }
        double costoNormal = calcularCostoAlquiler(dias);
        return costoNormal - costoNormal * porcentajeDescuento / 100;
    }

    /** Metodo estatico: cuantos vehiculos se han creado en total. */
    public static int obtenerTotalVehiculos() {
        return totalVehiculos;
    }

    /** Sobrescritura: ficha completa del vehiculo. */
    @Override
    public String toString() {
        return "Vehiculo [" + placa + "] " + marca + " " + modelo + " (" + anio + ")"
             + " | Tarifa: $" + String.format("%.2f", tarifaDiaria) + "/dia"
             + " | Km: " + kilometraje
             + " | " + (disponible ? "Disponible" : "Alquilado");
    }
}
