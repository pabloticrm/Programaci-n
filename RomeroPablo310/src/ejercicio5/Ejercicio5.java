/* Objetivo:realizar un programa que pida veinte valores enteros por teclado, los amacene en un arra. Para que luego calcule la media 
 * Autor: Pablo Romero Murillo
 * Fecha: 05/11/2026
 */
package ejercicio5;

import java.util.Scanner;

public class Ejercicio5 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner (System.in);
		
		//Pido los veinte valores para que luego me de la media 
		double[] numeros = new double [20];
		
		//Creo la variable suma 
		double suma = 0;
		
		//Introduzco los 20 valores 
		for (int i = 0; i < 20; i++) {
			
			System.out.println("Introduce un numero: ");
			numeros [i] = teclado.nextDouble();
		}
		
		//Sumo los valores de los numeros almacenados en el arraoy
		for(int i = 0; i < 20; i++) {
			suma = suma + numeros[i];
			
		}
		//Calculo la media 
		double media = suma /20;
		//Muestro el resultado 
		System.out.println("La media de la suma de los valores es: " + media);
		
		teclado.close();
	}

}
