package javaapplication3;

public class TallerJava {

    public static void main(String[] args) {
        
        System.out.println("--- 2.1 EN UNA ASIGNACION ---");
        int x = 10;
        int y = ++x;
        System.out.println("Preincremento: x subio a " + x + ", y recibio " + y);

        int m = 10;
        int n = m++;
        System.out.println("Posincremento: m subio a " + m + ", n recibio el original " + n);

        System.out.println("\n--- 2.2 EN UNA OPERACION MATEMATICA ---");
        int p = 4;
        int resultado1 = (++p) * 2;
        System.out.println("Preincremento: p paso a " + p + " antes de multiplicar. Resultado: " + resultado1);

        int q = 4;
        int resultado2 = (q++) * 2;
        System.out.println("Posincremento: q multiplico como 4 y luego paso a " + q + ". Resultado: " + resultado2);

        System.out.println("\n--- 2.3 DENTRO DE UN CICLO FOR ---");
        System.out.print("Ciclo con i++: ");
        for (int i = 0; i < 3; i++) {
            System.out.print(i + " ");
        }
        
        System.out.print("\nCiclo con ++j: ");
        for (int j = 0; j < 3; ++j) {
            System.out.print(j + " ");
        }
        System.out.println("\nAmbos ciclos dan la misma salida porque el incremento es aislado.");
    }
}