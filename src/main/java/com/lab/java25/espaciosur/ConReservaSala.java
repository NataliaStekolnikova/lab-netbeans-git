package com.lab.java25.espaciosur;

/** Capacidad "PUEDE abrir salas privadas" (RF-02). */
public interface ConReservaSala {

    /** true si esta habilitada para salas y el codigo no es nulo ni esta en blanco. */
    boolean autorizarSala(String codigoSala);
}
