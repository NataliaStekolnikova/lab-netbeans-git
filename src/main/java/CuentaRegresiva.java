package com.lab.java25;

public class CuentaRegresiva {

    public static void cuentaRegresiva(int n) {
        if (n <= 0) {
            System.out.println("¡Despegue!");
            return;
        }
        System.out.println(n);
        cuentaRegresiva(n - 1);
    }

    public static void main(String[] args) {
        cuentaRegresiva(5);
    }
}