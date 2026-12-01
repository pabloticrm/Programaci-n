/*Objetivo: solicitar la nota media en 4 asignaturas, y hacer una sentencia con condicionales en caso de que supere el 8 o no 
 * Autor: Pablo Romero Murillo 
 * Fecha: 26/10/2026
 */


package ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
	
	Scanner teclado = new Scanner(System.in);
	
	//Pido las notas de las 4 asignaturas
	System.out.println("Introduce la nota de la primera asignatura: ");
	double nota1 = teclado.nextDouble();
	
	System.out.println("Introduce la nota de la segunda asignatura: ");
	double nota2 = teclado.nextDouble();
	
	System.out.println("Introduce la nota de la tercera asignatura: ");
	double nota3 = teclado.nextDouble();
	
	System.out.println("Introduce la nota de la cuarta asignatura: ");
	double nota4 = teclado.nextDouble();
	
	//Pido la media de las cuatro asignaturas
	double media = (nota1 + nota2 + nota3 + nota4) / 4;
	
	System.out.println("La nota media es: " + media);
	
	//Redondeo hacia arriba con math ceil
	double mediaArriba = Math.ceil(media);
	System.out.println("La nota media redondeada hacia arriba es: " + mediaArriba);
	
	double mediaAbajo = Math.floor(media);
	System.out.println("La nota media redondeada hacia abajo es: " + mediaAbajo);
	
	//Luego de la nota media, SI supera el 8, muestro un mensaje y en caso de que no, muestro otro
	if(media > 8) {
		System.out.println("Puedes acceder a los estudios superiores");
	}else {
		System.out.println("La nota media obtenida no es suficiente para acceder a los estudios que deseaba");
	}
	
	}

}
