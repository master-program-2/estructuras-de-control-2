/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package estructuras.control;

/**
 *
 * @author Jesus menendez 
 */
import java.util.Scanner;

public class Ejercicio7 {

    public static void main(String[] args) {

        try (Scanner entrada = new Scanner(System.in)) {
            int numero;
            int cantidad = 0;
            int suma = 0;
            
            System.out.println("Ingrese números positivos.");
            System.out.println("Para finalizar, ingrese un número negativo.");
            
            do {
                System.out.print("Ingrese un número: ");
                numero = entrada.nextInt();
                
                if (numero >= 0) {
                    suma = suma + numero;
                    cantidad = cantidad + 1;
                }
                
            } while (numero >= 0);
            
            System.out.println("\n===== RESULTADOS =====");
            System.out.println("Cantidad de números ingresados: " + cantidad);
            System.out.println("Suma total: " + suma);
        }
    }
}