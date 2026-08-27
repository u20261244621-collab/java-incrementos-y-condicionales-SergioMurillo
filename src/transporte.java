package javaapplication3;
import java.util.Scanner;
public class transporte {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese la calificacion (ej: 4,8): ");
        double calificacion = sc.nextDouble(); // Decimales para la nota
        System.out.print("Ingrese cantidad de viajes: ");
        int viajes = sc.nextInt(); // Entero para los viajes
       System.out.print("Esta disponible? (si/no): ");
        String respuesta = sc.next();
        boolean disponible = respuesta.equalsIgnoreCase("si"); // Usamos esto para que no tenga que escribir true o false
        // Evaluamos si cada condición individual es verdadera o falsa
        boolean c1 = calificacion >= 4.8; 
        boolean c2 = viajes > 500;
        boolean c3 = disponible;
        // Premium: Tiene que cumplir TODAS al mismo tiempo (c1 Y c2 Y c3)
        if (c1 && c2 && c3) {
            System.out.println("Asignado como conductor premium.");
        // Estándar: Cumple 2 de 3. Evaluamos todas las combinaciones posibles agrupadas con || (O)
        } else if ((c1 && c2) || (c1 && c3) || (c2 && c3)) {
            System.out.println("Asignado como conductor estándar.");
        // Otro caso: Si solo cumple 1 o ninguna, cae aquí por descarte
        } else {
            System.out.println("No podrá ser asignado.");
        }
        sc.close();
    }
}