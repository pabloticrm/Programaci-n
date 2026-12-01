/* Objetivo: crear un programa que pida los 10 numeros reales por teclado, los almacene en un array y luego muestre sus valores
 * Autor: Pablo Romero Murillo
 * Fecha: 03/11/2026
 */
package ejercicio1;

import java.util.Scanner;

public class Ejercicio1 {

	 public static void main(String[] args) {
		 Scanner teclado = new Scanner (System.in);
		 
		 //Creo un programa que pida los diez primeros numeros
		 double numeros[] = new double [10];
		 
		 //Pido los 10 numeros y los guardo
		 for (int i = 0; i<10; i++) {
			 System.out.println("Introduce un número: ");
			 numeros[i] = teclado.nextDouble();
		 }
		 
		 //Muestro todos los valores
		 System.out.println("Los números introducidos son: ");
		 
		 for(int i = 0; i<10; i++) {
			 
			 System.out.println(numeros[i]);
		 }
		 
		 teclado.close();

	 }
}
