
/* Objetivo: Intercambiar los valores que pida el usuario en los numeros 1 y 2 
 * Autor: Pablo Romero Murillo
 * Fecha: 08/10/2026
 */


package ejercicio3;

import java.util.Scanner;

public class EjercicioTres{

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce el primer número: ");
        int num1 = teclado.nextInt();

        System.out.print("Introduce el segundo número: ");
        int num2 = teclado.nextInt();

        System.out.println("\nAntes del intercambio:");
        System.out.println("num1 = " + num1);
        System.out.println("num2 = " + num2);

        // Guardamos temporalmente el valor de num1
        int aux = num1;

        // Ponemos en num1 el valor de num2
        num1 = num2;

        // Ponemos en num2 el valor que tenía originalmente num1
        num2 = aux;

        System.out.println("\nDespués del intercambio:");
        System.out.println("num1 = " + num1);
        System.out.println("num2 = " + num2);

        teclado.close();
    }
}