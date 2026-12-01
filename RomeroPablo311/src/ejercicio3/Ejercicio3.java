package ejercicio3;

import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner (System.in);
		//Pido el numero de filas y columnas
		System.out.print("Introduce el numero de filas: ");
		int n = teclado.nextInt();
		
		System.out.print("Introduce el numero de columnas: ");
		int m = teclado.nextInt();
		
		//Creo la matriz con los numeros indicados
		int[][] numeros = new int [n][m];
		
		//Creo los contadores de positivos, negativos y los ceros
		int positivos = 0;
		int negativos = 0;
		int ceros = 0;
		
		//Pongo los valores de la matriz 
		for (int i = 0; i < n; i++){
			
			for(int j = 0; j < m; j++) {
				System.out.print("Introduce un numero: ");
				numeros[i][j] = teclado.nextInt();
			}
		}
		
		//Recorro la matriz para clasificar los numeros
		for(int i = 0; i < n; i++) {
			
			for(int j = 0; j < m; j++) {
				
				if(numeros[i][j] > 0) {
					positivos++;
				}else if(numeros[i][j] < 0) {
					negativos++;
				}else {
					ceros++;
				}
			}
		}
		//Muestro los resultados
		System.out.println("Los numeros positivos: " + positivos);
		System.out.println("Los numeros negativos: " + negativos);
		System.out.println("Los ceros: " + ceros);
		
		teclado.close();
	}

}
