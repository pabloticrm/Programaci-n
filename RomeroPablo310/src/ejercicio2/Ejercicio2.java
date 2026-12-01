/* Objetivo: crear un programa que muestre diez numeros realces en un array y luego muestre la suma de todos los valores
 * Autor: Pablo Romero Murillo
 * Fecha: 04/11/2026
 */
package ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner (System.in);
		
		//Creo un array de 10 numeros reales
		double [] numeros = new double [10];
		
		//Variable para ejecutar la suma 
		double suma = 0;
		
		//Introduzco los numeros 
		for (int i = 0; i < 10; i++){
			System.out.println("Introduce los numeros: ");
			numeros [i] = teclado.nextDouble();
			
			//Pongo la sentencia suma
			suma = suma + numeros[i];
		}
		
		//Muestro la suma de todos los numeros
		System.out.println("La suma de los valores es: " + suma);
		teclado.close();
	}

}
