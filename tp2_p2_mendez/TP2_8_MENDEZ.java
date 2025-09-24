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
public class TP2_8_MENDEZ {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Ingrese el precio base del producto: ");
        double precioBase = scan.nextDouble();

        System.out.print("Ingrese el impuesto en porcentaje (Ejemplo: 10 para 10%): ");
        double impuestoPorcentaje = scan.nextDouble();

        System.out.print("Ingrese el descuento en porcentaje (Ejemplo: 5 para 5%): ");
        double descuentoPorcentaje = scan.nextDouble();

        double precioFinal = calcularPrecioFinal(precioBase, impuestoPorcentaje, descuentoPorcentaje);

        System.out.println("El precio final del producto es: " + precioFinal);

        scan.close();
    }

    /**
     * Calcula el precio final de un producto aplicando un impuesto y un descuento.
     *
     * @param precioBase          El precio base del producto.
     * @param impuestoPorcentaje  El porcentaje de impuesto a aplicar.
     * @param descuentoPorcentaje El porcentaje de descuento a aplicar.
     * @return El precio final después de impuestos y descuentos.
     */
    public static double calcularPrecioFinal(double precioBase, double impuestoPorcentaje, double descuentoPorcentaje) {

        double impuestoDecimal = impuestoPorcentaje / 100.0;
        double descuentoDecimal = descuentoPorcentaje / 100.0;

        return precioBase + (precioBase * impuestoDecimal) - (precioBase * descuentoDecimal);
    }
}  
