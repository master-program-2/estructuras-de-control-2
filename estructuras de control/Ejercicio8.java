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

public class Ejercicio8 {

    public static void main(String[] args) {

        try (Scanner entrada = new Scanner(System.in)) {

            String contrasena;
            String contrasenaCorrecta = "java2026";
            
            do {
                System.out.print("Ingrese la contraseña: ");
                contrasena = entrada.nextLine();
                
                if (!contrasena.equals(contrasenaCorrecta)) {
                    System.out.println("Contraseña incorrecta. Inténtelo nuevamente.");
                }
                
            } while (!contrasena.equals(contrasenaCorrecta));
            
            System.out.println("Acceso concedido.");
        }
    }
}