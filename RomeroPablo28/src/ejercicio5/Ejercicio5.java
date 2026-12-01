/* Objetivo: pedir 10 numeros y mostrar la media de los numeros positivos y negativos más la cantidada de ceros
 * Autor: Pablo Romero Murillo
 * Fecha: 28/10/2026
 */
package ejercicio5;

import java.util.Scanner;

public class Ejercicio5 {

	public static void main(String[] args) {
	    Scanner teclado = new Scanner(System.in);

        // Variables para los numeros positivos.
        int sumaPositivos = 0;
        int cantidadPositivos = 0;

        // Variables para los numeros negativos.
        int sumaNegativos = 0;
        int cantidadNegativos = 0;

        // Variable para contar los ceros.
        int cantidadCeros = 0;

        // Pedimos 10 numeros.
        for (int i = 1; i <= 10; i++) {

            System.out.print("Introduce el numero " + i + ": ");
            int numero = teclado.nextInt();

            // Comprobamos si el numero es positivo.
            if (numero > 0) {

                sumaPositivos = sumaPositivos + numero;
                cantidadPositivos++;

            } else if (numero < 0) {

                // Comprobamos si el numero es negativo.
                sumaNegativos = sumaNegativos + numero;
                cantidadNegativos++;

            } else {

                // Si no es positivo ni negativo, es cero.
                cantidadCeros++;

            }
        }

        // Calculamos la media de los positivos.
        if (cantidadPositivos > 0) {

            double mediaPositivos = (double) sumaPositivos / cantidadPositivos;
            System.out.println("Media de los positivos: " + mediaPositivos);

        } else {

            System.out.println("No se han introducido numeros positivos");

        }

        // Calculamos la media de los negativos.
        if (cantidadNegativos > 0) {

            double mediaNegativos = (double) sumaNegativos / cantidadNegativos;
            System.out.println("Media de los negativos: " + mediaNegativos);

        } else {

            System.out.println("No se han introducido numeros negativos");

        }

        // Mostramos la cantidad de ceros.
        System.out.println("Cantidad de ceros: " + cantidadCeros);

      
    }
}