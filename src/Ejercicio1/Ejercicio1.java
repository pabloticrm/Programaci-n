/*Objetivo: Pedir datos a un usuario (nombre, apellido, edad, dirección, etc...)
 * Autor: Pablo Romero Murillo
 *Fecha: 30/09/2026
 */
package Ejercicio1;

import java.util.Scanner;

public class Ejercicio1 {
	
	public static void main(String[] args) {
	
	Scanner teclado = new Scanner(System.in);
	
	String  nombre; 
	System.out.println("Dame tu nombre: "); 
	nombre = teclado.nextLine();
	
	String apellido;
	System.out.println("Y tu apellido es: ");
	apellido = teclado.nextLine();
			
	byte edad;
	System.out.println("Tu edad es: ");
	edad = teclado.nextByte();
	teclado.nextLine(); //El nextline se utiliza para pasar de byte a string
	
	String direccion;
	System.out.println("Dime tu dirección ");
	direccion = teclado.nextLine();
	
	float altura;
	System.out.println("Dame tu altura ");
	altura = teclado.nextFloat();
	
	float peso; 
	System.out.println("Dime tu peso ");
	peso = teclado.nextFloat();
	
	
	

	}
}