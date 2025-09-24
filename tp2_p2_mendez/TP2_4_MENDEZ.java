/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp2_p2_mendez;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class TP2_4_MENDEZ {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Ingrese el precio del producto: ");
        double precioOriginal = scan.nextDouble();

        System.out.print("Ingrese la categoría del producto (A, B o C): ");
        String categoria = scan.next().toUpperCase(); 

        double descuento = 0.0;
        double precioFinal = 0.0;
        
        switch (categoria) {
            case "A":
                descuento = 0.10;
                break;
            case "B":
                descuento = 0.15; 
                break;
            case "C":
                descuento = 0.20; 
                break;
            default:
                System.out.println("Categoría no válida. No se aplicará descuento.");
                descuento = 0.0;
                break;
        }

        precioFinal = precioOriginal - (precioOriginal * descuento);

          System.out.println("--- Resumen ---");
        System.out.println("Precio original: " + precioOriginal);
        System.out.println("Descuento aplicado: " + (descuento * 100) + "%");
        System.out.println("Precio final: " + precioFinal);
        
        scan.close();
    }
}
