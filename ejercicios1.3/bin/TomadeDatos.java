*
/* Obketivo: calcular el salario neto del usuario y mostrar una ficha que se lo indique
 * Autor: Pablo Romero Murillo
 * Fecha: 7/10/2026
 */

import java.util.Scanner;

public class TomadeDatos {

	

	public static void main(String[] args) {
	Scanner teclado = new Scanner(System.in);
	
	//Pido el nombre al usuario
	String nombre;
	System.out.println("Nombre: ");
	nombre = teclado.nextLine();
	
	//Pido los apellidos del usuario
	String apellidos; 
	System.out.println("Apellidos: ");
	apellidos = teclado.nextLine();
	
	//Pido fecha de nacimiento del usuario 
	short nacimiento;
	System.out.println("Año de nacimiento ");
	nacimiento = teclado.nextByte();
	teclado.nextLine();
	
	//Pido el salario bruto
	System.out.println("Cuanto cobras: ");
	double salarioBruto = teclado.nextDouble();
	
	//Solicito la vida laboral del usuario 
	byte vidalaboral;
	System.out.println("Años trabajando: ");
	vidalaboral = teclado.nextByte();
	teclado.nextLine();
	
	//Pongo un salario bruto cualquiera y le añado el IRPF para que me de el neto
	double salarioneto = salarioBruto - (salarioBruto * 0.15);
	
	//Incremento del 2% = 0.02 -- LOS DECIMALES SE PONEN CON "."
	double porcentajeSubida = vidalaboral * 0.02;
	
	//Multiplico neto y el porcentaje de subida 
	double aumento = salarioneto * porcentajeSubida;
	
	//Sumo tanto el amuento como el salario neto 
	double salarioFinal = salarioneto + aumento;
	
	//Hago la ficha
	System.out.println("Estimado " + nombre  + " " + apellidos);
	System.out.println("Su salario bruto es: " + salarioBruto + " €");
	//Lo pongo así por que no sé poner el IRPF junto al salario neto
	System.out.println("Teniendo en ceunta un IRPF del 15%,");
	System.out.println("+ su salario neto es:" + salarioneto + " €");
	System.out.println("Debido a sus años trabajando en la empresa:" + vidalaboral + " años trabajando en la empresa,");
	System.out.println("el aumento es del. " + aumento + " €");
	System.out.println("El salario total es de: " + salarioFinal + " €");
	
	
	}

}
