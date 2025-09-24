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
public class TP2_7_MENDEZ {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int edad;

        // Pedir la edad al usuario
        System.out.print("Ingrese su edad: ");
        edad = scan.nextInt();

        // Clasificar la edad usando if-else if-else
        if (edad < 12) {
            System.out.println("Eres un Niño.");
        } else if (edad >= 12 && edad <= 17) {
            System.out.println("Eres un Adolescente.");
        } else if (edad >= 18 && edad <= 59) {
            System.out.println("Eres un Adulto.");
        } else { // edad >= 60
            System.out.println("Eres un Adulto mayor.");
        }

        scan.close();
    }
}