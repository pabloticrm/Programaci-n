/* Objetivo: Hacer un programa que clasifique la cantidad de numeros pertenecientes a las decenas en las que están comprendidas
 * Autor: Pablo Romero Murillo 
 * Fecha: 29/10/2026
 */
package romero;

import java.util.Scanner;

public class Pablo2 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner (System.in);
		byte numeros;
		short media;
		final byte medias = 50;
		System.out.println("Solicita valores comprendidos del 1 al 49");
		
		do {
			System.out.println("Ponga los numeros: ");
			numeros = teclado.nextByte();
		} while (numeros !=0 || numeros == 25);
		
		if (numeros >= 0 || numeros <= 9) {
			System.out.println("Hay tantos numeros entre estas decenas");
		}else {
		} System.out.println("Pertenece a otras decenas");
		if (numeros >= 10 || numeros <= 19) {
			System.out.println("Hay tantos numeros entre estas decenas");
		}else {
			System.out.println("Pertenece a otras decenas");
		}
		if (numeros >= 20 || numeros <= 29) {
			System.out.println("Hay tantos numeros entre estas decenas");
		}else {
			System.out.println("Pertenece a otras decenas");
		}
		if (numeros >= 30 || numeros <= 39) {
			System.out.println("Hay tantos numeros entre estas decenas");
		}else {
			System.out.println("Pertenece a otras decenas");
		}
		if (numeros >= 40 || numeros <= 49) {
			System.out.println("Hay tantos numeros entre estas decenas");
		}else {
			System.out.println("Pertenece a otras decenas");
		}
		System.out.println("La media es: " + numeros / 5);
	}

}
