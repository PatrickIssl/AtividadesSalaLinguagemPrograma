package fag;

import java.util.Iterator;
import java.util.Scanner;

public class CalculadoraMedia {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		for (int i = 0; i < 3; i++) {
			System.out.println("Qual o seu nome? ");
			String nome = scan.nextLine();
			
			System.out.println("Qual a Nota1? ");
			double nota1 = scan.nextDouble();
			
			System.out.println("Qual a Nota2? ");
			double nota2 = scan.nextDouble();
			
			System.out.println("Qual a Nota3? ");
			double nota3 = scan.nextDouble();
			
			scan.nextLine();
			
			double media = calcularMedia(nota1, nota2, nota3);		
			String status = verificacaoAprovacao(media);
			exibirInfos(nome, media, status);
		}
		
		scan.close();
	}
	public static double calcularMedia(double nt1, double nt2, double nt3) {
		double media_calculada = (nt1 + nt2 + nt3) / 3;
		return media_calculada;
	}
	public static String verificacaoAprovacao(double media) {
		if (media >= 7) {
			return "Aprovado!!!";
		}
		else {
			return "Reprovado!!!";
		}
	}
	public static void exibirInfos(String nomeAluno, double mediaAluno, String statusAluno) {
		System.out.println("Aluno " + nomeAluno + " sua média é " + mediaAluno + "e você está " + statusAluno);
	}
}