/* Objetivo:
 * Autor: 
 * Fecha: 
 */
package romero;

import java.util.Scanner;

public class Pablo1 {
	
	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		//Le pido al cliente su nombre
		System.out.println("Inserte su nombre: ");
		String nombre = teclado.nextLine();
		
		//Le pregunto el tipo de cliente
		String V;
		String F;
		String N;
		System.out.println("¿Qué tipo de cliente eres? (V, F o N)");
		String tipoDeCliente = teclado.nextLine();
		
		//Le pregunto si es socio 
		System.out.println("¿Es cliente socio?");
		String clienteSocio = teclado.nextLine();

		//Cantidad de unidades compradas
		System.out.println("Ponga las cantidades compradas: ");
		short compras = teclado.nextShort();
		teclado.nextLine();
		
		//Pido el precio unitario de la comppra 
		System.out.println("Ponga el precio unitario del producto: ");
		double precioUnitario = teclado.nextDouble();
		teclado.nextLine();
		
		
	//Empiezo las sentencias if con el iva, dependiendo de si es V, F o N
		short volumen;
		if (volumen > 10) {
			System.out.println("Tienes un 10% con el subtotal");
			
		}else {
			System.out.println("Si ");
		}
	}

}
