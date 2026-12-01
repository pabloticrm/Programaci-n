
/*Objetivo:
 *Auotr:Pablo Romero Murillo
 *Fecha:1/10/2026
 */

package Ejercicio2;

import java.util.Scanner;

	public class Ejercicio2 {
	
		public static void main(String[] args) {	

	Scanner teclado = new Scanner(System.in);
	
	String nombre;
	System.out.println("*****Dime el nombre de tu equipo: *****");
	nombre = teclado.nextLine();		
			
	short fundacion;		
	System.out.println("*****¿En que año se fundó el club?: *****");
	fundacion = teclado.nextShort();
	teclado.nextLine();
	
	String estadio;
	System.out.println("*****¿Cómo se llama el estadio?: *****");
	estadio = teclado.nextLine();
	
	String capitan;
	System.out.println("*****Dime el nombre del capitán: *****");
	capitan = teclado.nextLine();
	teclado.nextLine();
		
		
		
		
		
		
		}
}