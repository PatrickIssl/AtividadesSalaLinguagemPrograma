package fag;

import java.util.Scanner;

public class Calculadora {
	public static void main(String args[]) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Qual o primeiro número? ");
		double num1 = scanner.nextDouble();

		System.out.println("Qual o segundo número? ");
		double num2 = scanner.nextDouble();

		System.out.println("Qual a operação ?");
		System.out.println(" -s para soma"); 
		System.out.println(" -sub para subtração");
		System.out.println(" -m para multiplicação");
		System.out.println(" -d para divisão");
		
		scanner.nextLine(); 
		String operacao = scanner.nextLine();

		double calc = 0.0;
		if (operacao.equals("s")) {
			calc = num1 + num2;
		}

		else if (operacao.equals("sub")) {
			calc = num1 - num2;
		}

		else if (operacao.equals("m")) {
			calc = num1 * num2;
		}

		else if (operacao.equals("d")) {
			if (num2 != 0) {
				calc = num1 / num2;
			}
			else {
				System.out.println("Erro Divisão por 0");
			}
		}
		else {
			System.out.println("Operação inválida");		
		}
		
		System.out.println("o calculo é igual á " + calc);

		scanner.close();
	}
}