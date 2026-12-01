/* Objetivo: crear un programa que pida dos valores enteros, genere un array de tamaño N y muestre M en todas sus posiciones y lo muestre por pantalla  
 * Autor: Pablo Romero Murillo
 * Fecha: 05/11/2026
 */
package ejercicio6;

import java.util.Scanner;

public class Ejercicio6 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Pido el tamaño del array
        System.out.print("Introduce el tamaño del array: ");
        int N = teclado.nextInt();

        // Pido el valor que quiero guardar
        System.out.print("Introduce el valor M: ");
        int M = teclado.nextInt();

        // Creo el array con el tamaño indicado
        int[] numeros = new int[N];

        // Relleno todas las posiciones con M
        for (int i = 0; i < N; i++) {

            numeros[i] = M;

        }

        // Muestro el array
        System.out.println("Contenido del array:");

        for (int i = 0; i < N; i++) {

            System.out.println(numeros[i]);

        }

        teclado.close();
    }
}