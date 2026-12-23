public class EjemploVariables {
    public static void main(String[] args) {
        String producto = "Teclado Mecánico";
        int stock = 15;
        double precioUnitario = 49.50;
        boolean disponible = true;

        double valorInventario = stock * precioUnitario;
        System.out.println("Producto: " + producto + " | Total: " + valorInventario);
    }
}