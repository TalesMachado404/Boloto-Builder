package br.com.tales.factory;

import br.com.caelum.stella.boleto.Banco;
import br.com.caelum.stella.boleto.bancos.Itau;

public class ItauFactory implements BoletoFactory {
    @Override
    public Banco criarBanco() {
        return new Itau();
    }
}