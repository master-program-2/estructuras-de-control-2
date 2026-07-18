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

public class Ejercicio2 {

    public static void main(String[] args) {

        try (Scanner entrada = new Scanner(System.in)) {
            int numero1;
            int numero2;
            int suma;
            int resta;
            int multiplicacion;
            int residuo;
            double division;
            
            System.out.print("Ingrese el primer número entero: ");
            numero1 = entrada.nextInt();
            
            System.out.print("Ingrese el segundo número entero: ");
            numero2 = entrada.nextInt();
            
            suma = numero1 + numero2;
            resta = numero1 - numero2;
            multiplicacion = numero1 * numero2;
            
            System.out.println("\n===== RESULTADOS =====");
            System.out.println("Suma: " + numero1 + " + " + numero2
                    + " = " + suma);
            System.out.println("Resta: " + numero1 + " - " + numero2
                    + " = " + resta);
            System.out.println("Multiplicación: " + numero1 + " x " + numero2
                    + " = " + multiplicacion);
            
            if (numero2 != 0) {
                division = (double) numero1 / numero2;
                residuo = numero1 % numero2;
                
                System.out.println("División: " + numero1 + " / " + numero2
                        + " = " + division);
                System.out.println("Residuo: " + numero1 + " % " + numero2
                        + " = " + residuo);
            } else {
                System.out.println("División: no se puede dividir entre cero.");
                System.out.println("Residuo: no se puede calcular con divisor cero.");
            }
        }
    }
}