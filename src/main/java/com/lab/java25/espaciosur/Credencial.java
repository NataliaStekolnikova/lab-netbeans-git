package com.lab.java25.espaciosur;

/**
 * Clase base abstracta de todas las credenciales (RF-01).
 * Toda credencial "ES UNA" Credencial: tiene id, titular y estado activa.
 */
public abstract class Credencial {

    private final String id;        // no cambia nunca (RNF-02)
    private final String titular;   // no cambia nunca (RNF-02)
    private boolean activa;         // si puede cambiar (activar / desactivar)

    protected Credencial(String id, String titular, boolean activa) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede ser nulo ni estar en blanco");
        }
        if (titular == null || titular.isBlank()) {
            throw new IllegalArgumentException("El titular no puede ser nulo ni estar en blanco");
        }
        this.id = id;
        this.titular = titular;
        this.activa = activa;
    }

    public String getId() {
        return id;
    }

    public String getTitular() {
        return titular;
    }

    public boolean isActiva() {
        return activa;
    }

    public void activar() {
        activa = true;
    }

    public void desactivar() {
        activa = false;
    }

    /** Cada hija dice que tipo de credencial es. */
    public abstract String getTipo();

    @Override
    public String toString() {
        return getTipo() + "[id=" + id + ", titular=" + titular + ", activa=" + activa + "]";
    }
}
