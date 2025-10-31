package br.edu.fatecpg.tecprog.polimorfismo.model;

public class PagamentoCartao extends Pagamento{
	@Override
	public void processarPagamento() {
		System.out.println("Processando pagamento via Cartão de Crédito!");
	}
}
