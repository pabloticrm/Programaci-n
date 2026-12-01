package ejercicio16;


import java.util.Arrays;

public class Ejercicio16 {

    public static void main(String[] args) {

        // Creo un array de 55 posiciones
        int[] numeros = new int[55];

        // Variable para controlar la posicion inicial
        int posicion = 0;

        // Recorro los numeros del 1 al 10
        for (int i = 1; i <= 10; i++) {

            // Relleno i posiciones con el valor i
            Arrays.fill(numeros, posicion, posicion + i, i);

            // Actualizo la posicion para el siguiente numero
            posicion = posicion + i;

        }

        // Muestro el resultado
        System.out.println(Arrays.toString(numeros));

    }
}
