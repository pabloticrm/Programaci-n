/* Objetivo: crear una natruz 5x5 que almacene los numeros del 1 al 25
 * Autor: Pablo Romero Murillo
 * Fecha: 18/11/2026
 */
package ejercicio1;

public class Ejercicio1 {

	public static void main(String[] args) {
	
		//Creo un array de dos dimensiones
		int[][] numeros = new int [5][5];
		
		//Creo la variable para generar numeros del 1 al 25
		int numero = 1;
		
		//Recorro las filas 
		for(int i = 0; i < 5; i++) {
			
			//Recorro las columnas
			for(int j = 0; j < 5; j++) {
				
				//Guardo los numeros en las posiciones correspondientes 
				numeros[i][j] = numero;
				
				//Aumento el numero
				numero++;
			}
		}
		
		//Muestro la matriz
		for(int i = 0; i < 5; i++) {
			
			for(int j = 0; j < 5; j++) {
				System.out.print(numeros[i][j] + "\t");
			}
			//Salto la linea al terminar cada fila 
			System.out.println();
		}
	
	}

}
