package javaapplication3;
import java.util.Scanner;
public class viajes{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Cuantos viajes ha realzado?:");
        int viajes = sc.nextInt();
        System.out.println("Tiene membresia activa?(si/no):");
        String membresia = sc.next();
        boolean activa = membresia.equalsIgnoreCase("si");
        boolean esOro = (viajes > 50 && activa == true);
        boolean esPlata = (viajes <= 50 && viajes >=20 && activa == true);
        boolean esBasica = (activa == false || viajes <=20);
        if (esOro) {
            System.out.println("Eres categoria oro");
            if (viajes>70)
                System.out.println("Y ademas, eres cliente VIP");
        }
        else if (esPlata) {
            System.out.println("Eres categoria plata");          
        }   else if (esBasica) {
            System.out.println("Eres categoria basica");
    } sc.close();
}   
}