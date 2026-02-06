import java.util.Scanner;

public class MetrosACentimetros {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa los metros: ");
        double metros = sc.nextDouble();
        double centimetros = convertirACentimetros(metros);
        System.out.println("Equivale a " + centimetros + " centímetros en total.");
    }
    public static double convertirACentimetros(double metros) {
        return metros * 100;
    }
}