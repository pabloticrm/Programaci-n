package Ejercicio4;

public class TiposdeVariables {

	enum Talla {
		
		Pequeña, Mediana, Grande, Extragrande
	}

	public static void main(String[] args) {
	
		Talla t1 = Talla.Pequeña;
		Talla t2 = Talla.Mediana;
		Talla t3 = Talla.Grande;
		Talla t4 = Talla.Extragrande;
		
		System.out.println("La primera variable es: " + t1);
		
		System.out.println("La segunda variable es: " + t2);
		
		System.out.println("La tercera variable es: " + t3);
		
		System.out.println("La cuarta variable es: " + t4);
		
		
	}

}
