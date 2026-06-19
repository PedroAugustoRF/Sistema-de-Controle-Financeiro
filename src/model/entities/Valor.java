package model.entities;

public record Valor(Double valor) {
	public Valor {
		if(valor < 0) {
			throw new IllegalArgumentException("Preço inválido");
		}
	}
	public Double getValor() {
		return valor;
	}
}
