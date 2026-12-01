/* Objetivo: mostrar el cuadrado de un numero hasta que ponga un negativo y se pare el proceso
 * Autor: Pablo Romero Murillo
 * Fecha: 28/10/2026
 */
package ejercicio6;

import java.util.Scanner;

public class Ejercicio6 {

	public static void main(String[] args) {
		 
		Scanner teclado = new Scanner(System.in);

	        // Pedimos el primer numero.
	        System.out.print("Introduce un numero negativo para terminar: ");
	        int numero = teclado.nextInt();

	        // Repetimos mientras el numero no sea negativo.
	        while (numero >= 0) {

	            // Calculamos el cuadrado.
	            int cuadrado = numero * numero;

	            // Mostramos el resultado.
	            System.out.println("El cuadrado de " + numero + " es " + cuadrado);

	            // Pedimos otro numero.
	            System.out.print("Introduce otro numero: ");
	            numero = teclado.nextInt();
	        }

	        // El bucle termina cuando se introduce un numero negativo.
	        System.out.println("Programa terminado");

	    
	    }
	}