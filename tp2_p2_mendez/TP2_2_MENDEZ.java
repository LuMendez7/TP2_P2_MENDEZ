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
public class TP2_2_MENDEZ {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num1, num2, num3;

        System.out.print("Ingrese el primer número: ");
        num1 = scan.nextInt();

        System.out.print("Ingrese el segundo número: ");
        num2 = scan.nextInt();

        System.out.print("Ingrese el tercer número: ");
        num3 = scan.nextInt();

        if (num1 >= num2 && num1 >= num3) {
            System.out.println("El mayor es: " + num1);
        } else if (num2 >= num1 && num2 >= num3) {
            System.out.println("El mayor es: " + num2);
        } else {
            System.out.println("El mayor es: " + num3);
        }

        scan.close();
    }
}