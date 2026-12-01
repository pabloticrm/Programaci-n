/* Objetivo: crear un programa que realice calculos relacionados con la altura 
 * Autor: Pablo Romero Murilo
 * Fecha: 12/11/2026
 */
package ejercicio10;

import java.util.Scanner;

public class Ejercicio10 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner (System.in);
		
		//Pido un numero de persons
		System.out.println("Introduce un numero de personas: ");
		int n = teclado.nextInt(); 
		
		//Creo el array paraa guardar las alturas
		double[] alturas = new double [n];
		
		//Variable para guardar las sumas de alturas 
		double suma = 0;
		//Pido las alturas 
		for (int i = 0; i < n; i++) {
			System.out.println("Introduce la altura de la persona: " + (i + 1)  + ": ");
			alturas[i] = teclado.nextDouble();
		}
		//Inicializo la altura maxima y minima 
		double maximo = alturas [0];
		double minimo = alturas [0];
		
		//Recorro el array para calcular la suma, minimo y maximo
		for(int i = 0; i < n; i++) {
			
			suma = suma + alturas[i];
			
			if(alturas[i] > maximo) {
				maximo = alturas[i];
			}
			
			if(alturas [i] < minimo) {
				minimo = alturas[i];
			}
		}
		
		//Calculo la media 
		double media = suma / n;
		
		//Contadores de personas por encima y por debajo de la media 
		int porEncima = 0;
		int porDebajo = 0;
		
		//Compruebo las alturas respecto a la media 
		for(int i = 0; i < n; i++) {
			if(alturas[i] > media){
				porEncima++;
			}else if (alturas[i] < media) {
				porDebajo++;
			}
		}
		
		//Muestro los resultados
		System.out.println("Altura media:" + media);
		System.out.println("Altura maxima: " + maximo);
		System.out.println("Altura minima: " + minimo);
		System.out.println("Personas por encima de la media: " + porEncima);
		System.out.println("Personas por debajo de la media: " + porDebajo);

		teclado.close();
	}

}
