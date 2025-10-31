package br.edu.fatecpg.tecprog.polimorfismo.model;

public class Produto {
	public String nome;
	public double preco;
	public int qtdEstoque;
	
	public Produto(String nome) {
		this.nome = nome;
	}
	public Produto(String nome, double preco) {
		this.nome = nome;
		this.preco = preco;
	}
	public Produto(String nome, double preco, int qtdEstoque) {
		this.nome = nome;
		this.preco = preco;
		this.qtdEstoque = qtdEstoque;
	}
	@Override
	public String toString() {
		return "Produto [nome=" + nome + ", preco=" + preco + ", qtdEstoque=" + qtdEstoque + "]";
	}		
}
