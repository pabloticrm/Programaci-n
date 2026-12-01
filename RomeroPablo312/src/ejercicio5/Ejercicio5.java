package ejercicio5;

import java.util.Scanner;

public class Ejercicio5 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Pido una frase al usuario
        System.out.print("Introduce una frase: ");
        String frase = teclado.nextLine();

        // Convierto la frase a minusculas
        frase = frase.toLowerCase();

        // Elimino todos los espacios
        frase = frase.replace(" ", "");

        // Variable para comprobar si es un palindromo
        boolean esPalindromo = true;

        // Recorro la mitad de la frase
        for (int i = 0; i < frase.length() / 2; i++) {

            // Comparo el caracter del principio con el del final
            if (frase.charAt(i) != frase.charAt(frase.length() - 1 - i)) {

                esPalindromo = false;

            }

        }

        // Muestro el resultado
        if (esPalindromo) {

            System.out.println("La frase es un palindromo.");

        } else {

            System.out.println("La frase no es un palindromo.");

        }

        teclado.close();
    }
}