package ejercicio3;

import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {
	Scanner teclado = new Scanner (System.in);
		
		//Creo un array de 10 numeros reales
		double [] numeros = new double [10];
		
		//Introduzco los numeros 
		for (int i = 0; i < 10; i++){
			System.out.println("Introduce los numeros: ");
			numeros [i] = teclado.nextDouble();	
			
		}
		
		//Tomo el primer numero como MAX Y MIN
		double maximo = numeros [0];
		double minimo = numeros [0];
		
		//Introduzco el array para encontrar minimos y maximos 
		for (int i = 1; i < 10; i++){
			if (numeros [i] > maximo) {
				maximo = numeros [i];
			}
			
			if (numeros [i] < minimo) {
				minimo = numeros [i];
			}
		}

		//Muestro maximos y minimos  
		System.out.println("El numero maximo es: " + maximo);
		System.out.println("El numero minimo es: " + minimo);
		
		teclado.close();
	}

}
