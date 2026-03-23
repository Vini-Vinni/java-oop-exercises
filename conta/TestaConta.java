package conta;

public class TestaConta {

	public static void main(String[] args) {
		Conta i = new Conta();
		
		i.nrAgencia = "1";
		i.codBanco = 234;
		i.nrConta = "01945";
		i.titular = "FULANO";
		i.saldo = 10000.0;
		
		System.out.println("* -----------------------------");
		System.out.println("* AGENCIA: " + i.nrAgencia + " BANCO: " + i.codBanco);
		System.out.println("* CONTA CORRENTE: " + i.nrConta);
		System.out.println("* TITULAR: " + i.titular);
		System.out.println("* SALDO: R$" + i.saldo);
		System.out.println("* -----------------------------");

	}

}
