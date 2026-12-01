/* Objetivo: realizar un programa donde se diga si un número es mayor que otro, igual o menor. Monstrando por pantalla el resultado
 * Autor: Pablo Romero Murillo 
 * Fecha: 13/10/2026
 */

package ejercicio1;

import java.util.Scanner;

public class Ejercicio1 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Solicito los dos num
        System.out.print("Introduce el primer número: ");
        double num1 = teclado.nextDouble();

        System.out.print("Introduce el segundo número: ");
        double num2 = teclado.nextDouble();

        // Comprobamos las distintas opciones con los numeros
        if (num1 > num2) {
            System.out.println("El primer número es mayor que el segundo.");
        } else if (num1 < num2) {
            System.out.println("El primer número es menor que el segundo.");
        } else {
            System.out.println("Los dos números son iguales.");
        }

        teclado.close();
    }
}
