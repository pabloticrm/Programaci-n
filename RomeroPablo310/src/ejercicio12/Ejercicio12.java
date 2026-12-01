package ejercicio12;


import java.util.Scanner;

public class Ejercicio12 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Creo un array de 10 enteros
        int[] numeros = new int[10];

        // Variable para guardar la opcion elegida
        char opcion;

        // El menu se repetira hasta elegir la opcion c
        do {

            System.out.println("\n--- MENU ---");
            System.out.println("a. Mostrar valores");
            System.out.println("b. Introducir valor");
            System.out.println("c. Salir");
            System.out.print("Elige una opcion: ");

            opcion = teclado.next().charAt(0);

            switch (opcion) {

                case 'a':

                    // Muestro todos los valores del array
                    System.out.println("Valores del array:");

                    for (int i = 0; i < 10; i++) {

                        System.out.println("Posicion " + i + ": " + numeros[i]);

                    }

                    break;

                case 'b':

                    // Pido el valor y la posicion
                    System.out.print("Introduce el valor V: ");
                    int V = teclado.nextInt();

                    System.out.print("Introduce la posicion P: ");
                    int P = teclado.nextInt();

                    // Compruebo que la posicion sea valida
                    if (P >= 0 && P < 10) {

                        numeros[P] = V;

                        System.out.println("Valor guardado correctamente.");

                    } else {

                        System.out.println("La posicion no es valida.");

                    }

                    break;

                case 'c':

                    System.out.println("Saliendo del programa...");

                    break;

                default:

                    System.out.println("Opcion incorrecta.");

                    break;

            }

        } while (opcion != 'c');

        teclado.close();
    }
}
