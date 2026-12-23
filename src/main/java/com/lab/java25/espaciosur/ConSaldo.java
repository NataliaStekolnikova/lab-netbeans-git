package com.lab.java25.espaciosur;

/** Capacidad "PUEDE pagar": tiene monedero con saldo (RF-02). */
public interface ConSaldo {

    double getSaldo();

    /** Descuenta el importe. Devuelve false (y no toca el saldo) si es negativo o mayor que el saldo. */
    boolean cobrar(double importe);

    /** Suma el importe solo si es estrictamente positivo. */
    boolean recargar(double importe);
}
