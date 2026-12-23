import java.util.Scanner;

/**
 * Ejercicio No. 1 — Mayor, menor y validación de igualdad entre tres números.
 * Lee A, B y C, verifica que sean distintos e imprime el mayor y el menor.
 */
public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Introduzca el valor de A: ");
        double a = teclado.nextDouble();
        System.out.print("Introduzca el valor de B: ");
        double b = teclado.nextDouble();
        System.out.print("Introduzca el valor de C: ");
        double c = teclado.nextDouble();
        if (a == b || a == c || b == c) {
            System.out.println("ALERTA: se introdujeron valores iguales. Los tres valores deben ser distintos.");
        } else {
            double mayor;
            double menor;
    
            if (a > b && a > c) {
                mayor = a;
            } else if (b > c) {
                mayor = b;
            } else {
                mayor = c;
            }
 
            if (a < b && a < c) {
                menor = a;
            } else if (b < c) {
                menor = b;
            } else {
                menor = c;
            }

            System.out.println("El mayor es: " + mayor);
            System.out.println("El menor es: " + menor);
        }
        teclado.close();
    }
}
