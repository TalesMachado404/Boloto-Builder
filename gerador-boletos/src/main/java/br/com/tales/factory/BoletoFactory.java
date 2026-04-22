package br.com.tales.factory;

import br.com.caelum.stella.boleto.Banco;

public interface BoletoFactory {
    Banco criarBanco();
}