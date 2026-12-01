package ejercicio9;

import java.util.Scanner;

public class Ejercicio9 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		//Creo un array de 100 enteros 
		int[] numeros = new int [100];
		
		//RElleno el array con numeros aleatorios del 1 al 10
		for(int i=0; i < 100; i++) {
			
			numeros[i] = 1 + (int) (Math.random() * 10);
			
		}
		//Pido el numero que quiero buscar 
		System.out.println("Introduce el numero que quieres buscar: ");
		int n = teclado.nextInt();
		
		//Variable para comprobar si aparece el numero 
		boolean encontrado = false;
		
		//Recorro el array buscando el numero
		for(int i = 0; i < 100; i++) {
			
			if(numeros[i] == n) {
				System.out.println("El numero aparece en la posicion: " + i);
				encontrado = true;
			}
		}
		
		//Si no aparece, muestro un mensaje 
		if(encontrado == false) {
			System.out.println("El numero no aparece en el array.");
		}
		
		teclado.close();
	}

}
