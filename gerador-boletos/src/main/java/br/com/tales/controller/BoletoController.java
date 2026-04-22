	package br.com.tales.controller;

	import java.time.LocalDate;
	import org.springframework.http.HttpHeaders;
	import org.springframework.http.MediaType;
	import org.springframework.http.ResponseEntity;
	import org.springframework.stereotype.Controller;
	import org.springframework.web.bind.annotation.PostMapping;
	import org.springframework.web.bind.annotation.RequestParam; // <-- ESSA LINHA É A MAIS IMPORTANTE

	import br.com.caelum.stella.boleto.Boleto;
	import br.com.caelum.stella.boleto.transformer.GeradorDeBoleto;
	import br.com.tales.builder.BoletoBuilder;
	import br.com.tales.factory.*;

@Controller
public class BoletoController {

	
	
    @PostMapping("/gerar-boleto")
    public ResponseEntity<byte[]> baixarBoleto(
            @RequestParam String banco,
            @RequestParam String carteira,
            @RequestParam String nossoNumero,
            @RequestParam String empresa,
            @RequestParam String cnpjEmpresa,
            @RequestParam String enderecoEmpresa,
            @RequestParam String agencia,
            @RequestParam String conta,
            @RequestParam String nomeCliente,
            @RequestParam String cpfCliente,
            @RequestParam String logradouro,
            @RequestParam String bairro,
            @RequestParam String cidade,
            @RequestParam String uf,
            @RequestParam String cep,
            @RequestParam String valor,
            @RequestParam String dataVencimento,
            @RequestParam String numeroDocumento) {
    	

        // 1. Factory
        BoletoFactory factory;
        if (banco.equalsIgnoreCase("ITAU")) factory = new ItauFactory();
        else if (banco.equalsIgnoreCase("BRADESCO")) factory = new BradescoFactory();
        else if (banco.equalsIgnoreCase("BB")) factory = new BancoDoBrasilFactory(); 
        else factory = new NubankFactory();

        LocalDate data = LocalDate.parse(dataVencimento);

        // 2. Builder 
        Boleto boleto = new BoletoBuilder(factory)
                .de(empresa, cnpjEmpresa, agencia, conta, enderecoEmpresa) 
                .para(nomeCliente, cpfCliente, logradouro, bairro, cidade, uf, cep)
                .comCarteira(carteira)
                .comNumeros(nossoNumero, numeroDocumento)
                .comDatas(data.getDayOfMonth(), data.getMonthValue(), data.getYear())
                .valor(valor)
                .construir();

        GeradorDeBoleto gerador = new GeradorDeBoleto(boleto);
        byte[] pdf = gerador.geraPDF();

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=boleto.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
}
