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

public class Ejercicio11 {

    public static void main(String[] args) {

        try (Scanner entrada = new Scanner(System.in)) {
            double numero;
            double mayor;
            double menor;
            
            System.out.println("Ingrese 10 números.");
            
            System.out.print("Ingrese el número 1: ");
            numero = entrada.nextDouble();
            
            mayor = numero;
            menor = numero;
            
            for (int contador = 2; contador <= 10; contador++) {
                
                System.out.print("Ingrese el número " + contador + ": ");
                numero = entrada.nextDouble();
                
                if (numero > mayor) {
                    mayor = numero;
                }
                
                if (numero < menor) {
                    menor = numero;
                }
            }
            System.out.println("\n===== RESULTADOS =====");
            System.out.println("Número mayor: " + mayor);
            System.out.println("Número menor: " + menor);
        }
    }
}