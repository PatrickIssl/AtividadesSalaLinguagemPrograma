package fag;

import java.util.Scanner;

public class DadosUsuarios {
	public static void main(String args[]) {
		Scanner scanner = new Scanner(System.in);

		System.out.println("Qual a sua idade? ");
		int idade = scanner.nextInt();
		
		scanner.nextLine();
		System.out.println("Qual o seu nome? ");
		String nome = scanner.nextLine();

		System.out.println("Qual seu cpf? ");
		String cpf = scanner.nextLine();
		
		System.out.println("Sua idade é " + idade + " anos");
		System.out.println("Seu nome é " + nome + "!");
		System.out.println("Seu cpf é " + cpf + "!");

		scanner.close();
 	}
}