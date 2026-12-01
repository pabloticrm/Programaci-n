package ejercicio17;

import java.util.Scanner;
import java.util.Arrays;

public class Ejercicio17 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Creo los dos arrays de 10 posiciones
        int[] primero = new int[10];
        int[] segundo = new int[10];

        // Introduzco los 10 primeros numeros
        System.out.println("Introduce los primeros 10 numeros:");

        for (int i = 0; i < 10; i++) {

            System.out.print("Numero: ");
            primero[i] = teclado.nextInt();

        }

        // Introduzco los 10 ultimos numeros
        System.out.println("Introduce los siguientes 10 numeros:");

        for (int i = 0; i < 10; i++) {

            System.out.print("Numero: ");
            segundo[i] = teclado.nextInt();

        }

        // Comparo los dos arrays
        if (Arrays.equals(primero, segundo)) {

            System.out.println("Los dos arrays son iguales.");

        } else {

            System.out.println("Los dos arrays son diferentes.");

        }

        teclado.close();
    }
}
