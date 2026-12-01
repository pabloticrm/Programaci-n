package ejercicio15;

import java.util.Scanner;
import java.util.Arrays;

public class Ejercicio15 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Pido el tamaño del array
        System.out.print("Introduce el tamaño N: ");
        int N = teclado.nextInt();

        // Pido el valor que quiero guardar
        System.out.print("Introduce el valor M: ");
        int M = teclado.nextInt();

        // Creo el array
        int[] numeros = new int[N];

        // Relleno todas las posiciones con M
        Arrays.fill(numeros, M);

        // Muestro el contenido del array
        System.out.println("Contenido del array:");
        System.out.println(Arrays.toString(numeros));

        teclado.close();
    }
}
