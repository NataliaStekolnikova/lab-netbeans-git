/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lab.java25.ironcodegym;

import java.util.Locale;
import java.util.Scanner;

/**
 * Clase principal: menu de consola de IronCode Gym.
 * Los socios se guardan SOLO en tres variables: socio1, socio2 y socio3
 * (sin arreglos ni colecciones).
 */
public class SistemaGimnasio {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);            // para leer decimales con punto: 64.0

        // ---------- LOS TRES "CAJONES" PARA LOS SOCIOS ----------
        Socio socio1 = null;
        Socio socio2 = null;
        Socio socio3 = null;
        int totalRegistrados = 0;           // contador de socios registrados

        int opcion;

        // ---------- MENU PRINCIPAL: se repite hasta elegir 6 ----------
        do {
            mostrarMenu(totalRegistrados);
            System.out.print("Seleccione una opcion (1-6): ");
            opcion = leerEntero(sc);

            switch (opcion) {

                case 1: // ===== REGISTRAR NUEVO SOCIO =====
                    if (totalRegistrados == 3) {
                        System.out.println();
                        System.out.println("[!] Cupo lleno. Ya se registraron los 3 socios maximos.");
                        break;
                    }
                    System.out.println();
                    System.out.println("--- REGISTRO DE NUEVO SOCIO ---");

                    // ID: do-while hasta que sea > 0 y no este repetido
                    int id;
                    boolean idValido;
                    do {
                        System.out.print("ID del socio (mayor a 0): ");
                        id = leerEntero(sc);
                        idValido = false;
                        if (id <= 0) {
                            System.out.println("Error: El ID debe ser mayor a 0.");
                        } else if (buscarSocio(id, socio1, socio2, socio3) != null) {
                            System.out.println("Error: Ese ID ya pertenece a otro socio.");
                        } else {
                            idValido = true;
                        }
                    } while (!idValido);

                    // Nombre: while hasta que no este vacio
                    System.out.print("Nombre completo: ");
                    String nombre = sc.nextLine().trim();
                    while (nombre.isEmpty()) {
                        System.out.print("Error: El nombre no puede estar vacio. Reintente: ");
                        nombre = sc.nextLine().trim();
                    }

                    // Peso: while hasta que 30.0 < peso <= 250.0
                    System.out.print("Peso en kg (mayor a 30.0 hasta 250.0): ");
                    double peso = leerDecimal(sc);
                    while (peso <= 30.0 || peso > 250.0) {
                        System.out.print("Error: Peso fuera de rango. Reintente: ");
                        peso = leerDecimal(sc);
                    }

                    // Altura: while hasta que 1.20 <= altura <= 2.30
                    System.out.print("Altura en metros (1.20 a 2.30): ");
                    double altura = leerDecimal(sc);
                    while (altura < 1.20 || altura > 2.30) {
                        System.out.print("Error: Altura fuera de rango. Reintente: ");
                        altura = leerDecimal(sc);
                    }

                    // Plan: while hasta BASICO, PREMIUM o VIP
                    String plan = leerPlan(sc, "Tipo de plan (BASICO / PREMIUM / VIP): ");

                    // Crear el socio y guardarlo en la primera variable libre
                    Socio nuevo = new Socio(id, nombre, peso, altura, plan);
                    if (socio1 == null) {
                        socio1 = nuevo;
                    } else if (socio2 == null) {
                        socio2 = nuevo;
                    } else {
                        socio3 = nuevo;
                    }
                    totalRegistrados++;

                    System.out.println();
                    System.out.println("[OK] Socio registrado exitosamente.");
                    System.out.println("--------------------------------------------------");
                    System.out.println(nuevo.mostrarResumen());
                    System.out.println("--------------------------------------------------");
                    break;

                case 2: // ===== CONSULTAR FICHAS =====
                    System.out.println();
                    if (totalRegistrados == 0) {
                        System.out.println("[!] No hay socios registrados todavia.");
                        break;
                    }
                    System.out.println("--- FICHAS DE SOCIOS REGISTRADOS ---");
                    System.out.println("--------------------------------------------------");
                    for (int i = 1; i <= 3; i++) {
                        Socio s = obtenerSocioPorIndice(i, socio1, socio2, socio3);
                        if (s != null) {
                            System.out.println(s.mostrarResumen());
                            System.out.println("--------------------------------------------------");
                        }
                    }
                    break;

                case 3: // ===== REGISTRAR SESIONES DE ENTRENAMIENTO =====
                    System.out.print("Ingrese el ID del socio: ");
                    int idEntreno = leerEntero(sc);
                    Socio socioEntreno = buscarSocio(idEntreno, socio1, socio2, socio3);

                    if (socioEntreno == null) {
                        System.out.println();
                        System.out.println("[!] No existe ningun socio con el ID " + idEntreno + ".");
                        break;
                    }
                    if (!socioEntreno.isActivo()) {
                        System.out.println();
                        System.out.println("[!] Accion bloqueada: La membresia de "
                                + socioEntreno.getNombre() + " esta INACTIVA.");
                        break;
                    }

                    // Cantidad de sesiones: while hasta que este entre 1 y 7
                    System.out.print("Cuantas sesiones desea registrar (1 a 7)?: ");
                    int cantidad = leerEntero(sc);
                    while (cantidad < 1 || cantidad > 7) {
                        System.out.print("Error: Cantidad invalida (1 a 7). Reintente: ");
                        cantidad = leerEntero(sc);
                    }

                    // Minutos de cada sesion: for + reintento si el metodo devuelve false
                    for (int i = 1; i <= cantidad; i++) {
                        System.out.print("Minutos de la sesion #" + i + " (10 a 240): ");
                        int minutos = leerEntero(sc);
                        while (!socioEntreno.registrarEntrenamiento(minutos)) {
                            System.out.print("Error: Duracion invalida (10 a 240 min). Reintente: ");
                            minutos = leerEntero(sc);
                        }
                    }

                    System.out.println();
                    System.out.println("[OK] Sesiones registradas para " + socioEntreno.getNombre() + ".");
                    System.out.println("Total acumulado: " + socioEntreno.getMinutosEntrenados() + " min"
                            + " | Descuento: " + Math.round(socioEntreno.calcularPorcentajeDescuento() * 100) + "%"
                            + " | Nueva cuota: $" + socioEntreno.calcularCuotaMensual());
                    break;

                case 4: // ===== MODIFICAR PLAN O ESTADO =====
                    System.out.print("Ingrese el ID del socio a modificar: ");
                    int idModificar = leerEntero(sc);
                    Socio socioMod = buscarSocio(idModificar, socio1, socio2, socio3);

                    if (socioMod == null) {
                        System.out.println();
                        System.out.println("[!] No existe ningun socio con el ID " + idModificar + ".");
                        break;
                    }

                    System.out.println();
                    System.out.println("Socio: " + socioMod.getNombre()
                            + " | Plan actual: " + socioMod.getTipoPlan()
                            + " | Estado: " + (socioMod.isActivo() ? "ACTIVO" : "INACTIVO"));
                    System.out.println("  1. Cambiar tipo de plan");
                    System.out.println("  2. Activar / Pausar membresia");
                    System.out.print("Elija una opcion (1-2): ");
                    int subopcion = leerEntero(sc);

                    switch (subopcion) {
                        case 1:
                            String nuevoPlan = leerPlan(sc, "Nuevo plan (BASICO / PREMIUM / VIP): ");
                            socioMod.setTipoPlan(nuevoPlan);
                            System.out.println();
                            System.out.println("[OK] Plan actualizado a " + socioMod.getTipoPlan()
                                    + ". Nueva cuota mensual: $" + socioMod.calcularCuotaMensual());
                            break;
                        case 2:
                            socioMod.setActivo(!socioMod.isActivo());   // invertir true <-> false
                            System.out.println();
                            System.out.println("[OK] Estado actualizado a "
                                    + (socioMod.isActivo() ? "ACTIVO" : "INACTIVO")
                                    + ". Nueva cuota mensual: $" + socioMod.calcularCuotaMensual());
                            break;
                        default:
                            System.out.println();
                            System.out.println("[!] Opcion no valida. No se realizo ningun cambio.");
                            break;
                    }
                    break;

                case 5: // ===== REPORTES Y ESTADISTICAS =====
                    System.out.println();
                    if (totalRegistrados == 0) {
                        System.out.println("[!] No existen datos suficientes para generar reportes.");
                        break;
                    }

                    double recaudacion = 0.0;
                    double sumaIMC = 0.0;
                    int enPesoNormal = 0;
                    int activos = 0;
                    int inactivos = 0;
                    int conDescuento = 0;
                    Socio lider = null;

                    for (int i = 1; i <= 3; i++) {
                        Socio s = obtenerSocioPorIndice(i, socio1, socio2, socio3);
                        if (s != null) {
                            sumaIMC = sumaIMC + s.calcularIMC();
                            if (s.obtenerCategoriaIMC().equals("Peso normal")) {
                                enPesoNormal++;
                            }
                            if (s.isActivo()) {
                                activos++;
                                recaudacion = recaudacion + s.calcularCuotaMensual();
                                if (s.calcularPorcentajeDescuento() > 0) {
                                    conDescuento++;
                                }
                            } else {
                                inactivos++;
                            }
                            // ">" (y no ">="): en caso de empate se queda el primero registrado
                            if (lider == null || s.getMinutosEntrenados() > lider.getMinutosEntrenados()) {
                                lider = s;
                            }
                        }
                    }

                    double imcPromedio = sumaIMC / totalRegistrados;
                    recaudacion = Math.round(recaudacion * 100) / 100.0;

                    System.out.println("==================================================");
                    System.out.println("       REPORTES Y ESTADISTICAS DEL GIMNASIO");
                    System.out.println("==================================================");
                    System.out.println("1. Recaudacion mensual total (activos): $" + recaudacion);
                    System.out.println("2. IMC promedio: " + String.format(Locale.US, "%.2f", imcPromedio)
                            + " | Socios en Peso normal: " + enPesoNormal);
                    if (lider.getMinutosEntrenados() > 0) {
                        System.out.println("3. Lider de entrenamiento: " + lider.getNombre()
                                + " (" + lider.getMinutosEntrenados() + " minutos)");
                    } else {
                        System.out.println("3. Lider de entrenamiento: Aun no hay sesiones registradas.");
                    }
                    System.out.println("4. Membresias: " + activos + (activos == 1 ? " activa" : " activas")
                            + " | " + inactivos + (inactivos == 1 ? " inactiva" : " inactivas")
                            + " | " + conDescuento + " con descuento aplicado");
                    System.out.println("==================================================");
                    break;

                case 6: // ===== SALIR =====
                    System.out.println();
                    System.out.println("Gracias por usar IronCode Gym. Hasta pronto!");
                    break;

                default: // ===== OPCION FUERA DE RANGO =====
                    System.out.println();
                    System.out.println("[!] Opcion no valida. Elija un numero del 1 al 6.");
                    break;
            }
        } while (opcion != 6);

        sc.close();
    }

    // =====================================================================
    //                     METODOS STATIC AUXILIARES
    // =====================================================================

    /** Imprime el menu principal con el numero de socios registrados. */
    public static void mostrarMenu(int totalRegistrados) {
        System.out.println();
        System.out.println("==================================================");
        System.out.println("        IRONCODE GYM - GESTION DE SOCIOS");
        System.out.println("==================================================");
        System.out.println("  Socios registrados: " + totalRegistrados + " / 3");
        System.out.println("--------------------------------------------------");
        System.out.println("  1. Registrar nuevo socio");
        System.out.println("  2. Consultar fichas de socios");
        System.out.println("  3. Registrar sesiones de entrenamiento");
        System.out.println("  4. Modificar plan o estado de membresia");
        System.out.println("  5. Ver reportes y estadisticas del gimnasio");
        System.out.println("  6. Salir");
        System.out.println("==================================================");
    }

    /** Busca un socio por su ID. Si no lo encuentra, devuelve null. */
    public static Socio buscarSocio(int idBuscado, Socio s1, Socio s2, Socio s3) {
        if (s1 != null && s1.getId() == idBuscado) {
            return s1;
        }
        if (s2 != null && s2.getId() == idBuscado) {
            return s2;
        }
        if (s3 != null && s3.getId() == idBuscado) {
            return s3;
        }
        return null;
    }

    /** Devuelve el socio de la posicion 1, 2 o 3 (puede ser null si esta vacia). */
    public static Socio obtenerSocioPorIndice(int indice, Socio s1, Socio s2, Socio s3) {
        switch (indice) {
            case 1:
                return s1;
            case 2:
                return s2;
            case 3:
                return s3;
            default:
                return null;
        }
    }

    /** Lee un entero. Si se escribe texto, avisa y vuelve a pedirlo (mejora opcional RNF e). */
    public static int leerEntero(Scanner sc) {
        while (!sc.hasNextInt()) {
            sc.nextLine();                  // descartar la linea con texto
            System.out.print("Error: Debe escribir un numero entero. Reintente: ");
        }
        int valor = sc.nextInt();
        sc.nextLine();                      // consumir el "Enter" que queda
        return valor;
    }

    /** Lee un decimal. Si se escribe texto, avisa y vuelve a pedirlo (mejora opcional RNF e). */
    public static double leerDecimal(Scanner sc) {
        while (!sc.hasNextDouble()) {
            sc.nextLine();
            System.out.print("Error: Debe escribir un numero. Reintente: ");
        }
        double valor = sc.nextDouble();
        sc.nextLine();
        return valor;
    }

    /** Pide un plan hasta que sea BASICO, PREMIUM o VIP. Lo devuelve en mayusculas. */
    public static String leerPlan(Scanner sc, String mensaje) {
        System.out.print(mensaje);
        String plan = sc.nextLine().trim().toUpperCase();
        while (!Socio.esPlanValido(plan)) {
            System.out.print("Error: Plan invalido. Escriba BASICO, PREMIUM o VIP: ");
            plan = sc.nextLine().trim().toUpperCase();
        }
        return plan;
    }
}
