/* Objetivo: crear un programa que cuente cuantas vocales de cada tipo hay en una frase introducida por teclado
 * Autor: Pablo Romero Murillo 
 * Fecha: 24/11/2026
 */
package ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner (System.in);
		
		//Pido una frase al usuario 
		System.out.println("Inserta una frase: ");
		String frase = teclado.nextLine();
		
		//Convierto la frase en minusculas 
		frase = frase.toLowerCase();
		
		//Pongo los contadores de vocales
		int contadorA = 0;
		int contadorE = 0;
		int contadorI = 0;
		int contadorO = 0;
		int contadorU = 0;
		
		//Recorro la frase caracter por caracter 
		for (int i = 0; i < frase.length(); i++) {
			
			//Obtengo el caracter de la posicion actual 
			char letra = frase.charAt(i);
			
			//Compruebo que vocal es 
			switch (letra) {
			case 'a':
				contadorA++;
				break;
				
			case 'e':
				contadorE++;
				break;
				
			case 'i':
				contadorI++;
				break;
				
			case 'o':
				contadorO++;
				break;
				
			case 'u': 
				contadorU++;
				break;
			}
		}
		
		//Muestro los resultados
		System.out.println("Nº de A's: " + contadorA);
		System.out.println("Nº de E's: " + contadorE);
		System.out.println("Nº de I's: " + contadorI);
		System.out.println("Nº de O's: " + contadorO);
		System.out.println("Nº de U's: " + contadorU);
		
		teclado.close();
	}

}
