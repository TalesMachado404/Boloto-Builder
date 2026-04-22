package br.com.tales.factory;

import br.com.caelum.stella.boleto.Banco;
import br.com.tales.bancos.Nubank; // Importa sua classe customizada

public class NubankFactory implements BoletoFactory {
    @Override
    public Banco criarBanco() {
        return new Nubank();
    }
}