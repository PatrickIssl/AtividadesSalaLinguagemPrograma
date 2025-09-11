package fag;

import java.util.Scanner;

public class CaixaEletronico {
	public static double Saldo;
	public static double SaqueDiario;
	public static final Scanner scan = new Scanner(System.in);
	
	public static void main(String[] args) {
		
		if (verificacaousuario()) {
			int operacao = 0;
			while (operacao != 4) {		
				System.out.println("Menu");
				System.out.println("O que voce deseja ?");
				System.out.println("1 - Consultar Saldo");
				System.out.println("2 - Depositar dinheiro");
				System.out.println("3 - Sacar dinheiro");
				System.out.println("4 - Sair");
				operacao = scan.nextInt();
			
				getoperacao(operacao);
			}
		}
		scan.close();
	}

	public static boolean verificacaousuario() {
		for(int i = 1; i <= 3; i++) {
			System.out.println("Qual a sua senha");
			String senha = scan.nextLine();
			if (senha.equals("123")) {
				return true; 
			}
		}
		System.out.println("Senha incorreta");
		return false;
	}
	
	public static void getoperacao(int operacao) {
		switch (operacao) {
		case 1:
			consultarSaldo();
			break;
		case 2:
			depositarDinheiro();
			break;
		case 3:
			sacarDinheiro();
			break;
		case 4:
			System.out.println("Volte Sempre");
			break;
		default:
			System.out.println("invalida");
		}
	}
	
	public static void consultarSaldo() {
		System.out.println("Seu saldo: R$"+ Saldo);
	}
	
	public static void depositarDinheiro() {
		
		System.out.println("Insira o valor do depósito");
		double deposito = scan.nextDouble();
	
		if (deposito <= 0) {
			System.out.println("Digite um valor válido");
		}
		else {	
			Saldo = Saldo + deposito;
		}
	}
	
	public static void sacarDinheiro() {
		
		System.out.println("Insira o valor do saque");
		double saque = scan.nextDouble();
		
		if (saque > Saldo) {
			System.out.println("Saldo insuficiente!");
		}
		else {
			SaqueDiario = SaqueDiario + saque; 
			if (SaqueDiario > 500) {
				System.out.println("Você ultrapassou o seu saque diário");
			}
			else {
				Saldo = Saldo - saque;
			}
		}
	}
}
