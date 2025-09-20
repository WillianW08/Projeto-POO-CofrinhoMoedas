package br.com.cofrinho;

public class Dolar extends Moeda {

	public Dolar(double valor) {
		super(valor);
	}

	@Override
	public void info() {
		System.out.printf("Dólar - Valor: $%2f\n", valor);
		
	}
	
	@Override
	public double converter() {
		return this.valor * 5.0; // exemplo de taxa de conversão
	}
}