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

public class Ejercicio10 {

    public static void main(String[] args) {

        try (Scanner entrada = new Scanner(System.in)) {
            int numero;
            int suma = 0;
            double promedio;
            
            System.out.println("Ingrese 10 números enteros.");
            
            for (int contador = 1; contador <= 10; contador++) {
                System.out.print("Ingrese el número " + contador + ": ");
                numero = entrada.nextInt();
                
                suma = suma + numero;
            }
            
            promedio = suma / 10.0;
            
            System.out.println("\n===== RESULTADOS =====");
            System.out.println("Suma total: " + suma);
            System.out.println("Promedio: " + promedio);
        }
    }
}
