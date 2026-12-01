/*Objetivo: realizar un programa que compruebe si es mayor de edad con el if y else y en caso de ser >18, pedirle los datos y mostrar por pantalla que ha sido admitido.
 *Autor: Pablo Romero Murillo 
 * Fecha: 14/10/2026
 */

package ejercicio3;

import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {


		Scanner teclado = new Scanner(System.in);

		System.out.println("Dime tu edad: ");
		short edad = teclado.nextShort();

		if (edad < 18) {

			System.out.println("No tienes la edad requerida para realizar estos estudios");

		}else {
			teclado.nextLine();

			System.out.println("Dime tu nombre: ");
			String nombre = teclado.nextLine();

			System.out.println("Dime tus apellidos: "); 
			String apellidos = teclado.nextLine();


			System.out.println("\nNombre: " + nombre);	
			System.out.println("Apellidos: " + apellidos);	
			System.out.println("Edad: " + edad);	
			System.out.println("\nUsted ha sido admitido");	

		}
		teclado.close();
	}

}
