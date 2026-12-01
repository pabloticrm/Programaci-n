/* Objetivo: realizar un juego para adivinar un numero que está entre el 0 y 50
 * 
 * 
 */
package ejercicio7;

import java.util.Scanner;

public class Ejercicio7 {

	public static void main(String[] args) {
		 Scanner teclado = new Scanner(System.in);

	        // Generamos un numero aleatorio entre 0 y 50.
	        int secreto = (int) (Math.random() * 51);

	        // Pedimos el primer intento.
	        System.out.print("Adivina el numero entre 0 y 50: ");
	        int intento = teclado.nextInt();

	        // Repetimos mientras el usuario no acierte.
	        while (intento != secreto) {

	            // Comprobamos si el intento es menor que el secreto.
	            if (intento < secreto) {

	                System.out.println("El numero secreto es mayor");

	            } else {

	                // Si no es menor ni igual, es mayor.
	                System.out.println("El numero secreto es menor");

	            }

	            // Pedimos otro intento.
	            System.out.print("Prueba otra vez: ");
	            intento = teclado.nextInt();
	        }

	        // Si salimos del bucle, el usuario ha acertado.
	        System.out.println("Enhorabuena, has acertado");

	        // Cerramos el Scanner.
	        teclado.close();
	    }
	}