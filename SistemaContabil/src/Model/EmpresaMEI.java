package Model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;



public class EmpresaMEI {
	
	/*Parâmetros legais
    Limite de receita bruta anual: R$ 81.000,00 (média de R$ 6.750,00/mês) - Lei Complementar 123/2006, art. 18-A, § 1º.
    Valor mensal do DAS-MEI: 5% do salário mínimo (R$ 1.621,00 × 5% = R$ 81,05 de INSS) + R$ 1,00 de ICMS (comércio/indústria) 
    e/ou R$ 5,00 de ISS (serviços) - Lei Complementar 123/2006, art. 18-A, § 3º.
    Funcionário: o MEI pode ter no máximo 1 empregado, com salário mínimo ou piso da categoria - Lei Complementar 123/2006, art. 18-C.
	Fonte: planalto.gov.br / Receita Federal (Portal do Simples Nacional). Data da consulta: 20/09/2026*/
	public static final BigDecimal LIMITEFATURAMENTO =  new BigDecimal("81000"); // tem que ser texto, se não não tem precisão
	public static final BigDecimal SALARIOMINIMO =  new BigDecimal("1621.00");
	public static final BigDecimal INSS = SALARIOMINIMO.multiply(new BigDecimal("0.05"));
	public static final BigDecimal ICMS = new BigDecimal("1.00");
	public static final BigDecimal ISS = new BigDecimal("5.00");
	private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	
	private String cnpj;
	private String razaoSocial;
	private String nomeFantasia;
	private String municipio;
	private String estado;
	private String ocupacaoPrincipal;
	private String ocupacaoSecundaria;
	private BigDecimal faturamentoAnual;
	private BigDecimal faturamentoMensal;
	private BigDecimal valorMensalDAS;
	private LocalDate datadeAbertura;
    private String existeEmpregado;
    
    public EmpresaMEI() {
		
	}

	public EmpresaMEI(String cnpj, String razaoSocial, String nomeFantasia, String estado, String municipio, String ocupacaoPrincipal,
			String ocupacaoSecundaria, BigDecimal faturamentoAnual, BigDecimal faturamentoMensal, BigDecimal valorMensalDAS,
			LocalDate datadeAbertura, String existeEmpregado) {
		this.setCnpj(cnpj);
		this.setRazaoSocial(razaoSocial);
		this.setNomeFantasia(nomeFantasia);
		this.setEstado(estado);
		this.setMunicipio(municipio);
		this.setOcupacaoPrincipal(ocupacaoPrincipal);
		this.setOcupacaoSecundaria(ocupacaoSecundaria);
		this.setFaturamentoAnual(faturamentoAnual);
		this.setFaturamentoMensal(faturamentoMensal);
		this.setValorMensalDAS(valorMensalDAS);
		this.setDatadeAbertura(datadeAbertura);
		this.setExisteEmpregado(existeEmpregado);
	}

	//GETTERs E SETTERs
	public String getCnpj() {
		return cnpj;
	}

	public void setCnpj(String cnpj) {
	    if (cnpj == null || cnpj.isBlank()) {
	        throw new IllegalArgumentException("Erro! cnpj não pode ser vazio");
	    } 
	    String apenasNumeros = cnpj.replaceAll("[^0-9]", ""); // funcao para retirar caracteres indesejados de uma String
	    if (apenasNumeros.length() != 14) {
		        throw new IllegalArgumentException("Erro! cnpj deve conter 14 números");
	    } 
	    this.cnpj = apenasNumeros;
	}

	public String getRazaoSocial() {
		return razaoSocial;
	}

	public void setRazaoSocial(String razaoSocial) {
		if(razaoSocial == null || razaoSocial.isBlank()) {
			throw new IllegalArgumentException("Erro! Razao Social não pode ser vazia");
		}
		else {
			this.razaoSocial = razaoSocial;
		}
	}
	public String getNomeFantasia() {
		return nomeFantasia;
	}
	public void setNomeFantasia(String nomeFantasia) {
		this.nomeFantasia = nomeFantasia;
	}
	public String getMunicipio() {
		return municipio;
	}

	public void setMunicipio(String municipio) {
		this.municipio = municipio;
	}
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
	public String getOcupacaoPrincipal() {
		return ocupacaoPrincipal;
	}
	public void setOcupacaoPrincipal(String ocupacaoPrincipal) {
		if (ocupacaoPrincipal != null && !ocupacaoPrincipal.isBlank()
	            && ((ocupacaoPrincipal.equalsIgnoreCase("Comercio")
	            || ocupacaoPrincipal.equalsIgnoreCase("Industria")
	            || ocupacaoPrincipal.equalsIgnoreCase("Servico")))) {
			this.ocupacaoPrincipal = ocupacaoPrincipal;
		} else {
			throw new IllegalArgumentException("Erro! Ocupação Principal Invalida, escolha entre Comercio, Industria ou Servico");
		}
	}
	public String getOcupacaoSecundaria() {
		return ocupacaoSecundaria;
	}
	public void setOcupacaoSecundaria(String ocupacaoSecundaria) {
		if (ocupacaoSecundaria != null && !ocupacaoSecundaria.isBlank()
	            && !ocupacaoSecundaria.equalsIgnoreCase("Comercio")
	            && !ocupacaoSecundaria.equalsIgnoreCase("Industria")
	            && !ocupacaoSecundaria.equalsIgnoreCase("Servico")) {
	        throw new IllegalArgumentException("Erro! Ocupação Secundária inválida, escolha entre Comercio, Industria, Servico ou deixe em branco");
	    }
	    this.ocupacaoSecundaria = ocupacaoSecundaria;
	}
	public BigDecimal getFaturamentoAnual() {
		return faturamentoAnual;
	}
	public void setFaturamentoAnual(BigDecimal faturamentoAnual) {
		//Verificacao de negativo
		if(faturamentoAnual == null || faturamentoAnual.compareTo(BigDecimal.ZERO) < 0) {
			throw new IllegalArgumentException("Erro! Faturamento Anual não pode ser Negativo!");
		} else if(faturamentoAnual.compareTo(LIMITEFATURAMENTO) > 0) {
			throw new IllegalArgumentException("Erro! Faturamento Anual acima do limite do MEI!");
		} else {
			this.faturamentoAnual = faturamentoAnual;
		}
	}
	public BigDecimal getFaturamentoMensal() {
		return faturamentoMensal;
	}
	public void setFaturamentoMensal(BigDecimal faturamentoMensal) {
		//Verificacao de negativo
		if(faturamentoMensal == null || faturamentoMensal.compareTo(BigDecimal.ZERO) < 0) { 
			throw new IllegalArgumentException("Erro! Faturamento Mensal não pode ser Negativo!");
		} else {
			this.faturamentoMensal = faturamentoMensal;
		}
	}
	public BigDecimal getValorMensalDAS() {
		return valorMensalDAS;
	}
	public void setValorMensalDAS(BigDecimal valorMensalDAS) {
		//Verificacao de negativo
		if(valorMensalDAS == null || valorMensalDAS.compareTo(BigDecimal.ZERO) < 0) { 
			throw new IllegalArgumentException("Erro! Calculo do DAS não pode ser Negativo!");
		} else {
			this.valorMensalDAS = valorMensalDAS;
		}
	}
	
	public LocalDate getDatadeAbertura() {
		return datadeAbertura;
	}

	public void setDatadeAbertura(LocalDate datadeAbertura) {
		if (datadeAbertura == null) {
			throw new IllegalArgumentException("Erro! A data de início não pode estar vazia!");
		}
		this.datadeAbertura = datadeAbertura;
	}
	
	public String getExisteEmpregado() {
		return existeEmpregado;
	}

	public void setExisteEmpregado(String existeEmpregado) {
		this.existeEmpregado = existeEmpregado;
	}
	
	public BigDecimal calcularDas() {
		if (ocupacaoPrincipal == null) {
			throw new IllegalStateException("Informe a Ocupação Principal!");
		}
		BigDecimal valorMensalDAS = INSS;
		String ocupacaoPrincipal = this.ocupacaoPrincipal;
		String ocupacaoSecundaria = this.ocupacaoSecundaria == null ? "" : this.ocupacaoSecundaria; // sem secundaria, nao quebra
		if(ocupacaoPrincipal.equalsIgnoreCase("Comercio") || ocupacaoPrincipal.equalsIgnoreCase("Industria")
	            || ocupacaoSecundaria.equalsIgnoreCase("Comercio") || ocupacaoSecundaria.equalsIgnoreCase("Industria")) {
			valorMensalDAS = valorMensalDAS.add(EmpresaMEI.ICMS);
		}
		if (ocupacaoPrincipal.equalsIgnoreCase("Servico") 
				|| ocupacaoSecundaria.equalsIgnoreCase("Servico")) {
			valorMensalDAS = valorMensalDAS.add(EmpresaMEI.ISS);
		}
		valorMensalDAS = valorMensalDAS.setScale(2, java.math.RoundingMode.HALF_UP); // função para reduzir as casas decimais para 2
		return valorMensalDAS;
	}
	
	// Metodo para exibir
	public void exibir() {
		//Verificação simples antes de exibir os valores de Data para não quebrar a exibicao
				String data;
			    if (datadeAbertura == null) {
			        data = "não informada";
			    } else {
			        data = datadeAbertura.format(FORMATO);
			    }
			    String secundaria = (ocupacaoSecundaria == null || ocupacaoSecundaria.isBlank()) ? "Nenhuma" : ocupacaoSecundaria;
			    
		System.out.println("================= Dados da empresa =================\n"
				+ "- CNPJ: " + cnpj 
				+ "\n- Razão Social: " + razaoSocial
				+ "\n- Nome Fantasia: " + nomeFantasia
				+ "\n- Estado: " + estado
				+ "\n- Municipio: " + municipio
				+ "\n- Atividade Principal: " + ocupacaoPrincipal
				+ "\n- Atividade Secundaria: " + secundaria
				+ "\n- Faturamento Anual: R$" + faturamentoAnual 
				+ "\n- Faturamento Mensal: R$" + faturamentoMensal
				+ "\n- Valor Mensal do DAS: R$" + valorMensalDAS
				+ "\n- Data de Abertura: " + data
				+ "\n- Possui funcionário? " + existeEmpregado
				+ "\n==================================================="); 
	}
	
	//Funcao para salvar informaceos capturadas pelo controle no arquivo.txt
	public void salvar() throws IOException {
		File arquivo = new File("empresas_mei.txt");

		try (FileWriter fw = new FileWriter(arquivo, true);
				BufferedWriter bw = new BufferedWriter(fw)) {

			String secundaria = (ocupacaoSecundaria == null || ocupacaoSecundaria.isBlank()) ? "Nenhuma" : ocupacaoSecundaria;

			escrever(bw, "\n================= Dados da empresa =================");
			escrever(bw, "CNPJ: " + cnpj);
			escrever(bw, "Razão Social: " + razaoSocial);
			escrever(bw, "Nome Fantasia: " + nomeFantasia);
			escrever(bw, "Estado: " + estado);
			escrever(bw, "Município: " + municipio);
			escrever(bw, "Ocupação Principal: " + ocupacaoPrincipal);
			escrever(bw, "Ocupação Secundária: " + secundaria);
			escrever(bw, "Faturamento Anual: R$ " + faturamentoAnual);
			escrever(bw, "Faturamento Mensal: R$ " + faturamentoMensal);
			escrever(bw, "Valor Mensal do DAS: R$ " + valorMensalDAS);
			escrever(bw, "Data de Abertura: " + datadeAbertura.format(FORMATO));
			escrever(bw, "Possui Funcionário: " + existeEmpregado);
			escrever(bw, "===================================================");
		}
	}

	private void escrever(BufferedWriter bw, String linha) throws IOException {
		bw.write(linha);
		bw.newLine();
	}
 
}