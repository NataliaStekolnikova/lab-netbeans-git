/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lab.java25.labjava25;
import java.util.Scanner;

/**
 *
 * @author natal
 */
public class CineApolo {
    
    public static void main(String[] args) {
        // ---------- CONSTANTES (datos fijos del enunciado) ----------
        final double PRECIO_ENTRADA = 8.00;        // precio unico de cada entrada
        final int MINIMO_PARA_DESCUENTO = 4;       // desde 4 entradas hay descuento
        final double PORCENTAJE_DESCUENTO = 0.10;  // 10 %

        // ---------- ACUMULADORES Y CONTADORES (todo el dia) ----------
        int totalEntradasVendidas = 0;     // acumulador de entradas vendidas
        double totalRecaudado = 0.0;       // acumulador de dinero recaudado
        int totalCortesias = 0;            // acumulador de entradas regaladas

        // ---------- VARIABLES AUXILIARES ----------
        int opcion;                        // opcion elegida en el menu
        int cantidad;                      // entradas de una operacion
        double subtotal;                   // cantidad * precio
        double descuento;                  // dinero que se descuenta
        double totalPagar;                 // subtotal - descuento

        Scanner teclado = new Scanner(System.in);

        // ---------- MENU PRINCIPAL: se repite hasta elegir 4 ----------
        do {
            System.out.println();
            System.out.println("===== TAQUILLA CINE APOLO =====");
            System.out.println("1. Vender entradas");
            System.out.println("2. Emitir entradas de cortesia");
            System.out.println("3. Ver resumen de ventas");
            System.out.println("4. Salir");
            System.out.print("Elija una opcion: ");

            if (teclado.hasNextInt()) {
                opcion = teclado.nextInt();
            } else {
                teclado.next();            // descartar lo que no es un numero
                opcion = -1;               // se tratara como opcion invalida
            }

            switch (opcion) {
                case 1: // ===== VENDER ENTRADAS =====
                    // Validacion: repetir hasta que la cantidad sea mayor que 0
                    do {
                        System.out.print("Cuantas entradas desea comprar? ");
                        if (teclado.hasNextInt()) {
                            cantidad = teclado.nextInt();
                        } else {
                            teclado.next();
                            cantidad = 0;
                        }
                        if (cantidad <= 0) {
                            System.out.println("Error: la cantidad debe ser mayor que 0. Intente de nuevo.");
                        }
                    } while (cantidad <= 0);

                    // Calculos
                    subtotal = cantidad * PRECIO_ENTRADA;
                    if (cantidad >= MINIMO_PARA_DESCUENTO) {
                        descuento = subtotal * PORCENTAJE_DESCUENTO;
                    } else {
                        descuento = 0.0;
                    }
                    totalPagar = subtotal - descuento;

                    // Mostrar el ticket de la venta
                    System.out.println("----- Detalle de la venta -----");
                    System.out.println("Entradas:        " + cantidad);
                    System.out.printf("Subtotal:        %.2f EUR%n", subtotal);
                    if (descuento > 0) {
                        System.out.printf("Descuento (10%%): -%.2f EUR%n", descuento);
                    } else {
                        System.out.println("Descuento:       no aplica (menos de 4 entradas)");
                    }
                    System.out.printf("TOTAL A PAGAR:   %.2f EUR%n", totalPagar);

                    // Registrar la venta en los acumuladores
                    totalEntradasVendidas = totalEntradasVendidas + cantidad;
                    totalRecaudado = totalRecaudado + totalPagar;
                    System.out.println("Venta registrada correctamente.");
                    break;

                case 2: // ===== ENTRADAS DE CORTESIA =====
                    do {
                        System.out.print("Cuantas entradas de cortesia desea emitir? ");
                        if (teclado.hasNextInt()) {
                            cantidad = teclado.nextInt();
                        } else {
                            teclado.next();
                            cantidad = 0;
                        }
                        if (cantidad <= 0) {
                            System.out.println("Error: la cantidad debe ser mayor que 0. Intente de nuevo.");
                        }
                    } while (cantidad <= 0);

                    // Bucle for: imprime cada entrada numerada en orden
                    for (int i = 1; i <= cantidad; i++) {
                        System.out.println("Imprimiendo entrada de cortesia #" + i + "...");
                    }
                    totalCortesias = totalCortesias + cantidad;
                    System.out.println("Se emitieron " + cantidad + " entradas de cortesia.");
                    break;

                case 3: // ===== RESUMEN DE VENTAS =====
                    System.out.println("----- Resumen de ventas -----");
                    if (totalEntradasVendidas == 0) {
                        System.out.println("Aun no se han realizado ventas.");
                    } else {
                        System.out.println("Entradas vendidas:  " + totalEntradasVendidas);
                        System.out.printf("Dinero recaudado:   %.2f EUR%n", totalRecaudado);
                    }
                    System.out.println("Entradas de cortesia emitidas: " + totalCortesias);
                    break;

                case 4: // ===== SALIR =====
                    System.out.println("Gracias por usar la taquilla de Cine Apolo. Hasta pronto!");
                    break;

                default: // ===== OPCION INEXISTENTE =====
                    System.out.println("Error: opcion no valida. Elija una opcion del 1 al 4.");
            }
        } while (opcion != 4);

        teclado.close();
    }
}
