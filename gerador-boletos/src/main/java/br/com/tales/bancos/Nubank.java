package br.com.tales.bancos;

import java.net.URL;
import br.com.caelum.stella.boleto.Banco;
import br.com.caelum.stella.boleto.Beneficiario;
import br.com.caelum.stella.boleto.Boleto;
import br.com.caelum.stella.boleto.bancos.AbstractBanco;

public class Nubank extends AbstractBanco implements Banco {

    private static final long serialVersionUID = 1L;

    @Override
    public String getNumeroFormatado() {
        return "260";
    }

    @Override
    public URL getImage() {
        return Nubank.class.getResource("/br/com/caelum/stella/boleto/logos/260.png");
    }

    @Override
    public String getCarteiraFormatado(Beneficiario beneficiario) {
        return String.format("%02d", Integer.parseInt(beneficiario.getCarteira()));
    }

    @Override
    public String getCodigoBeneficiarioFormatado(Beneficiario beneficiario) {
        return beneficiario.getCodigoBeneficiario() + "-" + beneficiario.getDigitoCodigoBeneficiario();
    }

    @Override
    public String getNossoNumeroFormatado(Beneficiario beneficiario) {
        return beneficiario.getNossoNumero() + "-" + beneficiario.getDigitoNossoNumero();
    }

    @Override
    public String getNumeroFormatadoComDigito() {
        return "260-X";
    }

    public String getNossoNumeroECodDocumento(Boleto boleto) {
        return boleto.getBeneficiario().getNossoNumero();
    }

    @Override
    public String geraCodigoDeBarrasPara(Boleto boleto) {
        return "26091000000000000001234567890123456789012345"; // Apenas para teste visual
    }
}