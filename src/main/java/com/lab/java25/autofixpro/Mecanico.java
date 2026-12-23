package com.lab.java25.autofixpro;

/**
 * Clase B: Mecanico.
 * Representa a un tecnico del taller AutoFix Pro. Administra su especialidad,
 * su tarifa base, el calculo de su tarifa efectiva y sus horas acumuladas
 * en la semana (maximo 40.0 horas).
 */
public class Mecanico {

    // ---------- CONSTANTES DE NEGOCIO ----------
    public static final double LIMITE_HORAS = 40.0;
    public static final double TARIFA_MINIMA = 25.0;
    public static final double TARIFA_MAXIMA = 100.0;

    // ---------- ATRIBUTOS (todos private) ----------
    private String idMecanico;
    private String nombre;
    private String especialidad;
    private double tarifaHora;
    private double horasAcumuladas;

    // ---------- CONSTRUCTORES ----------

    /** Constructor por defecto: delega en el parametrizado con valores validos. */
    public Mecanico() {
        this("SIN-ID", "Sin Nombre", "GENERAL", 25.0);
    }

    /**
     * Constructor parametrizado: primero carga valores por defecto validos
     * y despues aplica las validaciones mediante los setters.
     */
    public Mecanico(String idMecanico, String nombre, String especialidad, double tarifaHora) {
        // Valores por defecto (por si algun dato llega invalido)
        this.idMecanico = "SIN-ID";
        this.nombre = "Sin Nombre";
        this.especialidad = "GENERAL";
        this.tarifaHora = TARIFA_MINIMA;
        this.horasAcumuladas = 0.0;

        // El ID no tiene setter publico: se valida y normaliza aqui
        if (idMecanico != null && !idMecanico.trim().isEmpty()) {
            this.idMecanico = idMecanico.trim().toUpperCase();
        }
        setNombre(nombre);
        setEspecialidad(especialidad);
        setTarifaHora(tarifaHora);
    }

    // ---------- GETTERS ----------
    public String getIdMecanico() {
        return idMecanico;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public double getTarifaHora() {
        return tarifaHora;
    }

    public double getHorasAcumuladas() {
        return horasAcumuladas;
    }

    // ---------- SETTERS VALIDADOS ----------
    // Si el dato es invalido se conserva el valor anterior.

    public void setNombre(String nombre) {
        if (nombre != null && !nombre.trim().isEmpty()) {
            this.nombre = nombre.trim();
        }
    }

    public void setEspecialidad(String especialidad) {
        if (esEspecialidadValida(especialidad)) {
            this.especialidad = especialidad.trim().toUpperCase();
        }
    }

    public void setTarifaHora(double tarifaHora) {
        if (tarifaHora >= TARIFA_MINIMA && tarifaHora <= TARIFA_MAXIMA) {
            this.tarifaHora = tarifaHora;
        }
    }

    // horasAcumuladas NO tiene setter: solo cambia con registrarHoras(...)

    // ---------- METODO AUXILIAR DE VALIDACION ----------

    /** Devuelve true si el texto es MOTOR, FRENOS o GENERAL (sin importar mayusculas). */
    public static boolean esEspecialidadValida(String especialidad) {
        if (especialidad == null) {
            return false;
        }
        String e = especialidad.trim().toUpperCase();
        return e.equals("MOTOR") || e.equals("FRENOS") || e.equals("GENERAL");
    }

    // ---------- METODOS DE NEGOCIO ----------

    /** Tarifa por hora con el recargo de la especialidad, redondeada a 2 decimales. */
    public double calcularTarifaEfectiva() {
        double tarifa;
        switch (especialidad) {
            case "MOTOR":
                tarifa = tarifaHora * 1.20;   // +20 %
                break;
            case "FRENOS":
                tarifa = tarifaHora * 1.10;   // +10 %
                break;
            default:                          // GENERAL: sin recargo
                tarifa = tarifaHora;
                break;
        }
        return Math.round(tarifa * 100.0) / 100.0;
    }

    /** true si las horas son positivas y no se supera el limite semanal de 40.0. */
    public boolean tieneCupoHoras(double horasSolicitadas) {
        return horasSolicitadas > 0 && horasAcumuladas + horasSolicitadas <= LIMITE_HORAS;
    }

    /** Suma las horas solo si hay cupo. Devuelve si pudo registrarlas. */
    public boolean registrarHoras(double horas) {
        if (tieneCupoHoras(horas)) {
            horasAcumuladas = horasAcumuladas + horas;
            return true;
        }
        return false;
    }
}
