package com.bernardoduarte.proxy;

import java.util.List;

public interface IGerenciadorTaxaCambio {

	TaxaCambio registrarTaxa(String moeda, double valorEmReais);

	void atualizarTaxa(String moeda, double novoValorEmReais);

	List<TaxaCambio> listarTaxas(Funcionario funcionario);

	String exibirPainel(Funcionario funcionario);
}
