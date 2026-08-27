package javaapplication3;
import java.util.Scanner;
public class creditobancario {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese sus ingresos mensuales: ");
        double ingresos = sc.nextDouble();
        System.out.print("Ingrese su puntaje de credito: ");
        int puntaje = sc.nextInt();
        System.out.print("Ingrese los años trabajando: ");
        int anos = sc.nextInt();
        // 1. Cliente Perfecto: Cumple las tres condiciones al mismo tiempo
        if (ingresos > 5000000 && puntaje > 700 && anos > 3) {
            System.out.println("Credito aprobado.");
            
        // 2. Cliente Condicionado: Cumple 2 de las 3 condiciones (evaluando las parejas posibles con ||)
        } else if ((ingresos > 5000000 && puntaje > 700) || (ingresos > 5000000 && anos > 3) || (puntaje > 700 && anos > 3)) {
            System.out.println("Credito condicionado.");
            
        // 3. Rechazado: Si no cumplió las tres ni ninguna combinación de dos
        } else {
            System.out.println("Credito rechazado.");
        }
        sc.close();
    }
}