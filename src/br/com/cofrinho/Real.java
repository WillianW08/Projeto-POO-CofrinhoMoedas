package br.com.cofrinho;

public class Real extends Moeda {
	public Real(double valor) {
		super(valor);
	}

	@Override
	public void info() {
		System.out.printf("Real - Valor: R$%.2f\n", valor);
	}

	@Override
	public double converter() {
		return valor; // real não precisa converter
	}

}
