package com.lab.java25.labjava25;

import java.util.Locale;
import java.util.Scanner;

public class Ejercicio2 {

    public static void main(String[] args) {
       
        Scanner teclado = new Scanner(System.in).useLocale(Locale.US);

        // ===== Parte 1: Cilindro =====
        System.out.println("=== Ejercicio 2.1: Area total y volumen de un cilindro ===");
        System.out.print("Ingrese el radio R: ");
        double r = teclado.nextDouble();
        System.out.print("Ingrese la altura H: ");
        double h = teclado.nextDouble();

        if (r <= 0 || h <= 0) {
            System.out.println("Error: R y H deben ser mayores que 0.");
        } else {
            double areaLateral = 2 * Math.PI * r * h;   
            double areaBases   = 2 * Math.PI * r * r;   
            double areaTotal   = areaLateral + areaBases;
            double volumen     = Math.PI * r * r * h;

            System.out.printf(Locale.US, "Area lateral : %.2f%n", areaLateral);
            System.out.printf(Locale.US, "Area de bases: %.2f%n", areaBases);
            System.out.printf(Locale.US, "Area total   : %.2f%n", areaTotal);
            System.out.printf(Locale.US, "Volumen      : %.2f%n", volumen);
        }

        // ===== Parte 2: Rectángulo =====
        System.out.println();
        System.out.println("=== Ejercicio 2.2: Area de un rectangulo ===");
        System.out.print("Ingrese la base B: ");
        double b = teclado.nextDouble();
        System.out.print("Ingrese la altura H: ");
        double hr = teclado.nextDouble();

        if (b <= 0 || hr <= 0) {
            System.out.println("Error: B y H deben ser mayores que 0.");
        } else {
            double areaRect = b * hr;
            System.out.printf(Locale.US, "Area del rectangulo: %.2f%n", areaRect);
        }

        teclado.close();
    }
}