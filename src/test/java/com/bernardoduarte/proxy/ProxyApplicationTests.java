package com.bernardoduarte.proxy;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ProxyApplicationTests {

	@Test
	void contextLoads() {
	}

	@Test
	void deveRegistrarTaxaNoGerenciadorRealViaProxy() {
		GerenciadorTaxaCambioProxy proxy = new GerenciadorTaxaCambioProxy();
		Funcionario administrador = new Funcionario("Ana", true);

		TaxaCambio taxa = proxy.registrarTaxa("USD", 5.17);

		assertNotNull(taxa);
		assertEquals(1, proxy.listarTaxas(administrador).size());
	}

	@Test
	void deveBloquearAcessoParaNaoAdministrador() {
		GerenciadorTaxaCambioProxy proxy = new GerenciadorTaxaCambioProxy();
		Funcionario operador = new Funcionario("Bruno", false);
		proxy.registrarTaxa("EUR", 5.62);

		ByteArrayOutputStream saida = new ByteArrayOutputStream();
		PrintStream saidaOriginal = System.out;

		try {
			System.setOut(new PrintStream(saida, true));
			assertTrue(proxy.listarTaxas(operador).isEmpty());
		} finally {
			System.setOut(saidaOriginal);
		}

		assertTrue(saida.toString().contains("Acesso negado para o funcionario: Bruno"));
	}

	@Test
	void deveExibirPainelParaAdministrador() {
		GerenciadorTaxaCambioProxy proxy = new GerenciadorTaxaCambioProxy();
		Funcionario administrador = new Funcionario("Ana", true);
		proxy.registrarTaxa("USD", 5.17);
		proxy.registrarTaxa("GBP", 6.55);

		ByteArrayOutputStream saida = new ByteArrayOutputStream();
		PrintStream saidaOriginal = System.out;

		try {
			System.setOut(new PrintStream(saida, true));
			assertDoesNotThrow(() -> System.out.println(proxy.exibirPainel(administrador)));
		} finally {
			System.setOut(saidaOriginal);
		}

		String painel = saida.toString();
		assertTrue(painel.contains("Gerenciador de Taxa de Cambio (Proxy)"));
		assertTrue(painel.contains("Moeda: USD | Taxa: US$ 5.17"));
		assertTrue(painel.contains("Moeda: GBP | Taxa: GBP 6.55"));
	}
}
