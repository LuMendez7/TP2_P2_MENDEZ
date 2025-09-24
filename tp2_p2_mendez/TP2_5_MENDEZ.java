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
public class TP2_5_MENDEZ {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int numero;
        int sumaPares = 0;

        System.out.println("Ingresa números para sumarlos (ingresa 0 para terminar).");

        do {
            System.out.print("Ingrese un número: ");
            numero = scan.nextInt();
            
            if (numero != 0 && numero % 2 == 0) {
                sumaPares += numero; 
            }
            
        } while (numero != 0);

        System.out.println("La suma de los números pares es: " + sumaPares);

        scan.close();
    }
}   
