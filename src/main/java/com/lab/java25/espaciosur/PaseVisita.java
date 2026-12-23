package com.lab.java25.espaciosur;

/** Pase de visita: solo identidad y entrada general. No implementa ninguna interfaz. */
public class PaseVisita extends Credencial {

    public PaseVisita(String id, String titular, boolean activa) {
        super(id, titular, activa);
    }

    @Override
    public String getTipo() {
        return "VISITA";
    }
}
