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

public class Ejercicio9 {

    public static void main(String[] args) {

        try (Scanner entrada = new Scanner(System.in)) {
            int numero;
            int resultado;
      
            System.out.print("Ingrese un número entero: ");
            numero = entrada.nextInt();
            
            System.out.println("\n===== TABLA DEL " + numero + " =====");
           
            for (int multiplicador = 1; multiplicador <= 12; multiplicador++) {
                
                resultado = numero * multiplicador;
                
                System.out.println(
                        numero + " x " + multiplicador + " = " + resultado
                );
            }
        }
    }
}