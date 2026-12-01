package ejercicio1;

import java.util.Scanner;

public class Ejercicio1 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        // Pido una frase al usuario
        System.out.println("Introduce una frase: ");
        String frase = teclado.nextLine();
        
        // Divido la frase en palabras
        String[] palabras = frase.split(" ");

        // Recorro el array mostrando cada palabra
        for (int i = 0; i < palabras.length; i++) {
            System.out.println(palabras[i]);
        }

        teclado.close();
    }
}