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
public class TP2_11_MENDEZ {
    public static final double TASA_DESCUENTO = 0.10;

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        System.out.print("Ingrese el precio del producto: ");
        double precioProducto = scan.nextDouble();
        
        calcularDescuentoEspecial(precioProducto);
        
        scan.close();
    }

    /**
     * Calcula y muestra el descuento especial y el precio final.
     * Utiliza la tasa de descuento global.
     * * @param precio El precio base del producto.
     */
    public static void calcularDescuentoEspecial(double precio) {
        double descuentoAplicado = precio * TASA_DESCUENTO;
        
        double precioFinal = precio - descuentoAplicado;
        
        System.out.println("El descuento especial aplicado es: " + descuentoAplicado);
        System.out.println("El precio final con descuento es: " + precioFinal);
    }
}