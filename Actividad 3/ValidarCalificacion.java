import java.util.Scanner;

public class ValidarCalificacion {

    public static void main(String[] args) {
        // main NO valida
        int calificacion = pedirCalificacionValida();
        System.out.println("Calificación válida ingresada: " + calificacion);
    }

    // Método que valida usando un ciclo
    public static int pedirCalificacionValida() {
        Scanner sc = new Scanner(System.in);
        int calificacion;

        do {
            System.out.print("Ingresa una calificación entre 0 y 100: ");
            calificacion = sc.nextInt();
        } while (calificacion < 0 || calificacion > 100);

        return calificacion;
    }
}