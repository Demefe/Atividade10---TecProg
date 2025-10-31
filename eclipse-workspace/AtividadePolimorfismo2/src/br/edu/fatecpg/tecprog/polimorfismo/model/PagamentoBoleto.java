package br.edu.fatecpg.tecprog.polimorfismo.model;

public class PagamentoBoleto extends Pagamento{
	@Override
	public void processarPagamento() {
		System.out.println("Processando pagamento via Boleto Bancário!");
	}
}
