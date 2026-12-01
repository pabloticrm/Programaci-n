/* O
 * 
 * 
 */
package ejercicio7;

import java.util.Scanner;

public class Ejercicio7 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Pido los dos valores
        System.out.print("Introduce el valor P: ");
        int P = teclado.nextInt();

        System.out.print("Introduce el valor Q: ");
        int Q = teclado.nextInt();

        // Compruebo que P sea menor o igual que Q
        if (P <= Q) {

            // Calculo el tamaño del array
            int[] numeros = new int[Q - P + 1];

            // Relleno el array desde P hasta Q
            for (int i = 0; i < numeros.length; i++) {

                numeros[i] = P + i;

            }

            // Muestro el contenido del array
            System.out.println("Contenido del array:");

            for (int i = 0; i < numeros.length; i++) {

                System.out.println(numeros[i]);

            }

        } else {

            System.out.println("P debe ser menor o igual que Q.");

        }

        teclado.close();
    }
}