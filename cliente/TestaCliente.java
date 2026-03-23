package cliente;

public class TestaCliente {

	public static void main(String[] args) {
        Cliente i = new Cliente();
		
		i.nomeCliente = "FULANO";
		i.cpfCliente = "234232323";
		
		System.out.println("* -----------------------------");
		System.out.println("* NOME: " + i.nomeCliente);
		System.out.println("* CPF: " + i.cpfCliente);
		System.out.println("* -----------------------------");

	}

}
