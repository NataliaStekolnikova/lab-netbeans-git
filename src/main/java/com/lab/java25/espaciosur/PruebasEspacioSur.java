package com.lab.java25.espaciosur;

/**
 * Clase de PRUEBAS (no es codigo de produccion).
 * Cada prueba compara el resultado real con el esperado e imprime OK o FALLO.
 */
public class PruebasEspacioSur {

    private static int correctas = 0;
    private static int total = 0;

    public static void main(String[] args) {   // Java exige String[] solo en main
        TornoAcceso torno = new TornoAcceso();

        PaseVisita visita = new PaseVisita("V-001", "Ana Lopez", true);
        PaseResidente residente = new PaseResidente("R-001", "Carlos Ruiz", true, 20.0, "HUELLA-CARLOS");
        PaseEmpresa empresa = new PaseEmpresa("E-001", "Lucia Gomez", true, 50.0, "HUELLA-LUCIA", true);
        PaseVisita visitaInactiva = new PaseVisita("V-002", "Pedro Diaz", false);

        System.out.println("=== Estado inicial ===");
        comprobar("Evento inicial", torno.getUltimoEvento(), "SIN_EVENTOS");

        System.out.println("\n=== RF-04 Entrada general ===");
        comprobar("Visita activa entra", torno.autorizarEntrada(visita), true);
        comprobar("Evento", torno.getUltimoEvento(), "ACCESO_BASICO|id=V-001");
        comprobar("Visita inactiva NO entra", torno.autorizarEntrada(visitaInactiva), false);
        comprobar("Evento", torno.getUltimoEvento(), "DENEGADO_INACTIVA|id=V-002");

        System.out.println("\n=== RF-05 Cafeteria ===");
        //torno.autorizarCafeteria(visita, 3.0);  <- NO COMPILA: PaseVisita no es ConSaldo
        comprobar("Residente paga 5.5", torno.autorizarCafeteria(residente, 5.5), true);
        comprobar("Evento", torno.getUltimoEvento(), "COBRO_OK|importe=5.5|saldo=14.5");
        comprobar("Residente paga 100 (no le llega)", torno.autorizarCafeteria(residente, 100.0), false);
        comprobar("Evento", torno.getUltimoEvento(), "SALDO_INSUFICIENTE|importe=100.0|saldo=14.5");
        comprobar("Importe negativo rechazado", torno.autorizarCafeteria(residente, -3.0), false);
        comprobar("Saldo sin cambios", residente.getSaldo(), 14.5);
        comprobar("Evento", torno.getUltimoEvento(), "COBRO_RECHAZADO|importe=-3.0");

        System.out.println("\n=== Recargas ===");
        comprobar("Recargar 0 no vale", residente.recargar(0), false);
        comprobar("Recargar -5 no vale", residente.recargar(-5), false);
        comprobar("Recargar 10 si vale", residente.recargar(10), true);
        comprobar("Saldo tras recarga", residente.getSaldo(), 24.5);

        System.out.println("\n=== RF-06 Sala privada ===");
        comprobar("Empresa con todo correcto", torno.autorizarSala(empresa, "HUELLA-LUCIA", "SALA-A"), true);
        comprobar("Evento", torno.getUltimoEvento(), "SALA_ABIERTA|id=E-001|sala=SALA-A");
        comprobar("Empresa huella erronea", torno.autorizarSala(empresa, "HUELLA-FALSA", "SALA-A"), false);
        comprobar("Evento", torno.getUltimoEvento(), "FALLO_BIOMETRICO|id=E-001|motivo=NO_COINCIDE");
        comprobar("Empresa huella nula", torno.autorizarSala(empresa, null, "SALA-A"), false);
        comprobar("Empresa sala en blanco", torno.autorizarSala(empresa, "HUELLA-LUCIA", "   "), false);
        comprobar("Evento", torno.getUltimoEvento(), "SALA_DENEGADA|id=E-001|motivo=NO_AUTORIZADA");
        comprobar("Empresa sala nula", torno.autorizarSala(empresa, "HUELLA-LUCIA", null), false);
        comprobar("Residente (sin permiso de salas)", torno.autorizarSala(residente, "HUELLA-CARLOS", "SALA-A"), false);
        comprobar("Evento", torno.getUltimoEvento(), "SALA_DENEGADA|id=R-001|motivo=SIN_PERMISO_SALAS");
        comprobar("Visita (sin biometria)", torno.autorizarSala(visita, "X", "SALA-A"), false);
        comprobar("Evento", torno.getUltimoEvento(), "FALLO_BIOMETRICO|id=V-001|motivo=SIN_BIOMETRIA");

        empresa.setHabilitadaSalas(false);
        comprobar("Empresa NO habilitada", torno.autorizarSala(empresa, "HUELLA-LUCIA", "SALA-A"), false);
        empresa.setHabilitadaSalas(true);

        empresa.desactivar();
        comprobar("Empresa inactiva", torno.autorizarSala(empresa, "HUELLA-LUCIA", "SALA-A"), false);
        comprobar("Evento", torno.getUltimoEvento(), "DENEGADO_INACTIVA|id=E-001");

        System.out.println("\n=== Validaciones del constructor ===");
        try {
            new PaseVisita("  ", "Nadie", true);
            comprobar("Id en blanco lanza excepcion", false, true);
        } catch (IllegalArgumentException e) {
            comprobar("Id en blanco lanza excepcion", true, true);
        }

        System.out.println("\nResultado: " + correctas + " de " + total + " pruebas correctas");
    }

    private static void comprobar(String nombre, Object real, Object esperado) {
        total++;
        boolean ok = esperado.equals(real);
        if (ok) {
            correctas++;
        }
        System.out.println((ok ? "[OK]    " : "[FALLO] ") + nombre + " -> " + real);
    }
}
