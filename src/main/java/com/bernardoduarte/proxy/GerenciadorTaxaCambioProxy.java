package com.bernardoduarte.proxy;

import java.util.List;

public class GerenciadorTaxaCambioProxy implements IGerenciadorTaxaCambio {

	private final IGerenciadorTaxaCambio gerenciadorReal;

	public GerenciadorTaxaCambioProxy() {
		this(new GerenciadorTaxaCambioReal());
	}

	public GerenciadorTaxaCambioProxy(IGerenciadorTaxaCambio gerenciadorReal) {
		this.gerenciadorReal = gerenciadorReal;
	}

	@Override
	public TaxaCambio registrarTaxa(String moeda, double valorEmReais) {
		return gerenciadorReal.registrarTaxa(moeda, valorEmReais);
	}

	@Override
	public void atualizarTaxa(String moeda, double novoValorEmReais) {
		gerenciadorReal.atualizarTaxa(moeda, novoValorEmReais);
	}

	@Override
	public List<TaxaCambio> listarTaxas(Funcionario funcionario) {
		if (!funcionario.isAdministrador()) {
			System.out.println("Acesso negado para o funcionario: " + funcionario.getNome());
			return List.of();
		}

		return gerenciadorReal.listarTaxas(funcionario);
	}

	@Override
	public String exibirPainel(Funcionario funcionario) {
		if (!funcionario.isAdministrador()) {
			return "Acesso negado para o funcionario: " + funcionario.getNome();
		}

		return gerenciadorReal.exibirPainel(funcionario);
	}
}
