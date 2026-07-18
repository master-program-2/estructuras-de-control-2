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

public class Ejercicio1 {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            String nombre;
            int edad;
            String carrera;
            double estatura;
            
            System.out.print("Ingrese su nombre: ");
            nombre = scanner.nextLine();
            
            System.out.print("Ingrese su edad: ");
            edad = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer
            
            System.out.print("Ingrese su carrera: ");
            carrera = scanner.nextLine();
            
            System.out.print("Ingrese su estatura (en centimetros): ");
            estatura = scanner.nextDouble();
            
            System.out.println("\n--- DATOS INGRESADOS ---");
            System.out.println("Nombre: " + nombre);
            System.out.println("Edad: " + edad + " años");
            System.out.println("Carrera: " + carrera);
            System.out.println("Estatura: " + estatura + " cm");
        }
    }
}
