package lampada;

public class Lampada {

	boolean status;

	public void ligar() {
		status = true;
	}

	public void desligar() {
		status = false;
	}

	public String observar() {
		if (status) {
			return "Ligada";
		} else {
			return "Desligada";
		}
	}

}