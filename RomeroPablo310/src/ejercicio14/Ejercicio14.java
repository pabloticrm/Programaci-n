package ejercicio14;


public class Ejercicio14 {

    public static void main(String[] args) {

        // Creo un array de 55 posiciones
        int[] numeros = new int[55];

        // Variable para controlar las posiciones del array
        int posicion = 0;

        // Bucle para generar los numeros del 1 al 10
        for (int i = 1; i <= 10; i++) {

            // Repito cada numero tantas veces como su valor
            for (int j = 1; j <= i; j++) {

                numeros[posicion] = i;

                posicion++;

            }

        }

        // Muestro el contenido del array
        System.out.println("Contenido del array:");

        for (int i = 0; i < 55; i++) {

            System.out.print(numeros[i] + " ");

        }

    }
}
