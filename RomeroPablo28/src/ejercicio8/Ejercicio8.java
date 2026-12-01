package ejercicio8;

import java.util.Scanner;

public class Ejercicio8 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);

        // Solicitamos los datos personales.
        System.out.print("Introduce tu nombre: ");
        String nombre = teclado.nextLine();

        System.out.print("Introduce tus apellidos: ");
        String apellidos = teclado.nextLine();

        // Pedimos la edad y comprobamos que sea correcta.
        System.out.print("Introduce tu edad: ");
        int edad = teclado.nextInt();

        while (edad <= 17 || edad >= 45) {

            System.out.println("Esa edad no es correcta");

            System.out.print("Introduce tu edad: ");
            edad = teclado.nextInt();
        }

        // Solicitamos el numero de rutas realizadas.
        System.out.print("Introduce el numero de rutas realizadas: ");
        int numeroRutas = teclado.nextInt();

        // Solicitamos la distancia de la ultima ruta.
        System.out.print("Introduce la distancia de tu ultima ruta: ");
        double distanciaUltimaRuta = teclado.nextDouble();

        // Declaramos las variables para las cinco caminatas.
        double sumaDistancias = 0;
        double distanciaMayor = -1;
        String ciudadMayor = "";

        // Repetimos el proceso cinco veces.
        for (int i = 1; i <= 5; i++) {

            System.out.println("Datos de la caminata " + i);

            // Pedimos la distancia de la caminata.
            System.out.print("Introduce la distancia: ");
            double distancia = teclado.nextDouble();

            // Pedimos el numero de participantes.
            System.out.print("Introduce el numero de participantes: ");
            int participantes = teclado.nextInt();

            // Consumimos el salto de linea pendiente.
            teclado.nextLine();

            // Pedimos la ciudad.
            System.out.print("Introduce la ciudad: ");
            String ciudad = teclado.nextLine();

            // Sumamos la distancia para calcular la media.
            sumaDistancias = sumaDistancias + distancia;

            // Comprobamos si es la ruta mas larga.
            if (distancia > distanciaMayor) {

                distanciaMayor = distancia;
                ciudadMayor = ciudad;

            }
        }

        // Calculamos la distancia media de las cinco caminatas.
        double distanciaMedia = sumaDistancias / 5;

        // Mostramos la ficha final.
        System.out.println("-----------------------------------");
        System.out.println("Nombre: " + nombre + " " + apellidos);
        System.out.println("Edad: " + edad);
        System.out.println("Numero de rutas realizadas: " + numeroRutas);
        System.out.println("Distancia media (5 ultimas rutas): " + distanciaMedia);
        System.out.println("Distancia mas larga: " + distanciaMayor);
        System.out.println("Ciudad de la ruta mas larga: " + ciudadMayor);
        System.out.println("-----------------------------------");

     
    }
}