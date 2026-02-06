import java.util.Scanner;

public class ParOImpar {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa un número entero: ");
        int numero = sc.nextInt();
        boolean resultado = esPar(numero);
        if (resultado) {
            System.out.println("El número es par");
        } else {
            System.out.println("El número es impar");
        }
    }
    public static boolean esPar(int num) {
        return num % 2 == 0;
    }
}
