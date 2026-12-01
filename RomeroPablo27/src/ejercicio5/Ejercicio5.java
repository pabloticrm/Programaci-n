/* Objetivo: hacer una calculadora 
 * Autor: Pablo Romero Murillo
 * Fecha: 27/10/2026
 */
package ejercicio5;

import java.util.Scanner;


public class Ejercicio5 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		//Pido los valores
		System.out.println("Introduzca el valor 1: ");
		double num1 = teclado.nextDouble();
		
		System.out.println("Introduzca el valor 2: ");
		double num2 = teclado.nextDouble();
		
		//Indico las operaciones a realizar 
		System.out.println("Indique la operación que quiere realizar (Inserte un número): ");
		System.out.println("(1) Suma ");
		System.out.println("(2) Resta");
		System.out.println("(3) Multiplicación");
		System.out.println("(4) División");
		
		//Guardo la operacion que se eliga 
		System.out.println("Introduce una opción: ");
		short opcion = teclado.nextShort();
		
		//Ejecuto la opción seleccionada 
		switch (opcion) {
		case 1:
			double suma = num1 + num2;
			System.out.println("Resultado: " + suma);
			break;
		case 2:
			double resta = num1 - num2;
			System.out.println("Resultado: " + resta);
			break;
		case 3: 
			double multiplicacion = num1 * num2;
			System.out.println("Resultado: " + multiplicacion);
			break;
		case 4:
			double division = num1 / num2;
			System.out.println("Resultado: " + division);
			break;
		}
		



	}

}
