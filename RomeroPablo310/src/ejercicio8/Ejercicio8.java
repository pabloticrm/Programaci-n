package ejercicio8;

import java.util.Scanner;

public class Ejercicio8 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Creo un array de 100 numeros reales
        double[] numeros = new double[100];

        // Variable para contar los numeros iguales o superiores a r
        int contador = 0;

        // Relleno el array con numeros aleatorios
        for (int i = 0; i < 100; i++) {

            numeros[i] = Math.random();

        }

        // Pido el valor R al usuario
        System.out.print("Introduce un valor R: ");
        double r = teclado.nextDouble();

        // Recorro el array para comprobar los valores
        for (int i = 0; i < 100; i++) {

            if (numeros[i] >= r) {

                contador++;

            }

        }

        // Muestro el resultado
        System.out.println("Hay " + contador +
                " numeros iguales o superiores a R.");

        teclado.close();
    }
}