/*Objetivo: admision en un curso si eres mayor de 18 años y tienes una nota mayor que 7
 *Autor: Pablo Romero Murillo
 * Fecha: 13/1/2026
 */


package ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
	
		Scanner teclado = new Scanner(System.in);
		
		//Pido los datos del nombre al alumno	
		System.out.println("Dime tu nombre: ");
		String nombre = teclado.nextLine();
		
		//Pido la edad
		System.out.println("Dime tu edad ");
		byte edad = teclado.nextByte();
		
		//Pido la nota academica 
		System.out.println("Dame tu nota: ");
		double nota = teclado.nextDouble();
		
		//Compruebo que cumpla los requisitos, >18 años y >7 en nota
		if (edad > 18 && nota > 7) {//&&(actua como y); pongo las variables antes y luego el dato
			System.out.println(nombre + ", usted ha sido admitido en el curso, cumple las condiciones requeridas.");
			
		}else {	
			System.out.println(nombre + ", lo sentimos, no ha sido admitido en el curso ya que no cumple los requisitos mínimmos.");
			
		
		}
		
		teclado.close();
	
	}

}
