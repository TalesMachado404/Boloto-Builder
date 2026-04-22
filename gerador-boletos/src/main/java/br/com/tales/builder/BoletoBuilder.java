package br.com.tales.builder;

import java.util.Calendar;
import br.com.caelum.stella.boleto.Banco;
import br.com.caelum.stella.boleto.Beneficiario;
import br.com.caelum.stella.boleto.Boleto;
import br.com.caelum.stella.boleto.Datas;
import br.com.caelum.stella.boleto.Pagador;
import br.com.tales.factory.BoletoFactory;

public class BoletoBuilder {
    private Banco banco;
    private Datas datas;
    private Beneficiario beneficiario;
    private Pagador pagador;
    private String valor;
    private String nossoNumero;
    private String numeroDoDocumento;
    private String carteira; 

    public BoletoBuilder(BoletoFactory factory) {
        this.banco = factory.criarBanco();
    }

    public BoletoBuilder comDatas(int dia, int mes, int ano) {
        Calendar vencimento = Calendar.getInstance();
        vencimento.set(2023, mes - 1, dia);
        
        Calendar dataDocumento = Calendar.getInstance();
        dataDocumento.set(2023, 0, 1); 

        this.datas = Datas.novasDatas()
                        .comDocumento(dataDocumento)
                        .comProcessamento(dataDocumento)
                        .comVencimento(vencimento);
        return this;
    }

    public BoletoBuilder para(String nome, String cpf, String logradouro, String bairro, String cidade, String uf, String cep) {
        br.com.caelum.stella.boleto.Endereco enderecoObjeto = br.com.caelum.stella.boleto.Endereco.novoEndereco()
                .comLogradouro(logradouro)
                .comBairro(bairro)
                .comCidade(cidade)
                .comUf(uf)
                .comCep(cep);

        this.pagador = Pagador.novoPagador()
                        .comNome(nome)
                        .comDocumento(cpf)
                        .comEndereco(enderecoObjeto);
        return this;
    }
    
    public BoletoBuilder de(String empresa, String cnpj, String agencia, String conta, String enderecoEmpresa) {
        br.com.caelum.stella.boleto.Endereco enderecoObjeto = br.com.caelum.stella.boleto.Endereco.novoEndereco()
                .comLogradouro(enderecoEmpresa); 

        this.beneficiario = Beneficiario.novoBeneficiario()
                .comNomeBeneficiario(empresa)
                .comDocumento(cnpj) 
                .comAgencia(agencia).comDigitoAgencia("1")
                .comCodigoBeneficiario(conta).comDigitoCodigoBeneficiario("1")
                .comEndereco(enderecoObjeto);
                
        return this;
    }

    public BoletoBuilder comCarteira(String carteira) {
        this.carteira = carteira;
        return this;
    }

    public BoletoBuilder valor(String valor) {
        this.valor = valor;
        return this;
    }
    
    public BoletoBuilder comNumeros(String nossoNumero, String numeroDoDocumento) {
        this.nossoNumero = nossoNumero;
        this.numeroDoDocumento = numeroDoDocumento;
        return this;
    }

    public Boleto construir() {
        if (this.beneficiario != null) {
            if (this.nossoNumero != null) {
                this.beneficiario.comNossoNumero(this.nossoNumero)
                                 .comDigitoNossoNumero("0"); 
            }
            
            if (this.carteira != null) {
                this.beneficiario.comCarteira(this.carteira);
            }
        }

        return Boleto.novoBoleto()
                .comBanco(this.banco)
                .comDatas(this.datas)
                .comPagador(this.pagador)
                .comBeneficiario(this.beneficiario)
                .comNumeroDoDocumento(this.numeroDoDocumento)
                .comValorBoleto(this.valor);
    }
}
