package com.lab.java25.espaciosur;

/** Pase de empresa: monedero + huella + apertura de salas privadas. */
public class PaseEmpresa extends Credencial implements ConSaldo, ConBiometria, ConReservaSala {

    private double saldo;
    private final String huellaRegistrada;
    private boolean habilitadaSalas;

    public PaseEmpresa(String id, String titular, boolean activa,
                       double saldoInicial, String huellaRegistrada, boolean habilitadaSalas) {
        super(id, titular, activa);
        if (saldoInicial < 0) {
            throw new IllegalArgumentException("El saldo inicial no puede ser negativo");
        }
        if (huellaRegistrada == null || huellaRegistrada.isBlank()) {
            throw new IllegalArgumentException("La huella registrada es obligatoria");
        }
        this.saldo = saldoInicial;
        this.huellaRegistrada = huellaRegistrada;
        this.habilitadaSalas = habilitadaSalas;
    }

    @Override
    public String getTipo() {
        return "EMPRESA";
    }

    public boolean isHabilitadaSalas() {
        return habilitadaSalas;
    }

    public void setHabilitadaSalas(boolean habilitadaSalas) {
        this.habilitadaSalas = habilitadaSalas;
    }

    // ----- ConSaldo -----
    @Override
    public double getSaldo() {
        return saldo;
    }

    @Override
    public boolean cobrar(double importe) {
        if (importe < 0 || importe > saldo) {
            return false;
        }
        saldo = saldo - importe;
        return true;
    }

    @Override
    public boolean recargar(double importe) {
        if (importe <= 0) {
            return false;
        }
        saldo = saldo + importe;
        return true;
    }

    // ----- ConBiometria -----
    @Override
    public boolean verificarHuella(String muestra) {
        if (muestra == null) {
            return false;
        }
        return huellaRegistrada.equals(muestra);
    }

    // ----- ConReservaSala -----
    @Override
    public boolean autorizarSala(String codigoSala) {
        if (!habilitadaSalas) {
            return false;
        }
        return codigoSala != null && !codigoSala.isBlank();
    }
}
