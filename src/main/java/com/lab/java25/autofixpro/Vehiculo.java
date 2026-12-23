package com.lab.java25.autofixpro;

/**
 * Clase A: Vehiculo.
 * Representa a un vehiculo cliente del taller. Tiene una referencia a su
 * Mecanico asignado (agregacion "tiene un"), que puede ser null.
 * Para cotizar y registrar reparaciones colabora con el Mecanico
 * llamando SOLO a sus metodos publicos.
 */
public class Vehiculo {

    // ---------- ATRIBUTOS (todos private) ----------
    private String placa;
    private String modelo;
    private String tipoVehiculo;
    private Mecanico mecanicoAsignado;     // puede ser null
    private double totalFacturado;
    private int cantidadReparaciones;

    // ---------- CONSTRUCTORES ----------

    /** Constructor por defecto: delega en el parametrizado con valores validos. */
    public Vehiculo() {
        this("AAA-000", "Sin Modelo", "SEDAN");
    }

    /** Constructor parametrizado: valores por defecto + validacion con setters. */
    public Vehiculo(String placa, String modelo, String tipoVehiculo) {
        this.placa = "AAA-000";
        this.modelo = "Sin Modelo";
        this.tipoVehiculo = "SEDAN";
        this.mecanicoAsignado = null;
        this.totalFacturado = 0.0;
        this.cantidadReparaciones = 0;

        // La placa no tiene setter publico: se valida y normaliza aqui
        if (esPlacaValida(placa)) {
            this.placa = placa.trim().toUpperCase();
        }
        setModelo(modelo);
        setTipoVehiculo(tipoVehiculo);
    }

    // ---------- GETTERS ----------
    public String getPlaca() {
        return placa;
    }

    public String getModelo() {
        return modelo;
    }

    public String getTipoVehiculo() {
        return tipoVehiculo;
    }

    public Mecanico getMecanicoAsignado() {
        return mecanicoAsignado;
    }

    public double getTotalFacturado() {
        return totalFacturado;
    }

    public int getCantidadReparaciones() {
        return cantidadReparaciones;
    }

    // ---------- SETTERS VALIDADOS ----------

    public void setModelo(String modelo) {
        if (modelo != null && !modelo.trim().isEmpty()) {
            this.modelo = modelo.trim();
        }
    }

    public void setTipoVehiculo(String tipoVehiculo) {
        if (esTipoValido(tipoVehiculo)) {
            this.tipoVehiculo = tipoVehiculo.trim().toUpperCase();
        }
    }

    // ---------- METODOS AUXILIARES DE VALIDACION ----------

    /** Placa no vacia y con 5 a 8 caracteres (despues de trim). */
    public static boolean esPlacaValida(String placa) {
        if (placa == null) {
            return false;
        }
        int largo = placa.trim().length();
        return largo >= 5 && largo <= 8;
    }

    /** Devuelve true si el texto es SEDAN, CAMIONETA o MOTO (sin importar mayusculas). */
    public static boolean esTipoValido(String tipo) {
        if (tipo == null) {
            return false;
        }
        String t = tipo.trim().toUpperCase();
        return t.equals("SEDAN") || t.equals("CAMIONETA") || t.equals("MOTO");
    }

    // ---------- METODOS DE COLABORACION CON MECANICO ----------

    /**
     * Asigna (o quita) el mecanico.
     * null = desasigna y devuelve true.
     * otro = solo asigna si el mecanico tiene menos de 40.0 horas.
     */
    public boolean asignarMecanico(Mecanico mecanico) {
        if (mecanico == null) {
            mecanicoAsignado = null;
            return true;
        }
        if (mecanico.getHorasAcumuladas() < Mecanico.LIMITE_HORAS) {
            mecanicoAsignado = mecanico;
            return true;
        }
        return false;
    }

    /**
     * Cotiza una reparacion (no modifica nada).
     * Devuelve -1.0 si no hay mecanico o si las horas / repuestos son invalidos.
     */
    public double calcularCostoReparacion(double horas, double costoRepuestos) {
        if (mecanicoAsignado == null || horas < 1.0 || horas > 20.0 || costoRepuestos < 0.0) {
            return -1.0;
        }

        // Paso 1: subtotal base (colabora con el mecanico: tarifa efectiva)
        double subtotal = horas * mecanicoAsignado.calcularTarifaEfectiva() + costoRepuestos;
        subtotal = Math.round(subtotal * 100.0) / 100.0;

        // Paso 2: ajuste por combinacion tipo de vehiculo + especialidad
        String especialidad = mecanicoAsignado.getEspecialidad();
        double ajustado = subtotal;
        if (tipoVehiculo.equals("CAMIONETA") && especialidad.equals("MOTOR")) {
            ajustado = subtotal * 1.15;      // +15 % por complejidad
        } else if (tipoVehiculo.equals("MOTO") && especialidad.equals("GENERAL")) {
            ajustado = subtotal * 0.90;      // -10 % mantenimiento ligero
        }
        ajustado = Math.round(ajustado * 100.0) / 100.0;

        // Paso 3: descuento adicional por volumen de horas
        double total = ajustado;
        if (horas >= 10.0) {                 // tramo 3: 10.0 a 20.0
            total = ajustado * 0.90;
        } else if (horas >= 5.0) {           // tramo 2: 5.0 a menos de 10.0
            total = ajustado * 0.95;
        }                                    // tramo 1: 1.0 a menos de 5.0, sin descuento
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Registra una reparacion.
     * -1.0 = sin mecanico o datos fuera de rango.
     * -2.0 = el mecanico no tiene cupo de horas (no se modifica nada).
     * otro = costo de la reparacion registrada.
     */
    public double registrarReparacion(double horas, double costoRepuestos) {
        if (mecanicoAsignado == null || horas < 1.0 || horas > 20.0 || costoRepuestos < 0.0) {
            return -1.0;
        }
        if (!mecanicoAsignado.tieneCupoHoras(horas)) {
            return -2.0;
        }
        double costo = calcularCostoReparacion(horas, costoRepuestos);
        mecanicoAsignado.registrarHoras(horas);
        totalFacturado = Math.round((totalFacturado + costo) * 100.0) / 100.0;
        cantidadReparaciones++;
        return costo;
    }
}

