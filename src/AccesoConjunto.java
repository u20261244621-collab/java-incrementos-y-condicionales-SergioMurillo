package javaapplication3;
import java.util.Scanner;
public class AccesoConjunto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Herramienta para leer teclado
        System.out.print("Tiene tarjeta? (si/no): ");
        String tarjeta = sc.next(); // Leemos la respuesta como texto
        // Primer filtro: Comparamos ignorando si escribe en mayúsculas o minúsculas
        if (tarjeta.equalsIgnoreCase("si")) {
            System.out.print("La tarjeta está activa? (si/no): ");
            String activa = sc.next();
            // Segundo filtro anidado: Solo entra aquí si TIENE tarjeta
            if (activa.equalsIgnoreCase("si")) {
                System.out.print("Tiene deudas? (si/no): ");
                String deudas = sc.next();
                // Tercer filtro anidado: Solo entra si tiene tarjeta Y está activa
                if (deudas.equalsIgnoreCase("no")) {
                    System.out.println("Acceso permitido."); // Pasó todos los filtros
                } else {
                    System.out.println("Acceso restringido por mora."); // Falló el de deudas
                }
            } else {
                System.out.println("Acceso restringido por tarjeta inactiva."); // Falló el de activa
            }
        } else {
            System.out.println("Acceso denegado por ausencia de tarjeta."); // Falló el primero
        }
        sc.close();
    }
}