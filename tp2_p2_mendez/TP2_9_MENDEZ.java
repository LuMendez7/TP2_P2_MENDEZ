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
public class TP2_9_MENDEZ {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Ingrese el precio del producto: ");
        double precioProducto = scan.nextDouble();

        System.out.print("Ingrese el peso del paquete en kg: ");
        double peso = scan.nextDouble();
        scan.nextLine(); // Consumir el salto de línea

        System.out.print("Ingrese la zona de envío (Nacional/Internacional): ");
        String zona = scan.nextLine();

        double costoEnvio = calcularCostoEnvio(peso, zona);
        double totalPagar = calcularTotalCompra(precioProducto, costoEnvio);
        
        System.out.println("El costo de envío es: " + costoEnvio);
        System.out.println("El total a pagar es: " + totalPagar);

        scan.close();
    }
    
    public static double calcularCostoEnvio(double peso, String zona) {
        String zonaFormateada = zona.toLowerCase(); 
        double costoPorKg;
        
        switch (zonaFormateada) {
            case "nacional":
                costoPorKg = 5.0;
                break;
            case "internacional":
                costoPorKg = 10.0;
                break;
            default:
                System.out.println("Zona de envío no válida. Se usará el costo por defecto.");
                costoPorKg = 5.0; 
        }
        
        return peso * costoPorKg;
    }

    public static double calcularTotalCompra(double precioProducto, double costoEnvio) {
        return precioProducto + costoEnvio;
    }
}

