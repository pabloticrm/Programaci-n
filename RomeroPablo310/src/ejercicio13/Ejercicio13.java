package ejercicio13;


import java.util.Scanner;

public class Ejercicio13 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Pido el valor inicial
        System.out.print("Introduce el valor inicial V: ");
        int V = teclado.nextInt();

        // Pido el incremento
        System.out.print("Introduce el incremento I: ");
        int I = teclado.nextInt();

        // Pido el numero de valores
        System.out.print("Introduce la cantidad de valores N: ");
        int N = teclado.nextInt();

        // Creo el array
        int[] numeros = new int[N];

        // Relleno el array con la secuencia
        for (int i = 0; i < N; i++) {

            numeros[i] = V + (i * I);

        }

        // Muestro la secuencia
        System.out.println("La secuencia es:");

        for (int i = 0; i < N; i++) {

            System.out.print(numeros[i] + " ");

        }

        teclado.close();
    }
}
