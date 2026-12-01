
/* Objetivo: realizar un programa en Java que facilitará entrevistas en RRHH para los usuarios. Toma de datos y sentencias con if  
 * Autor: Pablo Romero Murillo 
 * Fecha: 20/10/2026
 */

package ejercicio1;

import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);

		//Pido nombre, apellidos y salario
		System.out.println("Dime tu nombre: ");
		String nombre = teclado.nextLine();

		System.out.println("Dame tus apellidos: "); 
		String apellidos = teclado.nextLine();

		System.out.println("Pon tu edad: "); 
		byte edad = teclado.nextByte();


		System.out.println("Inserte su salario deseado: "); 
		double salario = teclado.nextDouble();
		teclado.nextLine();

		String perfil;
		// || es un or (^ como en lógica, si cumple una de las premisas se descarta el usuario)
		if (edad >45|| salario > 30000) {
			System.out.println("Lo sentimos no encajas con nuestro perfil");
		}else {
			System.out.println("Pon tus años de experiencia: ");
			byte anyosExperiencia = teclado.nextByte();
			teclado.nextLine();

			System.out.println("Proyectos trabajados anteriormente: ");
			byte proyectos = teclado.nextByte();
		
			//Meto un if que cumpla ambas condiciones 
			if (anyosExperiencia > 2 && proyectos > 3) {
				System.out.println("Enhorabuena . Ha sido contratado");
			}else {
				System.out.println("Lo sentimos pero no cumple nuestro perfil");
			}
		
		
		}







	}

}
