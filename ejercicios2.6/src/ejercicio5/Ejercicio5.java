
/* Objetivo: Solicitar una serie de datos con string (identificacion) más la nota academica con un bye para mostrar a través de la consola la nota con palabras
 * Autor: Pablo Romero Murillo
 * Fecha: 19/10/2026
 */


package ejercicio5;

import java.util.Scanner;


public class Ejercicio5 {

	public static void main(String[] args) {
	
	Scanner teclado = new Scanner(System.in);
	
	//Pido los datos alfabéticos con el string y luego el numérico con el byte.
	System.out.println("Dime tu nombre: ");
	String nombre = teclado.nextLine();
	
	System.out.println("Dame tus apellidos: ");
	String apellidos = teclado.nextLine();
	
	System.out.println("Dime tu ciclo formativo: ");
	String cicloFormativo = teclado.nextLine();
	
	System.out.println("Pon tu nota académica (entera): ");
	byte nota = teclado.nextByte();

	//Clasifico las notas segun el enunciado y pongo el tipo String 
	String calificación;
	if (nota < 5){
		calificación = "Insuficiente";
	
	} else if (nota == 5) {
		calificación = "Aprobado";
	}else if (nota ==6) {
		calificación = "Bien";
	}else if (nota == 7 || nota == 8) {
		calificación= "Notable";
	}else {
		calificación = "Sobresaliente";
	}
	//Muestro la ficha del alumno como en el ejercicio anterior (el nº4)
	System.out.println("\n---Ficha del alumno---");
	System.out.println("Nombre: " + nombre);
	System.out.println("Apellidos: " + apellidos);
	System.out.println("Ciclo Formativo: " + cicloFormativo);
	System.out.println("Nota académica: " + nota + " (" + calificación + ") "); 
	teclado.close();
	}

}
