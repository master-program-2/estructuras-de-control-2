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

public class Ejercicio6 {

    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            
            int numeroDia;
            
            System.out.print("Ingrese un número entre 1 y 7: ");
            numeroDia = entrada.nextInt();
           
            switch (numeroDia) {
                case 1 -> System.out.println("Lunes");
                    
                case 2 -> System.out.println("Martes");
                    
                case 3 -> System.out.println("Miércoles");
                    
                case 4 -> System.out.println("Jueves");
                    
                case 5 -> System.out.println("Viernes");
                    
                case 6 -> System.out.println("Sábado");
                    
                case 7 -> System.out.println("Domingo");
                    
                default -> System.out.println("Error: debe ingresar un número entre 1 y 7.");
            }
        }
    }
}