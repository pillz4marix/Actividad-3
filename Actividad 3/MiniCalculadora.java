import java.util.Scanner;

public class MiniCalculadora {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Menú de opciones:");
        System.out.println("1. Sumar");
        System.out.println("2. Restar");
        System.out.print("Elige una opción: ");
        int opcion = sc.nextInt();
        System.out.print("Ingresa el primer número: ");
        int num1 = sc.nextInt();

        System.out.print("Ingresa el segundo número: ");
        int num2 = sc.nextInt();
        switch (opcion) {
            case 1:
                System.out.println("Resultado: " + sumar(num1, num2));
                break;
            case 2:
                System.out.println("Resultado: " + restar(num1, num2));
                break;
            default:
                System.out.println("Opción no válida");
        }
    }

    public static int sumar(int a, int b) {
        return a + b;
    }

    public static int restar(int a, int b) {
        return a - b;
    }
}