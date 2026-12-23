package com.lab.java25;

public class CuentaRegresiva2 {

    public static void cuentaRegresiva2(int n) {

        if (n <= 0) {
            System.out.println("¡Despegue!");
            return;
        }

        cuentaRegresiva2(n - 1);

        System.out.println(n);
    }

    public static void main(String[] args) {
        cuentaRegresiva2(5);
    }
}