package com.lab.java25.labjava25;
import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int numero;
        int sumaTotal = 0;
        System.out.println("Introduce numeros (0 para terminar):");
        
        do {
            System.out.print("Numero: ");
            numero = sc.nextInt();
            if (numero > 0) {
                sumaTotal += numero;
            }
        } while (numero != 0);
        
        System.out.println("Suma total de positivos: " + sumaTotal);
        sc.close();
    }
}
