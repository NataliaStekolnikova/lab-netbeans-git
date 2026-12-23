import java.util.Scanner;

/**
 * Actividad complementaria (b): lee cuatro números diferentes
 * e imprime el mayor y el menor de ellos.
 */
public class Ejercicio1_1 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduzca el valor de A: ");
        double a = teclado.nextDouble();
        System.out.print("Introduzca el valor de B: ");
        double b = teclado.nextDouble();
        System.out.print("Introduzca el valor de C: ");
        double c = teclado.nextDouble();
        System.out.print("Introduzca el valor de D: ");
        double d = teclado.nextDouble();

        if (a == b || a == c || a == d || b == c || b == d || c == d) {
            System.out.println("ALERTA: se introdujeron valores iguales. Los cuatro valores deben ser distintos.");
        } else {
            double mayor = a;
            double menor = a;

            if (b > mayor) mayor = b;
            if (c > mayor) mayor = c;
            if (d > mayor) mayor = d;

            if (b < menor) menor = b;
            if (c < menor) menor = c;
            if (d < menor) menor = d;

            System.out.println("El mayor es: " + mayor);
            System.out.println("El menor es: " + menor);
        }

        teclado.close();
    }
}
