import java.util.Scanner;

public class Ejercicio1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("La edad de Juan: ");
        int edadJuan = sc.nextInt();
        int edadAlberto = (2 * edadJuan) / 3;
        int edadAna = (4 * edadJuan) / 3;
        int edadMama = edadJuan + edadAlberto + edadAna;

        System.out.println("LAS EDADES SON: ");
        System.out.println("ALBERTO: " + edadAlberto  + " JUAN: " + edadJuan);
        System.out.println("ANA: " + edadAna  + " MAMA: " + edadMama);
    }
}



