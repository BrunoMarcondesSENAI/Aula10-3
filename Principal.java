package funcionarioInterface;

public class Principal {
	public static void main(String[] args) {
		System.out.println(" Classe Principal Funcionário ");

		Jornada funcionario1 = new Jornada(1, "José", "12345-678", 982, "Rua Catavento", 223.0, 8491);
		Horista funcionario2 = new Horista(2, "Maria", "94816-9741", 258, "Avenida Pindorama", 1112.0, 987);
		PessoaJuridica funcionario3 = new PessoaJuridica(3, "Alto Automóveis", "23561-8788", 1358, "Rua Zé Corredor",
				514566.0, 1110.0);

		funcionario1.exibir();
		System.out.println("Salário Jornada: R$" + funcionario1.calculaSalario());

		System.out.println("\n");

		funcionario2.exibir();
		System.out.println("Salário Horista: R$" + funcionario2.calculaSalario());

		System.out.println("\n");

		funcionario3.exibir();
		System.out.println("Salário Pessoa Jurídica: R$" + funcionario3.calculaSalario());

	}
}