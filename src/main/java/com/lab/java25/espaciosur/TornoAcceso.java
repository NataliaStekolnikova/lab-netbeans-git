package com.lab.java25.espaciosur;

/**
 * El torno de la entrada. No guarda listas: solo recuerda el ULTIMO evento (regla 6 y 7).
 * Formato de los eventos: CODIGO|id=...|...  (deterministas y faciles de "parsear").
 */
public class TornoAcceso {

    public static final String SIN_EVENTOS = "SIN_EVENTOS";

    private String ultimoEvento;

    public TornoAcceso() {
        ultimoEvento = SIN_EVENTOS;
    }

    /** RF-04: entrada general. Vale cualquier credencial activa. */
    public boolean autorizarEntrada(Credencial credencial) {
        if (credencial == null || !credencial.isActiva()) {
            ultimoEvento = "DENEGADO_INACTIVA|id=" + idDe(credencial);
            return false;
        }
        ultimoEvento = "ACCESO_BASICO|id=" + credencial.getId();
        return true;
    }

    /** RF-05: cafeteria. La FIRMA ya obliga a que el parametro tenga saldo (sin instanceof). */
    public boolean autorizarCafeteria(ConSaldo cuenta, double importe) {
        if (cuenta == null || importe < 0) {
            ultimoEvento = "COBRO_RECHAZADO|importe=" + importe;
            return false;
        }
        if (cuenta.cobrar(importe)) {
            ultimoEvento = "COBRO_OK|importe=" + importe + "|saldo=" + cuenta.getSaldo();
            return true;
        }
        ultimoEvento = "SALDO_INSUFICIENTE|importe=" + importe + "|saldo=" + cuenta.getSaldo();
        return false;
    }

    /** RF-06: sala privada. Comprobaciones en orden: vigencia -> biometria -> reserva de sala. */
    public boolean autorizarSala(Credencial credencial, String muestraHuella, String codigoSala) {
        // 1) vigencia
        if (credencial == null || !credencial.isActiva()) {
            ultimoEvento = "DENEGADO_INACTIVA|id=" + idDe(credencial);
            return false;
        }
        // 2) biometria: aqui SI hace falta instanceof, porque llega cualquier Credencial
        if (!(credencial instanceof ConBiometria)) {
            ultimoEvento = "FALLO_BIOMETRICO|id=" + credencial.getId() + "|motivo=SIN_BIOMETRIA";
            return false;
        }
        ConBiometria conHuella = (ConBiometria) credencial;
        if (!conHuella.verificarHuella(muestraHuella)) {
            ultimoEvento = "FALLO_BIOMETRICO|id=" + credencial.getId() + "|motivo=NO_COINCIDE";
            return false;
        }
        // 3) reserva de sala
        if (!(credencial instanceof ConReservaSala)) {
            ultimoEvento = "SALA_DENEGADA|id=" + credencial.getId() + "|motivo=SIN_PERMISO_SALAS";
            return false;
        }
        ConReservaSala conSala = (ConReservaSala) credencial;
        if (!conSala.autorizarSala(codigoSala)) {
            ultimoEvento = "SALA_DENEGADA|id=" + credencial.getId() + "|motivo=NO_AUTORIZADA";
            return false;
        }
        ultimoEvento = "SALA_ABIERTA|id=" + credencial.getId() + "|sala=" + codigoSala;
        return true;
    }

    /** RF-07 */
    public String getUltimoEvento() {
        return ultimoEvento;
    }

    private String idDe(Credencial credencial) {
        return credencial == null ? "NULA" : credencial.getId();
    }
}
