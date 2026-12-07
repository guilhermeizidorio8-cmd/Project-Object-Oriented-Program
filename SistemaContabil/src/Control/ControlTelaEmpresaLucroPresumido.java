package Control;

import View.TelaEmpresaLucroPresumido;
import Model.EmpresaLucroPresumido;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class ControlTelaEmpresaLucroPresumido implements ActionListener {

	private ArrayList<EmpresaLucroPresumido> empresaLucroPresumido = new ArrayList<>();
	TelaEmpresaLucroPresumido telaEmpresaLucroPresumido;

	public static void main(String[] arg) {
		new ControlTelaEmpresaLucroPresumido();
	}

	public ControlTelaEmpresaLucroPresumido() {
		telaEmpresaLucroPresumido = new TelaEmpresaLucroPresumido();
		addEventos();
	}

	public void addEventos() {
		telaEmpresaLucroPresumido.getButtonCadastro().addActionListener(this);
		telaEmpresaLucroPresumido.getButtonLimpar().addActionListener(this);
		telaEmpresaLucroPresumido.getButtonSugerirPercentual().addActionListener(this);
		telaEmpresaLucroPresumido.getButtonCalcularBasePresumida().addActionListener(this);
		telaEmpresaLucroPresumido.getButtonCalcularIrpj().addActionListener(this);
		telaEmpresaLucroPresumido.getButtonCalcularCsll().addActionListener(this);
		telaEmpresaLucroPresumido.getButtonCalcularPis().addActionListener(this);
		telaEmpresaLucroPresumido.getButtonCalcularCofins().addActionListener(this);
		telaEmpresaLucroPresumido.getButtonCalcularTotal().addActionListener(this);
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == telaEmpresaLucroPresumido.getButtonCadastro()) {
			cadastrar();
		} else if (e.getSource() == telaEmpresaLucroPresumido.getButtonLimpar()) {
			limpar();
		} else if (e.getSource() == telaEmpresaLucroPresumido.getButtonSugerirPercentual()) {
			sugerirPercentual();
		} else if (e.getSource() == telaEmpresaLucroPresumido.getButtonCalcularBasePresumida()) {
			calcularBasePresumida();
		} else if (e.getSource() == telaEmpresaLucroPresumido.getButtonCalcularIrpj()) {
			calcularIrpj();
		} else if (e.getSource() == telaEmpresaLucroPresumido.getButtonCalcularCsll()) {
			calcularCsll();
		} else if (e.getSource() == telaEmpresaLucroPresumido.getButtonCalcularPis()) {
			calcularPis();
		} else if (e.getSource() == telaEmpresaLucroPresumido.getButtonCalcularCofins()) {
			calcularCofins();
		} else if (e.getSource() == telaEmpresaLucroPresumido.getButtonCalcularTotal()) {
			calcularTotal();
		}
	}

	// Limpa todos os campos
	private void limpar() {
		telaEmpresaLucroPresumido.getJTextFieldCnpj().setText("");
		telaEmpresaLucroPresumido.getJTextFieldRazaoSocial().setText("");
		telaEmpresaLucroPresumido.getJTextFieldNomeFantasia().setText("");
		telaEmpresaLucroPresumido.getJTextFieldMunicipio().setText("");
		telaEmpresaLucroPresumido.getJTextFieldDataDeInicio().setText("");
		telaEmpresaLucroPresumido.getJTextFieldReceitaBrutaAnual().setText("");
		telaEmpresaLucroPresumido.getJTextFieldReceitaBrutaTrimestral().setText("");
		telaEmpresaLucroPresumido.getJTextFieldPercentualPresuncao().setText("");
		telaEmpresaLucroPresumido.getJTextFieldAliquotaIrpj().setText("");
		telaEmpresaLucroPresumido.getJTextFieldAliquotaCsll().setText("");
		telaEmpresaLucroPresumido.getJTextFieldBasePresumida().setText("");
		telaEmpresaLucroPresumido.getJTextFieldTotalTributos().setText("");
		telaEmpresaLucroPresumido.getJTextFieldIrpjDevido().setText("");
		telaEmpresaLucroPresumido.getJTextFieldCsllDevida().setText("");
		telaEmpresaLucroPresumido.getJTextFieldValorPis().setText("");
		telaEmpresaLucroPresumido.getJTextFieldValorCofins().setText("");
		telaEmpresaLucroPresumido.getjComboBoxEstado().setSelectedIndex(0);
		telaEmpresaLucroPresumido.getjComboBoxAtividadePrincipal().setSelectedIndex(0);
		telaEmpresaLucroPresumido.getjComboBoxAtividadeSecundaria().setSelectedIndex(0);
	}

	private void cadastrar() {
		try {
			String cnpj = telaEmpresaLucroPresumido.getJTextFieldCnpj().getText();
			String razaoSocial = telaEmpresaLucroPresumido.getJTextFieldRazaoSocial().getText();
			String nomeFantasia = telaEmpresaLucroPresumido.getJTextFieldNomeFantasia().getText();
			String municipio = telaEmpresaLucroPresumido.getJTextFieldMunicipio().getText();
			String estado = telaEmpresaLucroPresumido.getjComboBoxEstado().getSelectedItem().toString();
			String atividadePrincipal = telaEmpresaLucroPresumido.getjComboBoxAtividadePrincipal().getSelectedItem().toString();
			String atividadeSecundaria = telaEmpresaLucroPresumido.getjComboBoxAtividadeSecundaria().getSelectedItem().toString();
			BigDecimal receitaBrutaAnual = new BigDecimal(telaEmpresaLucroPresumido.getJTextFieldReceitaBrutaAnual().getText().trim().replace(",", "."));

			DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			LocalDate dataDeInicio = LocalDate.parse(telaEmpresaLucroPresumido.getJTextFieldDataDeInicio().getText().trim(), formato);

			EmpresaLucroPresumido calculo = new EmpresaLucroPresumido();
			BigDecimal receitaBrutaTrimestral = new BigDecimal(telaEmpresaLucroPresumido.getJTextFieldReceitaBrutaTrimestral().getText().trim().replace(",", "."));
			calculo.setReceitaBrutaTrimestral(receitaBrutaTrimestral);
			calculo.setPercentualDePresuncao(new BigDecimal(telaEmpresaLucroPresumido.getJTextFieldPercentualPresuncao().getText().trim().replace(",", ".").replace("%", "")));
			calculo.setAliquotaIRPJ(new BigDecimal(telaEmpresaLucroPresumido.getJTextFieldAliquotaIrpj().getText().trim().replace(",", ".").replace("%", "")).divide(new BigDecimal("100")));
			calculo.setAliquotaCSLL(new BigDecimal(telaEmpresaLucroPresumido.getJTextFieldAliquotaCsll().getText().trim().replace(",", ".").replace("%", "")).divide(new BigDecimal("100")));
			
			BigDecimal aliquotaIRPJ = calculo.getAliquotaIRPJ();
			BigDecimal PercentualDePresuncao = calculo.getPercentualDePresuncao();
			BigDecimal aliquotaCSLL = calculo.getAliquotaCSLL();

			BigDecimal basePresumida = calculo.calcularBasePresumida();
			BigDecimal irpj = calculo.calcularIRPJ();
			BigDecimal csll = calculo.calcularCSLL();
			BigDecimal pis = calculo.calcularValorPIS();
			BigDecimal cofins = calculo.calcularValorCOFINS();
			BigDecimal total = calculo.calcularTotalTributosTrimestrais();

			EmpresaLucroPresumido empresa = new EmpresaLucroPresumido(cnpj, razaoSocial, nomeFantasia, estado, municipio,
					atividadePrincipal, atividadeSecundaria, receitaBrutaAnual, receitaBrutaTrimestral,PercentualDePresuncao,
					aliquotaIRPJ, aliquotaCSLL, pis, cofins, dataDeInicio);

			telaEmpresaLucroPresumido.getJTextFieldBasePresumida().setText("R$ " + basePresumida.setScale(2, RoundingMode.HALF_UP).toString().replace(".", ","));
			telaEmpresaLucroPresumido.getJTextFieldIrpjDevido().setText("R$ " + irpj.setScale(2, RoundingMode.HALF_UP).toString().replace(".", ","));
			telaEmpresaLucroPresumido.getJTextFieldCsllDevida().setText("R$ " + csll.setScale(2, RoundingMode.HALF_UP).toString().replace(".", ","));
			telaEmpresaLucroPresumido.getJTextFieldValorPis().setText("R$ " + pis.setScale(2, RoundingMode.HALF_UP).toString().replace(".", ","));
			telaEmpresaLucroPresumido.getJTextFieldValorCofins().setText("R$ " + cofins.setScale(2, RoundingMode.HALF_UP).toString().replace(".", ","));
			telaEmpresaLucroPresumido.getJTextFieldTotalTributos().setText("R$ " + total.setScale(2, RoundingMode.HALF_UP).toString().replace(".", ","));

			empresaLucroPresumido.add(empresa);
			empresa.exibir();
			empresa.salvar();

			telaEmpresaLucroPresumido.getTextMensagem().setText("Cadastro da Empresa " + razaoSocial + "!");
		} catch (NumberFormatException e) { // erros relacionados a formatacao de numeros
			telaEmpresaLucroPresumido.getTextMensagem().setText("Digite valores numéricos válidos!");
		} catch (java.time.format.DateTimeParseException e) { // erros de formatacao de data
			telaEmpresaLucroPresumido.getTextMensagem().setText("Data inválida! Use dd/MM/yyyy.");
		} catch (IllegalArgumentException | IllegalStateException e) { // mensagens dos setters do Model
			telaEmpresaLucroPresumido.getTextMensagem().setText(e.getMessage());
		} catch (IOException e) {
			telaEmpresaLucroPresumido.getTextMensagem().setText(e.getMessage());
		} catch (Exception e) {
			telaEmpresaLucroPresumido.getTextMensagem().setText("Erro no cadastro: " + e.getMessage());
		}
	}

	private void sugerirPercentual() {
		try {
			EmpresaLucroPresumido empresa = new EmpresaLucroPresumido();
			empresa.setAtividadePrincipal(telaEmpresaLucroPresumido.getjComboBoxAtividadePrincipal().getSelectedItem().toString());
			empresa.setReceitaBrutaAnual(new BigDecimal(telaEmpresaLucroPresumido.getJTextFieldReceitaBrutaAnual().getText().trim().replace(",", ".")));
			BigDecimal percentual = empresa.sugerirPercentualPresuncao();
			telaEmpresaLucroPresumido.getJTextFieldPercentualPresuncao().setText(percentual.toString().replace(".", ","));
			telaEmpresaLucroPresumido.getTextMensagem().setText("Percentual sugerido com sucesso!");
		} catch (NumberFormatException e) {
			telaEmpresaLucroPresumido.getTextMensagem().setText("Digite valores numéricos válidos!");
		} catch (IllegalArgumentException | IllegalStateException e) {
			telaEmpresaLucroPresumido.getTextMensagem().setText(e.getMessage());
		} catch (Exception e) {
			telaEmpresaLucroPresumido.getTextMensagem().setText("Erro ao sugerir percentual: " + e.getMessage());
		}
	}

	private void calcularBasePresumida() {
		try {
			EmpresaLucroPresumido empresa = new EmpresaLucroPresumido();
			empresa.setReceitaBrutaTrimestral(new BigDecimal(telaEmpresaLucroPresumido.getJTextFieldReceitaBrutaTrimestral().getText().trim().replace(",", ".")));
			empresa.setPercentualDePresuncao(new BigDecimal(telaEmpresaLucroPresumido.getJTextFieldPercentualPresuncao().getText().trim().replace(",", ".").replace("%", "")));
			BigDecimal basePresumida = empresa.calcularBasePresumida();
			telaEmpresaLucroPresumido.getJTextFieldBasePresumida().setText("R$ " + basePresumida.setScale(2, RoundingMode.HALF_UP).toString().replace(".", ","));
			telaEmpresaLucroPresumido.getTextMensagem().setText("Base Presumida calculada com sucesso!");
		} catch (NumberFormatException e) {
			telaEmpresaLucroPresumido.getTextMensagem().setText("Digite valores numéricos válidos!");
		} catch (IllegalArgumentException | IllegalStateException e) {
			telaEmpresaLucroPresumido.getTextMensagem().setText(e.getMessage());
		} catch (Exception e) {
			telaEmpresaLucroPresumido.getTextMensagem().setText("Erro ao calcular Base Presumida: " + e.getMessage());
		}
	}

	private void calcularIrpj() {
		try {
			EmpresaLucroPresumido empresa = new EmpresaLucroPresumido();
			empresa.setReceitaBrutaTrimestral(new BigDecimal(telaEmpresaLucroPresumido.getJTextFieldReceitaBrutaTrimestral().getText().trim().replace(",", ".")));
			empresa.setPercentualDePresuncao(new BigDecimal(telaEmpresaLucroPresumido.getJTextFieldPercentualPresuncao().getText().trim().replace(",", ".").replace("%", "")));
			empresa.setAliquotaIRPJ(new BigDecimal(telaEmpresaLucroPresumido.getJTextFieldAliquotaIrpj().getText().trim().replace(",", ".").replace("%", "")).divide(new BigDecimal("100")));
			BigDecimal irpj = empresa.calcularIRPJ();
			telaEmpresaLucroPresumido.getJTextFieldIrpjDevido().setText("R$ " + irpj.setScale(2, RoundingMode.HALF_UP).toString().replace(".", ","));
			telaEmpresaLucroPresumido.getTextMensagem().setText("IRPJ calculado com sucesso!");
		} catch (NumberFormatException e) {
			telaEmpresaLucroPresumido.getTextMensagem().setText("Digite valores numéricos válidos!");
		} catch (IllegalArgumentException | IllegalStateException e) {
			telaEmpresaLucroPresumido.getTextMensagem().setText(e.getMessage());
		} catch (Exception e) {
			telaEmpresaLucroPresumido.getTextMensagem().setText("Erro ao calcular IRPJ: " + e.getMessage());
		}
	}

	private void calcularCsll() {
		try {
			EmpresaLucroPresumido empresa = new EmpresaLucroPresumido();
			empresa.setReceitaBrutaTrimestral(new BigDecimal(telaEmpresaLucroPresumido.getJTextFieldReceitaBrutaTrimestral().getText().trim().replace(",", ".")));
			empresa.setPercentualDePresuncao(new BigDecimal(telaEmpresaLucroPresumido.getJTextFieldPercentualPresuncao().getText().trim().replace(",", ".").replace("%", "")));
			empresa.setAliquotaCSLL(new BigDecimal(telaEmpresaLucroPresumido.getJTextFieldAliquotaCsll().getText().trim().replace(",", ".").replace("%", "")).divide(new BigDecimal("100")));
			BigDecimal csll = empresa.calcularCSLL();
			telaEmpresaLucroPresumido.getJTextFieldCsllDevida().setText("R$ " + csll.setScale(2, RoundingMode.HALF_UP).toString().replace(".", ","));
			telaEmpresaLucroPresumido.getTextMensagem().setText("CSLL calculada com sucesso!");
		} catch (NumberFormatException e) {
			telaEmpresaLucroPresumido.getTextMensagem().setText("Digite valores numéricos válidos!");
		} catch (IllegalArgumentException | IllegalStateException e) {
			telaEmpresaLucroPresumido.getTextMensagem().setText(e.getMessage());
		} catch (Exception e) {
			telaEmpresaLucroPresumido.getTextMensagem().setText("Erro ao calcular CSLL: " + e.getMessage());
		}
	}

	private void calcularPis() {
		try {
			EmpresaLucroPresumido empresa = new EmpresaLucroPresumido();
			empresa.setReceitaBrutaTrimestral(new BigDecimal(telaEmpresaLucroPresumido.getJTextFieldReceitaBrutaTrimestral().getText().trim().replace(",", ".")));
			BigDecimal pis = empresa.calcularValorPIS();
			telaEmpresaLucroPresumido.getJTextFieldValorPis().setText("R$ " + pis.setScale(2, RoundingMode.HALF_UP).toString().replace(".", ","));
			telaEmpresaLucroPresumido.getTextMensagem().setText("PIS calculado com sucesso!");
		} catch (NumberFormatException e) {
			telaEmpresaLucroPresumido.getTextMensagem().setText("Digite valores numéricos válidos!");
		} catch (IllegalArgumentException | IllegalStateException e) {
			telaEmpresaLucroPresumido.getTextMensagem().setText(e.getMessage());
		} catch (Exception e) {
			telaEmpresaLucroPresumido.getTextMensagem().setText("Erro ao calcular PIS: " + e.getMessage());
		}
	}

	private void calcularCofins() {
		try {
			EmpresaLucroPresumido empresa = new EmpresaLucroPresumido();
			empresa.setReceitaBrutaTrimestral(new BigDecimal(telaEmpresaLucroPresumido.getJTextFieldReceitaBrutaTrimestral().getText().trim().replace(",", ".")));
			BigDecimal cofins = empresa.calcularValorCOFINS();
			telaEmpresaLucroPresumido.getJTextFieldValorCofins().setText("R$ " + cofins.setScale(2, RoundingMode.HALF_UP).toString().replace(".", ","));
			telaEmpresaLucroPresumido.getTextMensagem().setText("COFINS calculado com sucesso!");
		} catch (NumberFormatException e) {
			telaEmpresaLucroPresumido.getTextMensagem().setText("Digite valores numéricos válidos!");
		} catch (IllegalArgumentException | IllegalStateException e) {
			telaEmpresaLucroPresumido.getTextMensagem().setText(e.getMessage());
		} catch (Exception e) {
			telaEmpresaLucroPresumido.getTextMensagem().setText("Erro ao calcular COFINS: " + e.getMessage());
		}
	}

	private void calcularTotal() {
		try {
			EmpresaLucroPresumido empresa = new EmpresaLucroPresumido();
			empresa.setReceitaBrutaTrimestral(new BigDecimal(telaEmpresaLucroPresumido.getJTextFieldReceitaBrutaTrimestral().getText().trim().replace(",", ".")));
			empresa.setPercentualDePresuncao(new BigDecimal(telaEmpresaLucroPresumido.getJTextFieldPercentualPresuncao().getText().trim().replace(",", ".").replace("%", "")));
			empresa.setAliquotaIRPJ(new BigDecimal(telaEmpresaLucroPresumido.getJTextFieldAliquotaIrpj().getText().trim().replace(",", ".").replace("%", "")).divide(new BigDecimal("100")));
			empresa.setAliquotaCSLL(new BigDecimal(telaEmpresaLucroPresumido.getJTextFieldAliquotaCsll().getText().trim().replace(",", ".").replace("%", "")).divide(new BigDecimal("100")));
			BigDecimal total = empresa.calcularTotalTributosTrimestrais();
			telaEmpresaLucroPresumido.getJTextFieldBasePresumida().setText("R$ " + empresa.calcularBasePresumida().setScale(2, RoundingMode.HALF_UP).toString().replace(".", ","));
			telaEmpresaLucroPresumido.getJTextFieldIrpjDevido().setText("R$ " + empresa.calcularIRPJ().setScale(2, RoundingMode.HALF_UP).toString().replace(".", ","));
			telaEmpresaLucroPresumido.getJTextFieldCsllDevida().setText("R$ " + empresa.calcularCSLL().setScale(2, RoundingMode.HALF_UP).toString().replace(".", ","));
			telaEmpresaLucroPresumido.getJTextFieldValorPis().setText("R$ " + empresa.calcularValorPIS().setScale(2, RoundingMode.HALF_UP).toString().replace(".", ","));
			telaEmpresaLucroPresumido.getJTextFieldValorCofins().setText("R$ " + empresa.calcularValorCOFINS().setScale(2, RoundingMode.HALF_UP).toString().replace(".", ","));
			telaEmpresaLucroPresumido.getJTextFieldTotalTributos().setText("R$ " + total.setScale(2, RoundingMode.HALF_UP).toString().replace(".", ","));
			telaEmpresaLucroPresumido.getTextMensagem().setText("Total de tributos calculado com sucesso!");
		} catch (NumberFormatException e) {
			telaEmpresaLucroPresumido.getTextMensagem().setText("Digite valores numéricos válidos!");
		} catch (IllegalArgumentException | IllegalStateException e) {
			telaEmpresaLucroPresumido.getTextMensagem().setText(e.getMessage());
		} catch (Exception e) {
			telaEmpresaLucroPresumido.getTextMensagem().setText("Erro ao calcular total: " + e.getMessage());
		}
	}

}