package com.lab.java25.autofixpro;

import java.util.Locale;
import java.util.Scanner;

/**
 * Clase principal del sistema AutoFix Pro.
 * Los objetos se guardan SOLO en variables individuales:
 * mecanico1, mecanico2 (maximo 2) y vehiculo1, vehiculo2, vehiculo3 (maximo 3).
 * Sin arreglos, colecciones, herencia, operador ternario ni String.format.
 */
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);                 // decimales con punto: 50.0

        // ---------- ALMACENAMIENTO: 5 variables individuales ----------
        Mecanico mecanico1 = null;
        Mecanico mecanico2 = null;
        Vehiculo vehiculo1 = null;
        Vehiculo vehiculo2 = null;
        Vehiculo vehiculo3 = null;

        int opcion;

        // ---------- MENU PRINCIPAL (do-while) ----------
        do {
            imprimirMenu();
            System.out.print("Seleccione una opcion: ");
            opcion = leerEntero(sc);

            switch (opcion) {

                case 1: { // ===== REGISTRAR MECANICO =====
                    if (mecanico1 != null && mecanico2 != null) {
                        System.out.println("[ERROR] Cupo lleno. Solo se permiten hasta 2 mecanicos.");
                        break;
                    }
                    System.out.println("--- REGISTRAR MECANICO ---");

                    // ID: no vacio y unico
                    System.out.print("ID del mecanico: ");
                    String id = sc.nextLine().trim().toUpperCase();
                    while (id.isEmpty() || buscarMecanicoPorId(id, mecanico1, mecanico2) != null) {
                        if (id.isEmpty()) {
                            System.out.print("[ERROR] El ID no puede estar vacio. Ingrese otro: ");
                        } else {
                            System.out.print("[ERROR] Ya existe un mecanico con el ID " + id + ". Ingrese otro: ");
                        }
                        id = sc.nextLine().trim().toUpperCase();
                    }

                    // Nombre: no vacio
                    System.out.print("Nombre completo: ");
                    String nombre = sc.nextLine().trim();
                    while (nombre.isEmpty()) {
                        System.out.print("[ERROR] El nombre no puede estar vacio. Intente nuevamente: ");
                        nombre = sc.nextLine().trim();
                    }

                    // Especialidad: MOTOR / FRENOS / GENERAL
                    System.out.print("Especialidad (MOTOR / FRENOS / GENERAL): ");
                    String especialidad = sc.nextLine();
                    while (!Mecanico.esEspecialidadValida(especialidad)) {
                        System.out.print("[ERROR] Especialidad invalida. Intente nuevamente: ");
                        especialidad = sc.nextLine();
                    }

                    // Tarifa: 25.0 a 100.0
                    System.out.print("Tarifa por hora (25.0 - 100.0): ");
                    double tarifa = leerDouble(sc);
                    while (tarifa < Mecanico.TARIFA_MINIMA || tarifa > Mecanico.TARIFA_MAXIMA) {
                        System.out.print("[ERROR] La tarifa debe estar entre 25.0 y 100.0: ");
                        tarifa = leerDouble(sc);
                    }

                    Mecanico nuevo = new Mecanico(id, nombre, especialidad, tarifa);
                    if (mecanico1 == null) {             // primer espacio libre
                        mecanico1 = nuevo;
                    } else {
                        mecanico2 = nuevo;
                    }
                    System.out.println("[OK] Mecanico " + nuevo.getIdMecanico() + " registrado exitosamente.");
                    break;
                }

                case 2: { // ===== REGISTRAR VEHICULO =====
                    if (vehiculo1 != null && vehiculo2 != null && vehiculo3 != null) {
                        System.out.println("[ERROR] Cupo lleno. Solo se permiten hasta 3 vehiculos.");
                        break;
                    }
                    System.out.println("--- REGISTRAR VEHICULO ---");

                    // Placa: 5 a 8 caracteres y unica
                    System.out.print("Placa (5 a 8 caracteres): ");
                    String placa = sc.nextLine().trim().toUpperCase();
                    while (!Vehiculo.esPlacaValida(placa)
                            || buscarVehiculoPorPlaca(placa, vehiculo1, vehiculo2, vehiculo3) != null) {
                        if (!Vehiculo.esPlacaValida(placa)) {
                            System.out.print("[ERROR] La placa debe tener entre 5 y 8 caracteres. Ingrese otra: ");
                        } else {
                            System.out.print("[ERROR] Ya existe un vehiculo con la placa " + placa + ". Ingrese otra: ");
                        }
                        placa = sc.nextLine().trim().toUpperCase();
                    }

                    // Modelo: no vacio
                    System.out.print("Modelo: ");
                    String modelo = sc.nextLine().trim();
                    while (modelo.isEmpty()) {
                        System.out.print("[ERROR] El modelo no puede estar vacio. Intente nuevamente: ");
                        modelo = sc.nextLine().trim();
                    }

                    // Tipo: SEDAN / CAMIONETA / MOTO
                    System.out.print("Tipo (SEDAN / CAMIONETA / MOTO): ");
                    String tipo = sc.nextLine();
                    while (!Vehiculo.esTipoValido(tipo)) {
                        System.out.print("[ERROR] Tipo invalido. Intente nuevamente: ");
                        tipo = sc.nextLine();
                    }

                    Vehiculo nuevo = new Vehiculo(placa, modelo, tipo);

                    // Asignar mecanico ahora? (S/N)
                    System.out.print("Desea asignar un mecanico ahora? (S/N): ");
                    String resp = sc.nextLine().trim().toUpperCase();
                    while (!resp.equals("S") && !resp.equals("N")) {
                        System.out.print("[ERROR] Responda S o N: ");
                        resp = sc.nextLine().trim().toUpperCase();
                    }

                    if (resp.equals("S")) {
                        if (mecanico1 == null && mecanico2 == null) {
                            System.out.println("[AVISO] No hay mecanicos registrados. El vehiculo queda SIN ASIGNAR.");
                        } else {
                            System.out.print("ID del mecanico a asignar: ");
                            String idMec = sc.nextLine().trim().toUpperCase();
                            Mecanico elegido = buscarMecanicoPorId(idMec, mecanico1, mecanico2);
                            while (elegido == null && !idMec.equals("NINGUNO")) {
                                System.out.print("[ERROR] No existe el mecanico " + idMec
                                        + ". Ingrese otro ID (o NINGUNO): ");
                                idMec = sc.nextLine().trim().toUpperCase();
                                elegido = buscarMecanicoPorId(idMec, mecanico1, mecanico2);
                            }
                            if (elegido != null && !nuevo.asignarMecanico(elegido)) {
                                System.out.println("[AVISO] " + elegido.getNombre()
                                        + " ya tiene 40.0 horas. El vehiculo queda SIN ASIGNAR.");
                            }
                        }
                    }

                    // Guardar en el primer espacio libre
                    if (vehiculo1 == null) {
                        vehiculo1 = nuevo;
                    } else if (vehiculo2 == null) {
                        vehiculo2 = nuevo;
                    } else {
                        vehiculo3 = nuevo;
                    }

                    Mecanico asignado = nuevo.getMecanicoAsignado();
                    if (asignado != null) {
                        System.out.println("[OK] Vehiculo " + nuevo.getPlaca() + " registrado y asignado a "
                                + asignado.getNombre() + " (" + asignado.getIdMecanico() + ").");
                    } else {
                        System.out.println("[OK] Vehiculo " + nuevo.getPlaca() + " registrado sin mecanico asignado.");
                    }
                    break;
                }

                case 3: { // ===== ASIGNAR / CAMBIAR MECANICO =====
                    System.out.println("--- ASIGNAR / CAMBIAR MECANICO ---");
                    System.out.print("Placa del vehiculo: ");
                    String placa = sc.nextLine().trim().toUpperCase();
                    Vehiculo v = buscarVehiculoPorPlaca(placa, vehiculo1, vehiculo2, vehiculo3);
                    if (v == null) {
                        System.out.println("[ERROR] No existe un vehiculo con la placa " + placa + ".");
                        break;
                    }
                    System.out.println("Mecanico actual: " + describirMecanico(v.getMecanicoAsignado()));

                    System.out.print("ID del nuevo mecanico (o NINGUNO para desasignar): ");
                    String idMec = sc.nextLine().trim().toUpperCase();

                    if (idMec.equals("NINGUNO")) {
                        v.asignarMecanico(null);
                        System.out.println("[OK] El vehiculo " + v.getPlaca() + " quedo SIN ASIGNAR.");
                        break;
                    }
                    Mecanico m = buscarMecanicoPorId(idMec, mecanico1, mecanico2);
                    if (m == null) {
                        System.out.println("[RECHAZADO] No existe un mecanico con el ID " + idMec + ".");
                    } else if (v.asignarMecanico(m)) {
                        System.out.println("[OK] Vehiculo " + v.getPlaca() + " asignado a "
                                + m.getNombre() + " (" + m.getIdMecanico() + ").");
                    } else {
                        System.out.println("[RECHAZADO] " + m.getNombre() + " (" + m.getIdMecanico()
                                + ") ya alcanzo el limite de 40.0 horas semanales.");
                    }
                    break;
                }

                case 4: { // ===== REGISTRAR REPARACIONES =====
                    System.out.println("--- REGISTRAR REPARACIONES ---");
                    System.out.print("Placa del vehiculo: ");
                    String placa = sc.nextLine().trim().toUpperCase();
                    Vehiculo v = buscarVehiculoPorPlaca(placa, vehiculo1, vehiculo2, vehiculo3);
                    if (v == null) {
                        System.out.println("[ERROR] No existe un vehiculo con la placa " + placa + ".");
                        break;
                    }
                    Mecanico m = v.getMecanicoAsignado();
                    if (m == null) {
                        System.out.println("[BLOQUEADO] El vehiculo " + v.getPlaca()
                                + " no tiene mecanico asignado. Use la opcion 3 primero.");
                        break;
                    }
                    System.out.println("Mecanico: " + describirMecanico(m) + " | Tarifa efectiva: $"
                            + m.calcularTarifaEfectiva() + " | Horas: " + m.getHorasAcumuladas() + " / 40.0");

                    System.out.print("Cantidad de reparaciones a registrar (1 - 5): ");
                    int cantidad = leerEntero(sc);
                    while (cantidad < 1 || cantidad > 5) {
                        System.out.print("[ERROR] Debe ser un numero entre 1 y 5: ");
                        cantidad = leerEntero(sc);
                    }

                    for (int i = 1; i <= cantidad; i++) {
                        System.out.println("Reparacion " + i + " de " + cantidad + ":");
                        System.out.print("  Horas de trabajo (1.0 - 20.0): ");
                        double horas = leerDouble(sc);
                        while (horas < 1.0 || horas > 20.0) {
                            System.out.print("  [ERROR] Las horas deben estar entre 1.0 y 20.0: ");
                            horas = leerDouble(sc);
                        }
                        System.out.print("  Costo de repuestos (>= 0.0): ");
                        double repuestos = leerDouble(sc);
                        while (repuestos < 0.0) {
                            System.out.print("  [ERROR] El costo no puede ser negativo: ");
                            repuestos = leerDouble(sc);
                        }

                        double resultado = v.registrarReparacion(horas, repuestos);
                        if (resultado == -2.0) {
                            System.out.println("  [RECHAZADO] Cupo de horas excedido: " + m.getNombre() + " tiene "
                                    + m.getHorasAcumuladas() + " h y con " + horas
                                    + " h superaria 40.0. No se registro.");
                        } else if (resultado == -1.0) {
                            System.out.println("  [ERROR] Datos invalidos. No se registro.");
                        } else {
                            System.out.println("  [OK] Costo de la reparacion: $" + resultado
                                    + " | Horas de " + m.getNombre() + ": " + m.getHorasAcumuladas() + " / 40.0");
                        }
                    }
                    System.out.println("Total facturado de " + v.getPlaca() + ": $" + v.getTotalFacturado()
                            + " | Reparaciones acumuladas: " + v.getCantidadReparaciones());
                    break;
                }

                case 5: { // ===== CONSULTAR FICHAS COMPLETAS =====
                    System.out.println("--- MECANICOS REGISTRADOS ---");
                    int contM = 0;
                    for (int i = 1; i <= 2; i++) {
                        Mecanico m = obtenerMecanicoPorIndice(i, mecanico1, mecanico2);
                        if (m != null) {
                            contM++;
                            System.out.println("[" + i + "] " + m.getIdMecanico() + " | " + m.getNombre()
                                    + " | " + m.getEspecialidad());
                            System.out.println("    Tarifa base: $" + m.getTarifaHora()
                                    + " | Tarifa efectiva: $" + m.calcularTarifaEfectiva()
                                    + " | Horas: " + m.getHorasAcumuladas() + " / 40.0");
                        }
                    }
                    if (contM == 0) {
                        System.out.println("No hay mecanicos registrados.");
                    }

                    System.out.println("--- VEHICULOS REGISTRADOS ---");
                    int contV = 0;
                    for (int i = 1; i <= 3; i++) {
                        Vehiculo v = obtenerVehiculoPorIndice(i, vehiculo1, vehiculo2, vehiculo3);
                        if (v != null) {
                            contV++;
                            System.out.println("[" + i + "] " + v.getPlaca() + " | " + v.getModelo()
                                    + " | " + v.getTipoVehiculo());
                            System.out.println("    Reparaciones: " + v.getCantidadReparaciones()
                                    + " | Total facturado: $" + v.getTotalFacturado());
                            System.out.println("    Mecanico: " + describirMecanico(v.getMecanicoAsignado()));
                        }
                    }
                    if (contV == 0) {
                        System.out.println("No hay vehiculos registrados.");
                    }
                    break;
                }

                case 6: { // ===== REPORTES Y ESTADISTICAS =====
                    System.out.println("--- REPORTES Y ESTADISTICAS ---");
                    if (mecanico1 == null && mecanico2 == null && vehiculo1 == null) {
                        System.out.println("No hay datos registrados para generar reportes.");
                        break;
                    }

                    // Recorrido de vehiculos con for + acceso por indice
                    double totalRecaudado = 0.0;
                    int totalReparaciones = 0;
                    int sinMecanico = 0;
                    int cantVehiculos = 0;
                    Vehiculo lider = null;
                    for (int i = 1; i <= 3; i++) {
                        Vehiculo v = obtenerVehiculoPorIndice(i, vehiculo1, vehiculo2, vehiculo3);
                        if (v != null) {
                            cantVehiculos++;
                            totalRecaudado = totalRecaudado + v.getTotalFacturado();
                            totalReparaciones = totalReparaciones + v.getCantidadReparaciones();
                            if (v.getMecanicoAsignado() == null) {
                                sinMecanico++;
                            }
                            // comparacion estricta: en empate gana el primero registrado
                            if (lider == null || v.getTotalFacturado() > lider.getTotalFacturado()) {
                                lider = v;
                            }
                        }
                    }
                    totalRecaudado = Math.round(totalRecaudado * 100.0) / 100.0;

                    // Recorrido de mecanicos con for + acceso por indice
                    double horasTotales = 0.0;
                    Mecanico masCarga = null;
                    for (int i = 1; i <= 2; i++) {
                        Mecanico m = obtenerMecanicoPorIndice(i, mecanico1, mecanico2);
                        if (m != null) {
                            horasTotales = horasTotales + m.getHorasAcumuladas();
                            if (masCarga == null || m.getHorasAcumuladas() > masCarga.getHorasAcumuladas()) {
                                masCarga = m;
                            }
                        }
                    }

                    // 1. Total recaudado
                    System.out.println("1. Total recaudado por el taller: $" + totalRecaudado);

                    // 2. Promedio por reparacion (sin dividir por cero)
                    if (totalReparaciones > 0) {
                        double promedio = Math.round(totalRecaudado / totalReparaciones * 100.0) / 100.0;
                        System.out.println("2. Promedio por reparacion: $" + promedio
                                + " (" + totalReparaciones + " reparaciones)");
                    } else {
                        System.out.println("2. Promedio por reparacion: $0.0 (aun no hay reparaciones)");
                    }

                    // 3. Mecanico con mayor carga de horas
                    if (masCarga != null) {
                        System.out.println("3. Mecanico con mayor carga: " + masCarga.getNombre() + " ("
                                + masCarga.getIdMecanico() + ") con " + masCarga.getHorasAcumuladas() + " / 40.0 h");
                    } else {
                        System.out.println("3. Mecanico con mayor carga: no hay mecanicos registrados.");
                    }

                    // 4. Vehiculos sin mecanico
                    System.out.println("4. Vehiculos sin mecanico asignado: " + sinMecanico
                            + " de " + cantVehiculos);

                    // 5. Vehiculo con mayor facturacion
                    if (lider != null) {
                        System.out.println("5. Vehiculo con mayor facturacion: " + lider.getPlaca() + " ("
                                + lider.getModelo() + ") con $" + lider.getTotalFacturado());
                    } else {
                        System.out.println("5. Vehiculo con mayor facturacion: no hay vehiculos registrados.");
                    }

                    // Metrica adicional
                    System.out.println("6. Horas totales trabajadas por el equipo: " + horasTotales + " h");
                    break;
                }

                case 7: // ===== SALIR =====
                    System.out.println("Gracias por usar AutoFix Pro. Hasta pronto!");
                    break;

                default:
                    System.out.println("[ERROR] Opcion invalida. Ingrese un numero entre 1 y 7.");
                    break;
            }
            System.out.println();
        } while (opcion != 7);

        sc.close();
    }

    // =====================================================================
    // METODOS STATIC AUXILIARES
    // =====================================================================

    /** Muestra el menu principal. */
    public static void imprimirMenu() {
        System.out.println("========================================");
        System.out.println("     SISTEMA DE GESTION AUTOFIX PRO");
        System.out.println("========================================");
        System.out.println("1. Registrar mecanico");
        System.out.println("2. Registrar vehiculo");
        System.out.println("3. Asignar o cambiar mecanico a vehiculo");
        System.out.println("4. Registrar reparaciones");
        System.out.println("5. Consultar fichas completas");
        System.out.println("6. Ver reportes y estadisticas");
        System.out.println("7. Salir");
    }

    /** Busca un mecanico por ID (ya normalizado). Devuelve null si no existe. */
    public static Mecanico buscarMecanicoPorId(String id, Mecanico m1, Mecanico m2) {
        if (m1 != null && m1.getIdMecanico().equals(id)) {
            return m1;
        }
        if (m2 != null && m2.getIdMecanico().equals(id)) {
            return m2;
        }
        return null;
    }

    /** Busca un vehiculo por placa (ya normalizada). Devuelve null si no existe. */
    public static Vehiculo buscarVehiculoPorPlaca(String placa, Vehiculo v1, Vehiculo v2, Vehiculo v3) {
        if (v1 != null && v1.getPlaca().equals(placa)) {
            return v1;
        }
        if (v2 != null && v2.getPlaca().equals(placa)) {
            return v2;
        }
        if (v3 != null && v3.getPlaca().equals(placa)) {
            return v3;
        }
        return null;
    }

    /** Traduce el indice 1 o 2 a la variable mecanico1 o mecanico2. */
    public static Mecanico obtenerMecanicoPorIndice(int indice, Mecanico m1, Mecanico m2) {
        switch (indice) {
            case 1:
                return m1;
            case 2:
                return m2;
            default:
                return null;
        }
    }

    /** Traduce el indice 1, 2 o 3 a la variable vehiculo1, vehiculo2 o vehiculo3. */
    public static Vehiculo obtenerVehiculoPorIndice(int indice, Vehiculo v1, Vehiculo v2, Vehiculo v3) {
        switch (indice) {
            case 1:
                return v1;
            case 2:
                return v2;
            case 3:
                return v3;
            default:
                return null;
        }
    }

    /** Texto "Nombre (ID) - ESPECIALIDAD" o "SIN ASIGNAR" si es null. */
    public static String describirMecanico(Mecanico m) {
        if (m == null) {
            return "SIN ASIGNAR";
        }
        return m.getNombre() + " (" + m.getIdMecanico() + ") - " + m.getEspecialidad();
    }

    /** Lee un int sin InputMismatchException y limpia el buffer. */
    public static int leerEntero(Scanner sc) {
        while (!sc.hasNextInt()) {
            sc.next();                              // descarta la entrada invalida
            sc.nextLine();
            System.out.print("[ERROR] Debe ingresar un numero entero. Intente nuevamente: ");
        }
        int valor = sc.nextInt();
        sc.nextLine();                              // limpia el salto de linea
        return valor;
    }

    /** Lee un double sin InputMismatchException y limpia el buffer. */
    public static double leerDouble(Scanner sc) {
        while (!sc.hasNextDouble()) {
            sc.next();                              // descarta la entrada invalida
            sc.nextLine();
            System.out.print("[ERROR] Debe ingresar un numero (ej. 12.5). Intente nuevamente: ");
        }
        double valor = sc.nextDouble();
        sc.nextLine();                              // limpia el salto de linea
        return valor;
    }
}
