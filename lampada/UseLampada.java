package lampada;

public class UseLampada {

	public static void main(String[] args) {
		Lampada lampada1 = new Lampada();
		Lampada lampada2 = new Lampada();

		lampada1.ligar();
		lampada2.desligar();

		System.out.println("Lampada 1: " + lampada1.observar());
		System.out.println("Lampada 2: " + lampada2.observar());
	}

}