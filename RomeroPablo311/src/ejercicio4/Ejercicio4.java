/* Objetivo: crear un programa qye almacene las notas de 4 alumnos
 * Autor: Pablo Romero Murillo
 * Fecha: 19/11/2026
 */
package ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner (System.in);
		
		//Creo un nuevo array en el que estén las notas 
		double[][] notas = new double [4][5];
		
		//Introduzco las notas de los 4 alumnos
		for(int i = 0; i < 4; i++) {
			System.out.println("Notas del alumno " + (i + 1));
			
			for(int j = 0; j < 5; j++) {
				System.out.print("Introduce la nota de la asignatura " + (j + 1) + ": " );
				
				notas[i][j] = teclado.nextDouble();
			}
			
		}
		
		//Calculo las notas de los alumnos
		for(int i = 0; i < 4; i++) {
			//Inicio el max y min con la primera nota
			double maximo = notas [i][0];
			double minimo = notas [i][0];
			
			//Variable para sumar las notas
			double suma = 0;
			
			//Recorro las 5 asignaturas del alumno
			for(int j = 0; j < 5; j++) {
				suma = suma + notas[i][j];
				
				if(notas [i][j] > maximo) {
					maximo = notas[i][j];
					
				}
				
				if (notas[i][j] < minimo) {
					minimo = notas[i][j];
				}
			}
			//Calculo la media del alumno
			double media = suma / 5;
			
			//Muestro los resultados
			System.out.println("\nResultado del alumno " + (i + 1));
			System.out.println("Nota maxima: " + maximo);
			System.out.println("Nota minima" + minimo);
			System.out.println("Nota media: " + media);
		}
		
		teclado.close();
	}

}
