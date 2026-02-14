import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un número: ");
        int n = sc.nextInt();

        System.out.println("Cuadrado: " + (n * n));
        System.out.println("Cubo: " + (n * n * n));
    }
}
