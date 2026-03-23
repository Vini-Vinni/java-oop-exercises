package agencia;

public class TestaAgencia {

	public static void main(String[] args) {
		Agencia i = new Agencia();
		
		i.nrAgencia = "1";
		i.codBanco = 234;
		
		System.out.println("* -----------------------------");
		System.out.println("* AGENCIA: " + i.nrAgencia);
		System.out.println("* BANCO: " + i.codBanco);
		System.out.println("* -----------------------------");
	}

}
