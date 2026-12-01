package ejercicio6;

import java.util.Scanner;

public class Ejercicio6 {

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
		}else if (nota <= 8) {
			calificación= "Notable";
		}else if (nota == 9 && nota == 10) {
			calificación = "Sobresaliente";
		}else {
			calificación = "Matrícula de honor";
		}
		//Muestro la ficha del alumno como en el ejercicio anterior (el nº4) (Esto es un copia y pega del ejercicio anterior añadiéndole el ej 5
		System.out.println("\n---Ficha del alumno---");
		System.out.println("Nombre: " + nombre);
		System.out.println("Apellidos: " + apellidos);
		System.out.println("Ciclo Formativo: " + cicloFormativo);
		System.out.println("Nota académica: " + nota + " (" + calificación + ") "); 
		teclado.close();
		}

	}