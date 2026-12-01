
/* Objetivo: realizar un programa que calcule la media de cuatro importes y si supera los 300€, concederle un vale de descuento
 * Autor: Pablo Romero Murillo 
 * Fecha: 14/10/2026
 */

package ejercicio4;

import java.util.Scanner;

public class Ejercicio4{

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Solicito el nombre y apellido
        System.out.print("Introduce tu nombre: ");
        String nombre = teclado.nextLine();

        System.out.print("Introduce tus apellidos: ");
        String apellidos = teclado.nextLine();

        // Solicito los cuatro importes
        System.out.print("Importe de la primera compra: ");
        double importeGastado1 = teclado.nextDouble();

        System.out.print("Importe de la segunda compra: ");
        double importeGastado2 = teclado.nextDouble();

        System.out.print("Importe de la tercera compra: ");
        double importeGastado3 = teclado.nextDouble();

        System.out.print("Importe de la cuarta compra: ");
        double importeGastado4 = teclado.nextDouble();

        // Sumamos todos los importes
        double total = importeGastado1 + importeGastado2
                + importeGastado3 + importeGastado4;

        // Calculamos la media de las cuatro compras
        double media = total / 4;

        // Muestro la ficha del cliente
        System.out.println("\n---FICHA DEL CLIENTE ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Apellidos: " + apellidos);
        System.out.println("Importe gastado 1: " + importeGastado1 + " euros");
        System.out.println("Importe gastado 2: " + importeGastado2 + " euros");
        System.out.println("Importe gastado 3: " + importeGastado3 + " euros");
        System.out.println("Importe gastado 4: " + importeGastado4 + " euros");
        System.out.println("Importe total: " + total + " euros");
        System.out.println("Importe medio: " + media + " euros");

        // Comprobamos si tiene derecho al vale de descuento
        if (total >= 300) {
            System.out.println(
                    "¡Enhorabuena! Tiene un vale descuento de 50 euros.");
        } else {
            System.out.println(
                    "Lo sentimos, sus compras no han alcanzado los 300 euros este mes, no dispone de descuento.");
        }

        teclado.close();
    }
}

