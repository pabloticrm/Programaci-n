/* Objetivo: crear un programa que pida dos cadenas de texto y que nos indique si son iguales sin diferenciar mayusculas y minusculas
 * Autor: Pablo Romero Murillo 
 * Fecha: 24/11/2026
 */
package ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
	Scanner teclado = new Scanner (System.in);
	
	//Pido las dos cadenas
	System.out.println("Introduce la primera cadena: ");
	String texto1 = teclado.nextLine();
	
	System.out.println("Introduce la segunda cadena: ");
	String texto2 = teclado.nextLine();
	
	//Suelto la primera condicional para ver si son iguales 
	if(texto1.equals(texto2)) {
		System.out.println("Las cadenas son iguales.");
		
		}else {
			System.out.println("Las cadenas son diferentes.");
	}
	
	//Compruebo si son iguales ignorando las mayusculas
	if(texto1.equalsIgnoreCase(texto2)) {
		System.out.println("Las cadenas son iguales ignorando las mayusculas y minusculas.");
	
	}else {
		System.out.println("Las cadenas son diferentes ignorando las mayusculas y minusculas.");
	}
	teclado.close();
	}

}
