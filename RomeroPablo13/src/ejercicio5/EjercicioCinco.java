
/* Objetivo: Realizar un programa que solicite dos numeros al usuario y calcule cual es menor, n^, la raiz cuadrada, valor random al math (solo clase Math)
 * Autor: Pablo Romero Murillo
 * Fecha: 08/10/2026
 */
package ejercicio5;

import java.util.Scanner;

public class EjercicioCinco{

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce el primer número: ");
        double num1 = teclado.nextDouble();

        System.out.print("Introduce el segundo número: ");
        double num2 = teclado.nextDouble();

        // Calculamos cuál de los dos números es menor
        double menor = Math.min(num1, num2);

        // Elevamos el primer número al segundo
        double potencia = Math.pow(num1, num2);

        // Calculamos la raíz cuadrada del primer número
        double raiz = Math.sqrt(num1);

        // Generamos un número aleatorio relacionado con num2
        double random = Math.random() * num2;

        System.out.println("\n----- RESULTADOS -----");

        System.out.println("El número menor es: " + menor);
        System.out.println(num1 + " elevado a " + num2 + " = " + potencia);
        System.out.println("La raíz cuadrada de " + num1 + " = " + raiz);
        System.out.println("Valor random basado en " + num2 + " = " + random);

        teclado.close();
    }
}