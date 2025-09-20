package br.com.cofrinho;

public class Moeda {
		public double valor;

	public Moeda(double valor) {
		this.valor = valor;
	}

	public double getValor() {
		return valor;
	}
	
@Override
	public boolean equals(Object obj) {
		if (obj instanceof Moeda) {
			Moeda outraMoeda = (Moeda) obj;
			return this.valor == outraMoeda.valor;
		}
		return false;
	}

public void info() {
	
}

public double converter() {
	return 0;
}
}
