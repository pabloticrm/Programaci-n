package ejercicio18;

import java.util.Arrays;

public class Ejercicio18 {

	public static void main(String[] args) {
	//Creo un array de 30 posiciones
		int[] numeros = new int [30];
		
		//Ahora relleno el array con numeros aleatorios del 0 al 9 
		for( int i = 0; i < 30; i++) {
			
			numeros[i] = (int) (Math.random() * 10);
			
		}
		//Muestro el array original
		System.out.println("El array original: ");
		System.out.println(Arrays.toString(numeros));
		
		//Ordena el array de mayor a menor
		Arrays.sort(numeros);
		
		//Muestro el array ordenado
		System.out.println("El array ordenado es: ");
		System.out.println(Arrays.toString(numeros));
		
	}

}
