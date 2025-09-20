package br.com.cofrinho;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		Cofrinho cofrinho = new Cofrinho();
		int opcao;
		
		do {
			System.out.println("Menu Cofrinho:");
			System.out.println("1. Adicionar moeda");
			System.out.println("2. Remover moeda");
			System.out.println("3. Listar moedas");
			System.out.println("4. Total convertido para Reais");
			System.out.println("5. Sair");
			System.out.print("Escolha uma opção: ");
			opcao = scanner.nextInt();
			
			switch (opcao) {
				case 1:
					System.out.print("Digite o tipo de moeda (1-Dolar, 2-Euro, 3-Real): ");
					int tipo = scanner.nextInt();
					System.out.print("Digite o valor da moeda: ");
					double valor = scanner.nextDouble();
					
					Moeda moeda = switch (tipo) {
						case 1 -> new Dolar(valor);
						case 2 -> new Euro(valor);
						case 3 -> new Real(valor);
						default -> null;
					};
					
					if (moeda != null) {
						cofrinho.adicionar(moeda);
						System.out.println("Moeda adicionada com sucesso!");
					} else {
						System.out.println("Tipo de moeda inválido.");
					}
					break;
					
				case 2:
					System.out.print("Digite o tipo de moeda a remover (1-Dolar, 2-Euro, 3-Real): ");
					int tipoRemover = scanner.nextInt();

					Class<? extends Moeda> classeMoedaRemover = switch (tipoRemover) {
						case 1 -> Dolar.class;
						case 2 -> Euro.class;
						case 3 -> Real.class;
						default -> null;
					};

					if (classeMoedaRemover == null) {
						System.out.println("Tipo de moeda inválido.");
						break;
					}

					if (!cofrinho.existeMoedaTipo(classeMoedaRemover)) {
						System.out.println("Não há moedas desse tipo no cofre para remover.");
						break;
					}

					System.out.print("Digite o valor da moeda a remover: ");
					double valorRemover = scanner.nextDouble();

					Moeda moedaRemover = switch (tipoRemover) {
						case 1 -> new Dolar(valorRemover);
						case 2 -> new Euro(valorRemover);
						case 3 -> new Real(valorRemover);
						default -> null;
					};

					if (moedaRemover != null) {
						cofrinho.remover(moedaRemover);
						System.out.println("Moeda removida com sucesso!");
					} else {
						System.out.println("Tipo de moeda inválido.");
					}
					break;
					
				case 3:
					cofrinho.listar();
					break;
					
				case 4:
					double total = cofrinho.totalConvertido();
					System.out.printf("Total convertido para Reais: R$%.2f\n", total);
					break;
					
				case 5:
					System.out.println("Saindo...");
					break;
					
				default:
					System.out.println("Opção inválida. Tente novamente.");
		}		
			} while (opcao != 5);
		scanner.close();
		
	}

}