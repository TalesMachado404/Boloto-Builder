package br.com.tales.factory;

import br.com.caelum.stella.boleto.Banco;
import br.com.caelum.stella.boleto.bancos.BancoDoBrasil;

public class BancoDoBrasilFactory implements BoletoFactory {
    @Override
    public Banco criarBanco() {
        return new BancoDoBrasil();
    }
}
