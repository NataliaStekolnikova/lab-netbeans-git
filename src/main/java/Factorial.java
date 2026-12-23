import java.util.Scanner;

public class Factorial {

    // Metodo recursivo
    public static long factorial(int n) {
        // Caso base
        if (n == 0 || n == 1) {
            return 1;
        }
        // Caso recursivo
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un numero (0 a 20): ");
        int numero = sc.nextInt();

        if (numero < 0 || numero > 20) {
            System.out.println("[ERROR] El numero debe estar entre 0 y 20.");
        } else {
            long resultado = factorial(numero);
            System.out.println("El factorial de " + numero + " es: " + resultado);
        }

        System.out.println("Segundo mensaje: estoy en la rama develop.");
    }
}