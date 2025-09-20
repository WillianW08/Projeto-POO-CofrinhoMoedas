package br.com.cofrinho;

import java.util.ArrayList;

public class Cofrinho {
	private ArrayList<Moeda> listaMoedas  = new ArrayList<>();
	
	public void adicionar(Moeda moeda) {
		listaMoedas.add(moeda);
	}
	
	public void remover(Moeda moeda) {
		listaMoedas.remove(moeda);
	}
	
	public void listar() {
		if (listaMoedas.isEmpty()) {
			System.out.println("Cofrinho vazio.");
			return;
			
		} 
		for (Moeda moeda : listaMoedas) {
				moeda.info();
			}
		}
	
	public double totalConvertido() {
		double total = 0;
		for (Moeda moeda : listaMoedas) {
			total += moeda.converter();
		}
		System.out.printf("Total convertido para Reais: R$%.2f\n", total);
		return total;
	}
	
	public boolean existeMoedaTipo(Class<? extends Moeda> tipo) {
		for (Moeda moeda : listaMoedas) {
			if (tipo.isInstance(moeda)) {
				return true;
			}
		}
		return false;
	}

}