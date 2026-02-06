import java.util.Scanner;

public class Ventas {
    static double totalVentas = 0;
    static int numeroVentas = 0;

    public static void main(String[] args) {
        capturarVentas();

        double total = calcularTotal();
        double promedio = calcularPromedio();

        System.out.println("Total vendido: $" + total);
        System.out.println("Promedio de ventas: $" + promedio);
        System.out.println("Número de ventas: " + numeroVentas);
    }
    public static void capturarVentas() {
        Scanner sc = new Scanner(System.in);
        double venta;

        System.out.print("Ingresa una venta (-1 para terminar): ");
        venta = sc.nextDouble();

        while (venta != -1) {
            totalVentas += venta;
            numeroVentas++;

            System.out.print("Ingresa una venta (-1 para terminar): ");
            venta = sc.nextDouble();
        }
    }
    public static double calcularTotal() {
        return totalVentas;
    }
    public static double calcularPromedio() {
        if (numeroVentas == 0) {
            return 0;
        }
        return totalVentas / numeroVentas;
    }
}