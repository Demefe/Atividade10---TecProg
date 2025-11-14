package br.edu.fatecpg.tecprog.atividade10.model;
import java.util.ArrayList;
import java.util.List;

public class Empresa {
	private List<Cliente> listaClientes = new ArrayList<>();
	private List<Funcionario> listaFuncionario = new ArrayList<>();
	
	public boolean adicionarCliente(Cliente c) {
		if(this.listaClientes.size() < 5) {
			this.listaClientes.add(c);
			return true;
		}
		else {
			return false;
		}	
	}
	
	public String exibirClientes() {
		String info = "";
		for(Cliente c : listaClientes) {
			info += c.toString() + "\n";
		}
		return info;
	}
	
	public String exibirFuncionarios() {
		String info = "";
		for(Funcionario f : listaFuncionario) {
			info += f.toString() + "\n";
		}
		return info;
	}
	
	public boolean adicionarFuncionario(Funcionario f) {
		if(this.listaFuncionario.size() < 10) {
			this.listaFuncionario.add(f);
			return true;
		}else {
			return false;
		}
	}
	
	public String calcularFolhaSalarial() {
		double somaSalario = 0;
		for(Funcionario f : this.listaFuncionario) {
			somaSalario += f.getSalario();
		}
		String info = Double.toString(somaSalario);
		return info;
	}
	
	private String calcularMediaSalarial(Calculadora c) {
		double soma = 0;
		double media;
		for(Funcionario f : this.listaFuncionario) {
			soma = c.somar(f.getSalario(), soma);
		}
		media = soma / this.listaFuncionario.size();
		String info = Double.toString(media);
		return info;
	}
	
	public String exibirMediaSalarial() {
		Calculadora c = new Calculadora();
		double media;
		media = Double.parseDouble(calcularMediaSalarial(c));
		String info = Double.toString(media);
		return info;
	}
}

