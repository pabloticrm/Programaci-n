/* Objetivo: crear un programa para registrar sueldos entre hombre y mujeres y detectar si existe una brecha salarial
 * Autor: Pablo Romero Murillo
 * Fecha: 23/11/2026
 */
package ejercicio5;

import java.util.Scanner;


public class Ejercicio5 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner (System.in);
		
		//Solicito el numero de personas
		System.out.println("Introduce el numero de personas: ");
		int n = teclado.nextInt();
		
		//Creo una matriz de n personas y de 2 columnas
		// Columna 0 para el genero 
		// Columna 1 para el sueldo 
		double[][] personas = new double [n][2];
		
		//Creo la variable para ambos generos
		double sumaHombres = 0;
		double sumaMujeres = 0;
		
		//Creo un contador para ambos generos
		double contadorHombres = 0;
		double contadorMujeres = 0;
		
		//Introduzco los datos de cada persona
		for (int i = 0; i < n; i++) {
			System.out.println("\nPersonas " + (n +  1));
			
			//Pido el genero 
			System.out.println("Introduce el genero (0 para hombres y 1 para mujeres): ");
			int genero = teclado.nextInt();
			
			//Pido el sueldo 
			System.out.println("Introduce tu sueldo: ");
			double sueldo = teclado.nextDouble();
			
			//Guardo los datos en la matriz
			personas[i][0] = genero;
			personas[i][1] = sueldo;
		}
		
		//Recorro la matriz para ver las mediaas
		for (int i = 0; i < n; i++) {
			
			//Compruebo el genero de cada persona
			if(personas[i][0] == 0) {
				sumaHombres = sumaHombres + personas[i][1];
				contadorHombres++;
				
			}else if (personas[i][0] == 1) {
				sumaMujeres = sumaMujeres + personas[i][1];
				 contadorMujeres++;

            }

        }

        // Calculo y muestro la media de los hombres
        if (contadorHombres > 0) {

            double mediaHombres = sumaHombres / contadorHombres;

            System.out.println("\nSueldo medio de los hombres: "
                    + mediaHombres);

        } else {

            System.out.println("\nNo hay hombres registrados.");

        }

        // Calculo y muestro la media de las mujeres
        if (contadorMujeres > 0) {

            double mediaMujeres = sumaMujeres / contadorMujeres;

            System.out.println("Sueldo medio de las mujeres: "
                    + mediaMujeres);

        } else {

            System.out.println("No hay mujeres registradas.");

        }

        // Comparo las medias si existen ambos grupos
        if (contadorHombres > 0 && contadorMujeres > 0) {

            if (sumaHombres / contadorHombres
                    > sumaMujeres / contadorMujeres) {

                System.out.println("La media salarial de los hombres es mayor.");

            } else if (sumaHombres / contadorHombres
                    < sumaMujeres / contadorMujeres) {

                System.out.println("La media salarial de las mujeres es mayor.");

            } else {

                System.out.println("Las medias salariales son iguales.");

            }

        }

        teclado.close();
    }
}