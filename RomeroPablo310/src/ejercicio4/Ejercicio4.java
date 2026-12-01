/* Objetivo: crear un programa que almacene 20 numeros en un array y muestre por separado la suma de los valores postivos y negativos
 * Autor: Pablo Romero Murillo
 * Fecha: 05/11/2026
 */
package ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner (System.in);
		
		//Creo un array de los 20 numeros enteros
		int[] numeros = new int [20];
		
		//Creo las variables donde se almacenarán
		int sumaPositivos = 0;
		int sumaNegativos = 0;
		
		//Pido los 20 numeros
		for (int i = 0; i < 20; i++) {
			System.out.println("Introduce el numero entero: ");
			numeros[i]  = teclado.nextInt();
			
		}
		for (int i = 0; i < 20; i++) {
			if(numeros[i] > 0) {
				sumaPositivos = sumaPositivos + numeros[i];
				
			} else if (numeros[i] < 0) {
				sumaNegativos = sumaNegativos + numeros[i];
			}
		}

		//Muestro los resultados 
		System.out.println("Suma de los postivos: " + sumaPositivos);
		System.out.println("Suma de los negativos: " + sumaNegativos);
		
		teclado.close();
	}

}
