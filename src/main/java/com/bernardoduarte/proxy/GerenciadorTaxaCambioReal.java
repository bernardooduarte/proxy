package com.bernardoduarte.proxy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GerenciadorTaxaCambioReal implements IGerenciadorTaxaCambio {

	private final List<TaxaCambio> taxas = new ArrayList<>();
	private final Map<String, TaxaCambioFactory> fabricas = new HashMap<>();

	public GerenciadorTaxaCambioReal() {
		fabricas.put("USD", new DolarAmericanoFactory());
		fabricas.put("EUR", new EuroFactory());
		fabricas.put("GBP", new LibraEsterlinaFactory());
	}

	@Override
	public TaxaCambio registrarTaxa(String moeda, double valorEmReais) {
		TaxaCambio taxa = criarTaxa(moeda, valorEmReais);
		taxas.add(taxa);
		return taxa;
	}

	@Override
	public void atualizarTaxa(String moeda, double novoValorEmReais) {
		for (TaxaCambio taxa : taxas) {
			if (taxa.getMoeda().equalsIgnoreCase(moeda)) {
				taxa.setValorEmReais(novoValorEmReais);
				return;
			}
		}

		System.out.println("Moeda nao encontrada no gerenciador: " + moeda);
	}

	@Override
	public List<TaxaCambio> listarTaxas(Funcionario funcionario) {
		return List.copyOf(taxas);
	}

	@Override
	public String exibirPainel(Funcionario funcionario) {
		StringBuilder painel = new StringBuilder();
		painel.append("=== Gerenciador de Taxa de Cambio (Proxy) ===").append(System.lineSeparator());
		for (TaxaCambio taxa : taxas) {
			painel.append("Moeda: ")
				.append(taxa.getMoeda())
				.append(" | Taxa: ")
				.append(taxa.getValorFormatado())
				.append(System.lineSeparator());
		}
		painel.append("=============================================");
		return painel.toString();
	}

	private TaxaCambio criarTaxa(String moeda, double valorEmReais) {
		TaxaCambioFactory fabrica = fabricas.get(moeda.toUpperCase());
		if (fabrica == null) {
			throw new IllegalArgumentException("Moeda nao suportada: " + moeda);
		}
		return fabrica.criarTaxa(valorEmReais);
	}
}
