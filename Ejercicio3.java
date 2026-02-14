import java.util.Scanner;
public class Ejercicio3 {
    public static void main(String[] args) {

        double horas = 48;
        double valorHora = 5000;

        double salarioBruto = horas * valorHora;
        double retencion = salarioBruto * 0.125;
        double salarioNeto = salarioBruto - retencion;

        System.out.println("Salario bruto: $" + salarioBruto);
        System.out.println("Retención: $" + retencion);
        System.out.println("Salario neto: $" + salarioNeto);
    }
}

