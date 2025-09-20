package br.com.cofrinho;

public class Euro extends Moeda {
	public Euro(double valor) {
		super(valor);
	}

	@Override
	public void info() {
		System.out.println("Euro - Valor: €%.sf\n" + valor);
	}

	@Override
	public double converter() {
		return valor * 5.5; // exemplo de taxa de conversão
	}
	 

}
