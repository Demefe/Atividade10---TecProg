package br.edu.fatecpg.tecprog.polimorfismo.model;

public class Conversor {
	public double converter(double tempC) {
		return (tempC * 9/5) + 32;
	}
	public double converter(int quilometros) {
		return quilometros / 1.609;
	}
	public String converter(String palavra) {
		return palavra.toUpperCase();
	}
}
