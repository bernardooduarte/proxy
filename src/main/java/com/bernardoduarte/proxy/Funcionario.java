package com.bernardoduarte.proxy;

public class Funcionario {

	private final String nome;
	private final boolean administrador;

	public Funcionario(String nome, boolean administrador) {
		this.nome = nome;
		this.administrador = administrador;
	}

	public String getNome() {
		return nome;
	}

	public boolean isAdministrador() {
		return administrador;
	}
}
