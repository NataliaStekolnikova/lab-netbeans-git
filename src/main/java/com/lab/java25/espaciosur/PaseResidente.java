package com.lab.java25.espaciosur;

/** Pase de residente: monedero + huella. NO puede abrir salas privadas. */
public class PaseResidente extends Credencial implements ConSaldo, ConBiometria {

    private double saldo;
    private final String huellaRegistrada;

    public PaseResidente(String id, String titular, boolean activa,
                         double saldoInicial, String huellaRegistrada) {
        super(id, titular, activa);
        if (saldoInicial < 0) {
            throw new IllegalArgumentException("El saldo inicial no puede ser negativo");
        }
        if (huellaRegistrada == null || huellaRegistrada.isBlank()) {
            throw new IllegalArgumentException("La huella registrada es obligatoria");
        }
        this.saldo = saldoInicial;
        this.huellaRegistrada = huellaRegistrada;
    }

    @Override
    public String getTipo() {
        return "RESIDENTE";
    }

    // ----- ConSaldo -----
    @Override
    public double getSaldo() {
        return saldo;
    }

    @Override
    public boolean cobrar(double importe) {
        if (importe < 0 || importe > saldo) {
            return false;               // el saldo NO cambia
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
}
