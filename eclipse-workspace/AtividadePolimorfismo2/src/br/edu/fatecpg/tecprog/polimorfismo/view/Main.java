package br.edu.fatecpg.tecprog.polimorfismo.view;
import br.edu.fatecpg.tecprog.polimorfismo.model.*;

public class Main {

	public static void main(String[] args) {
		//1. Sobrescrita de métodos em uma hierarquia de veículos
		Carro c1 = new Carro();
		Bicicleta b1 = new Bicicleta();
		Calculadora Calc1 = new Calculadora();
		
		c1.Mover();
		b1.Mover();
		System.out.println("-----------------------");//separar exercícios
		//2. Sobrecarga de métodos
		System.out.println(Calc1.Somar(10, 5));
		System.out.println(Calc1.Somar(20, -5, -8));
		System.out.println(Calc1.Somar(1.5, 9.4));
		
		System.out.println("-----------------------");//separar exercícios
		//3. Sobrecarga de construtores
		Produto p1 = new Produto("Água");
		Produto p2 = new Produto("Suco", 10.50);
		Produto p3 = new Produto("Refrigerante", 7.50, 5);
		System.out.println(p1.toString());
		System.out.println(p2.toString());
		System.out.println(p3.toString());
		
		System.out.println("-----------------------");//separar exercícios
		//4. Sobrescrita de métodos em uma classe de pagamento
		Pagamento pag1 = new Pagamento();
		PagamentoCartao pag2 = new PagamentoCartao();
		PagamentoBoleto pag3 = new PagamentoBoleto();
		pag1.processarPagamento();
		pag2.processarPagamento();
		pag3.processarPagamento();
		
		System.out.println("-----------------------");//separar exercícios
		//5. Sobrecarga de métodos em uma classe de conversão
		Conversor conversor1 = new Conversor();
		System.out.println(conversor1.converter(0.0));
		System.out.println(conversor1.converter(10));
		System.out.println(conversor1.converter("tudo maiuscula"));
	}

}
