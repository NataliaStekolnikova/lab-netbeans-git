package com.lab.java25.espaciosur;

/** Capacidad "PUEDE verificar huella" (RF-02). */
public interface ConBiometria {

    /** true solo si la muestra coincide exactamente con la huella registrada. */
    boolean verificarHuella(String muestra);
}

