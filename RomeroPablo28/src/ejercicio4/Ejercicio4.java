/* Objetivo: Solicitar al usuario que introduzca los valores positivo
 * 
 * 
 */
package ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		 int numero;
	        int suma = 0;
	        int cantidad = 0;

	        // Pedimos el primer numero
	        System.out.print("Introduce un numero (0 para terminar): ");
	        numero = teclado.nextInt();

	        // Repetimos mientras el numero sea distinto de cero
	        while (numero != 0) {

	            // Sumamos los numeros 
	            if (numero > 0) {
	                suma = suma + numero;
	                cantidad++;
	            }

	            // Pedimos otro numero.
	            System.out.print("Introduce otro numero (0 para terminar): ");
	            numero = teclado.nextInt();
	        }

	        // Comprobamos que se haya introducido algun positivo
	        if (cantidad > 0) {

	            // Calculamos la media
	            double media = (double) suma / cantidad;

	            // Mostramos los resultados.
	            System.out.println("Cantidad de numeros positivos: " + cantidad);
	            System.out.println("Suma de los numeros positivos: " + suma);
	            System.out.println("Media de los numeros positivos: " + media);

	        } else {
	        	System.out.println("No se han introducido numeros positivos");

	        }

	     
	    }
	}