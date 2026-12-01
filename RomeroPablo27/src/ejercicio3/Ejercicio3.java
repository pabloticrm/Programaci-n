/* Objetivo: haciendo uso del switch, solicitarle al usuario una nota entera del 0 al 10. En caso de lo contrario mostrar por pantalla que la nota es incorrecta
 * Autor: Pablo Romero Murillo 
 * Fecha: 22/10/2026
 */


package ejercicio3;

import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {
	
		Scanner teclado = new Scanner(System.in);
		
		//Le pido al usuario una nota en valor entero (del 0 al 10)
		System.out.println("Dime una nota: ");
		byte nota = teclado.nextByte();
		
		//Comprobar la nota mediante el switch
		switch (nota) {
		
		case 0:
		case 1:
		case 2:
		case 3:
		case 4:
			System.out.println("Insuficiente");
			break;
		
		case 5: 
			System.out.println("Suficiente");
			break;
		
		case 6:
			System.out.println("Bien");
			break;
			
		case 7:
		case 8:
			System.out.println("Notable");
			break;
		
		case 9:
		case 10:
			System.out.println("Sobresaliente");
			break;
		
			default: System.out.println("La nota introducida es incorrecta");
			break;
		
		
		}
		
		
		

	}

}
