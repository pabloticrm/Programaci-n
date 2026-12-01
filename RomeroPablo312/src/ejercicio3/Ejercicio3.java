package ejercicio3;

import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner (System.in);
		
		//Pido el nombre y los apellidos a el usuario
		System.out.println("Dime tu nombre: ");
		String nombre = teclado.nextLine();
		
		System.out.println("Dime tu primer apellido: ");
		String apellido1 = teclado.nextLine();
		
		System.out.println("Dime tu segundo apellido: ");
		String apellido2 = teclado.nextLine();
		
		//Extraigo las tres primeras letras de cada cadena 
		String parteNombre = nombre.substring(0, 3);
		String parteApellido1 = nombre.substring(0, 3);
		String parteApellido2 = nombre.substring(0, 3);
		
		//Uno las tres partes y las convierto a mayusculas 
		String codigo = (parteNombre + parteApellido1 + parteApellido2)
				.toUpperCase();
		
		//Muestro el codigo generado
		System.out.println("Tu codigo de usuario es: " + codigo);
		teclado.close();
	}

}
