/*Objetivo: hacer un programa que muestre los numeros del 1 al 100 con while 
 * Autor: Pablo Romero Murillo
 * 
 */
package ejercicio2;

public class Ejercicio2 {

	public static void main(String[] args) {
		// Empezamos por el numero 1.
        byte numero = 1;

        do {

            // Mostramos el numero actual.
            System.out.println(numero);

            // Aumentamos numero de manera incremental.
            numero++;

        } while (numero <= 100);
    }
}