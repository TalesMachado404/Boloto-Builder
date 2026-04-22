package br.com.tales.factory;

import br.com.caelum.stella.boleto.Banco;
import br.com.caelum.stella.boleto.bancos.Bradesco;

public class BradescoFactory implements BoletoFactory {
    @Override
    public Banco criarBanco() {
        return new Bradesco();
    }
}