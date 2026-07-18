/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package estructuras.control;

/**
 *
 * @author jesus menendez
 */
import java.util.Scanner;

public class Ejercicio3 {

    public static void main(String[] args) {

        try (Scanner entrada = new Scanner(System.in)) {
            int edad;
            
            System.out.print("Ingrese su edad: ");
            edad = entrada.nextInt();
            
            if (edad >= 18) {
                System.out.println("Es mayor de edad.");
            }
        }
    }
}