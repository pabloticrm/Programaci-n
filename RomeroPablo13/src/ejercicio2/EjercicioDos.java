
/* Objetivo: hacer calculo de euros a pesetas y viceversa
 * Autor: Pablo Romero Murillo
 * Fecha: 08/10/2026
 */


package ejercicio2;

import java.util.Scanner;

public class EjercicioDos {

	public static void main(String[] args) {
		  Scanner teclado = new Scanner(System.in);

	        final double PESETAS_POR_EURO = 166.386;

	        // Euros a pesetas
	        System.out.print("Introduce una cantidad en euros: ");
	        double euros = teclado.nextDouble();

	        double pesetas = euros * PESETAS_POR_EURO;

	        System.out.println(euros + " € equivalen a "
	                + pesetas + " pesetas.");

	        // Pesetas a euros
	        System.out.print("Introduce una cantidad en pesetas: ");
	        pesetas = teclado.nextDouble();

	        euros = pesetas / PESETAS_POR_EURO;

	        System.out.println(pesetas + " pesetas equivalen a "
	                + euros + " €.");

	        teclado.close();
	    
	

	}

}
