import java.util.Scanner;

public class Main {
	 public static void main(String[] args) {
		 Scanner leer = new Scanner(System.in);
		 
		 
	        Moneda euro = new Moneda("Euro", "EUR", 1.0);
	        Moneda dolar = new Moneda("Dólar", "USD", 1.2); // Ejemplo de tasa
	        Conversor conversor = new Conversor();
	        double cantidadConvertida = conversor.convertir(euro, dolar, 100);
	        System.out.println("100 Euros son " + cantidadConvertida + " Dólares.");
	    }
}
