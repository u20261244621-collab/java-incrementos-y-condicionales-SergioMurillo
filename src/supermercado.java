package javaapplication3;
import java.util.Scanner;
public class supermercado {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese el valor de la compra: $");
        double valorCompra = scanner.nextDouble();
        double porcentajeDescuento = 0;
        if (valorCompra < 100000) {
            porcentajeDescuento = 0.0;
        } else if (valorCompra <= 300000) {
            porcentajeDescuento = 0.10;
        } else if (valorCompra <= 500000) {
            porcentajeDescuento = 0.15;
        } else {
            porcentajeDescuento = 0.20;
        }
        double valorDescontado = valorCompra * porcentajeDescuento;
        double totalPagar = valorCompra - valorDescontado;
        System.out.println("--- RESUMEN DE COMPRA ---");
        System.out.println("Descuento aplicado: " + (int)(porcentajeDescuento * 100) + "%");
        System.out.println("Valor descontado: $" + valorDescontado);
        System.out.println("Total a pagar: $" + totalPagar);
        scanner.close();
    }
}