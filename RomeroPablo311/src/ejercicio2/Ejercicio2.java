/* Objetivo: crear una matriz 10x10 y calcule las tablas del 1 al 10 
 * Autor: Pablo Romero Murillo
 * Fecha: 19/11/2026
 */
package ejercicio2;

public class Ejercicio2 {

	public static void main(String[] args) {
		//Creo una matriz de 10x10 
		int[][] tablas = new int [10][10];
		
		//Recorro las filas
		for (int i = 0; i < 10; i++) {
			
			//Recorro las columnas
			for(int j = 0; j < 10; j++) {
				
				//Calculo la multiplicacion entre filas y columnas
				tablas[i][j] = (i + 1) * (j + 1);
			}
		}
		
		//Muestro la matriz
		for(int i = 0; i < 10; i++) {
			for (int j = 0; j < 10; j++) {
				
				System.out.print(tablas[i][j] + "\t");
			}
			System.out.println();
		}

	}

}
