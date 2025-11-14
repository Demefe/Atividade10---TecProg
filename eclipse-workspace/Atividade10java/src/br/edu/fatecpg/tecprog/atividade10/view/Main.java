package br.edu.fatecpg.tecprog.atividade10.view;
import br.edu.fatecpg.tecprog.atividade10.model.*;

public class Main {

	public static void main(String[] args) {
		// PARTE 1 - EMPRESA COM CLIENTE	
		Cliente c1 = new Cliente("Davi", "davi@email.com");
		Cliente c2 = new Cliente("Sabrina", "sabrina@email.com");
		Cliente c3 = new Cliente("Manito", "manito@email.com");
		Cliente c4 = new Cliente("Manita", "manita@email.com");
		Cliente c5 = new Cliente("Manite", "manite@email.com");
		Cliente c6 = new Cliente("Oia", "oia@email.com");
		Empresa e1 = new Empresa();
		
		e1.adicionarCliente(c1);
		e1.adicionarCliente(c2);
		e1.adicionarCliente(c3);
		e1.adicionarCliente(c4);
		e1.adicionarCliente(c5);
		e1.adicionarCliente(c6);
		e1.exibirClientes();
		
		// PARTE 2 - EMPRESA COM FUNCIONARIO
		Funcionario f1 = new Funcionario("Robertinho", "Mágico de Cartas", 1950.50);
		Funcionario f2 = new Funcionario("Cleitinho", "Segurança", 2625.00);
		Funcionario f3 = new Funcionario("Gerson", "Barista", 2315.90);
		Funcionario f4 = new Funcionario("Robertinho", "Mágico de Cartas", 1950.50);
		Funcionario f5 = new Funcionario("Robertinho", "Mágico de Cartas", 1950.50);
		Funcionario f6 = new Funcionario("Robertinho", "Mágico de Cartas", 1950.50);
		Funcionario f7 = new Funcionario("Robertinho", "Mágico de Cartas", 1950.50);
		Funcionario f8 = new Funcionario("Robertinho", "Mágico de Cartas", 1950.50);
		Funcionario f9 = new Funcionario("Robertinho", "Mágico de Cartas", 1950.50);
		Funcionario f10 = new Funcionario("Robertinho", "Mágico de Cartas", 1950.50);
		Funcionario f11 = new Funcionario("Robertinho", "Mágico de Cartas", 1950.50);
		
		e1.adicionarFuncionario(f1);
		e1.adicionarFuncionario(f2);
		e1.adicionarFuncionario(f3);
		e1.exibirFuncionarios();
		e1.calcularFolhaSalarial();
		
		System.out.println(e1.exibirClientes());
	}

}
