/*Objetivo: A partir de una variable double. aplicar la func. Math (ceil, floor, round) explicando el resultado
* Autor: Pablo Romero Murillo
* Fecha: 08/10/2026
*/

package ejercicio4;

import java.util.Scanner;

public class EjercicioCuatro{

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce un número decimal: ");
        double numero = teclado.nextDouble();

        double ceil = Math.ceil(numero);
        double floor = Math.floor(numero);
        long round = Math.round(numero);

        System.out.println("\nResultados:");

        System.out.println("Math.ceil(" + numero + ") = " + ceil);
        System.out.println("Redondea hacia arriba.");

        System.out.println("Math.floor(" + numero + ") = " + floor);
        System.out.println("Redondea hacia abajo.");

        System.out.println("Math.round(" + numero + ") = " + round);
        System.out.println("Redondea al número entero más cercano.");

        teclado.close();
    }
}