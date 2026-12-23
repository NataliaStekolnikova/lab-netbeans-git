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
public class Ejercicio3_2_par_impar {
    
    public static void main (String[] args){
    
    Scanner sc = new Scanner(System.in);    
    int N;
    System.out.println("Introduce N:");
    N = sc.nextInt();
    
    if (N%2==0) {
    System.out.println("N "+N+" es par");
    }
    else {
    System.out.println(" N "+ N +" es impar ");
    
    }    
    
    
    
    }
}
