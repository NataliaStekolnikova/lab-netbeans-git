/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lab.java25.ironcodegym;

/**
 * Clase Socio: representa a un socio del gimnasio IronCode Gym.
 * Guarda sus datos personales, su plan, los minutos entrenados
 * y si su membresia esta activa. Sabe calcular su IMC, su descuento
 * y su cuota mensual.
 */
public class Socio {

    // ---------- ATRIBUTOS (los 7, todos private) ----------
    private int id;
    private String nombre;
    private double pesoKg;
    private double alturaM;
    private String tipoPlan;
    private int minutosEntrenados;
    private boolean activo;

    // ---------- CONSTRUCTOR POR DEFECTO ----------
    public Socio() {
        id = 0;
        nombre = "Sin nombre";
        pesoKg = 0.0;
        alturaM = 0.0;
        tipoPlan = "BASICO";
        minutosEntrenados = 0;
        activo = true;
    }

    // ---------- CONSTRUCTOR PARAMETRIZADO ----------
    public Socio(int id, String nombre, double pesoKg, double alturaM, String tipoPlan) {
        this();                 // primero, valores por defecto
        setId(id);              // luego, los valores reales a traves de los setters
        setNombre(nombre);
        setPesoKg(pesoKg);
        setAlturaM(alturaM);
        setTipoPlan(tipoPlan);
    }

    // ---------- GETTERS ----------
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public double getAlturaM() {
        return alturaM;
    }

    public String getTipoPlan() {
        return tipoPlan;
    }

    public int getMinutosEntrenados() {
        return minutosEntrenados;
    }

    public boolean isActivo() {
        return activo;
    }

    // ---------- SETTERS (con validacion: si el valor es invalido, se ignora) ----------
    public void setId(int id) {
        if (id > 0) {
            this.id = id;
        }
    }

    public void setNombre(String nombre) {
        if (nombre != null && !nombre.trim().isEmpty()) {
            this.nombre = nombre.trim();
        }
    }

    public void setPesoKg(double pesoKg) {
        if (pesoKg > 30.0 && pesoKg <= 250.0) {
            this.pesoKg = pesoKg;
        }
    }

    public void setAlturaM(double alturaM) {
        if (alturaM >= 1.20 && alturaM <= 2.30) {
            this.alturaM = alturaM;
        }
    }

    public void setTipoPlan(String tipoPlan) {
        if (esPlanValido(tipoPlan)) {
            this.tipoPlan = tipoPlan.trim().toUpperCase();
        }
    }

    public void setMinutosEntrenados(int minutosEntrenados) {
        if (minutosEntrenados >= 0) {
            this.minutosEntrenados = minutosEntrenados;
        }
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    // ---------- METODO AUXILIAR: comprueba si un texto es un plan valido ----------
    public static boolean esPlanValido(String plan) {
        if (plan == null) {
            return false;
        }
        String p = plan.trim().toUpperCase();
        return p.equals("BASICO") || p.equals("PREMIUM") || p.equals("VIP");
    }

    // ---------- METODOS DE CALCULO Y OPERACION ----------

    /** IMC = pesoKg / (alturaM * alturaM). Si falta algun dato, devuelve 0.0. */
    public double calcularIMC() {
        if (pesoKg <= 0.0 || alturaM <= 0.0) {
            return 0.0;
        }
        return pesoKg / (alturaM * alturaM);
    }

    /** Devuelve la categoria del IMC segun la tabla 2.2. */
    public String obtenerCategoriaIMC() {
        double imc = calcularIMC();
        if (imc <= 0.0) {
            return "Sin datos validos";
        } else if (imc < 18.5) {
            return "Bajo peso";
        } else if (imc < 25.0) {
            return "Peso normal";
        } else if (imc < 30.0) {
            return "Sobrepeso";
        } else {
            return "Obesidad";
        }
    }

    /** Devuelve 0.0, 0.10, 0.15 o 0.20 segun la politica de descuentos 2.4. */
    public double calcularPorcentajeDescuento() {
        if (!activo) {
            return 0.0;                         // membresia inactiva: sin descuento
        }
        double descuento = 0.0;
        if (minutosEntrenados >= 300) {
            descuento = descuento + 0.15;       // descuento por constancia
        }
        if ((tipoPlan.equals("PREMIUM") || tipoPlan.equals("VIP")) && minutosEntrenados >= 120) {
            descuento = descuento + 0.10;       // descuento por plan superior
        }
        if (descuento > 0.20) {
            descuento = 0.20;                   // tope maximo del 20 %
        }
        return descuento;
    }

    /** Tarifa base del plan menos el descuento. Inactivo: 0.0. */
    public double calcularCuotaMensual() {
        if (!activo) {
            return 0.0;
        }
        double tarifaBase;
        switch (tipoPlan) {
            case "PREMIUM":
                tarifaBase = 50.0;
                break;
            case "VIP":
                tarifaBase = 80.0;
                break;
            default:                            // "BASICO"
                tarifaBase = 30.0;
                break;
        }
        double cuota = tarifaBase * (1 - calcularPorcentajeDescuento());
        return Math.round(cuota * 100) / 100.0; // redondeo a 2 decimales
    }

    /** Suma los minutos solo si el socio esta activo y 10 <= minutos <= 240. */
    public boolean registrarEntrenamiento(int minutos) {
        if (activo && minutos >= 10 && minutos <= 240) {
            minutosEntrenados = minutosEntrenados + minutos;
            return true;
        }
        return false;
    }

    /** Devuelve la ficha del socio como texto (no la imprime). */
    public String mostrarResumen() {
        String estado = activo ? "ACTIVO" : "INACTIVO";
        String imcTexto = String.format(java.util.Locale.US, "%.2f", calcularIMC());
        long descuentoPorcentaje = Math.round(calcularPorcentajeDescuento() * 100);

        return "ID: " + id + " | Nombre: " + nombre + " | Estado: " + estado + "\n"
                + "Plan: " + tipoPlan + " | Peso: " + pesoKg + " kg | Altura: " + alturaM + " m\n"
                + "IMC: " + imcTexto + " (" + obtenerCategoriaIMC() + ")\n"
                + "Minutos entrenados: " + minutosEntrenados + " min\n"
                + "Descuento aplicado: " + descuentoPorcentaje + "% | Cuota mensual: $" + calcularCuotaMensual();
    }
}
