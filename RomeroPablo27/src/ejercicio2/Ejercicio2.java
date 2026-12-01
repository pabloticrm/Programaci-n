/* Objetivo: el objetivo es el mismo que el del ejercicio 1. Pero en caso de que el usuario tenga una serie de requisitos, obtendrá los 30000 euros de sueldo
 * Autor: Pablo Romero Murillo 
 * Fecha: 22/10/2026
 */


package ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {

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
				}
				//Asigno el salario anual si supera los 5 años de experiencia
				if (anyosExperiencia > 5 || proyectos > 5) {
					System.out.println("Salario anual: 30000 euros");
				}else {
					System.out.println("Salario anual: 25000 euros");
				}
				
			
			}
			
			
			}







		}

	

