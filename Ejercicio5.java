import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el radio: ");
        double r = sc.nextDouble();

        double area = Math.PI * r * r;
        double longitud = 2 * Math.PI * r;

        System.out.println("Área: " + area);
        System.out.println("Longitud: " + longitud);
    }
}
