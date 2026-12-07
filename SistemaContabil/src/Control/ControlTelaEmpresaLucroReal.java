package Control;

import View.TelaEmpresaLucroReal;
import Model.EmpresaLucroReal;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class ControlTelaEmpresaLucroReal implements ActionListener {

	private ArrayList<EmpresaLucroReal> empresaLucroReal = new ArrayList<>();
	TelaEmpresaLucroReal telaEmpresaLucroReal;

	public static void main(String[] arg) {
		new ControlTelaEmpresaLucroReal();
	}

	public ControlTelaEmpresaLucroReal() {
		telaEmpresaLucroReal = new TelaEmpresaLucroReal();
		addEventos();
	}

	public void addEventos() {
		telaEmpresaLucroReal.getButtonCadastro().addActionListener(this);
		telaEmpresaLucroReal.getButtonLimpar().addActionListener(this);
		telaEmpresaLucroReal.getButtonCalcularLucroReal().addActionListener(this);
		telaEmpresaLucroReal.getButtonCalcularIrpj().addActionListener(this);
		telaEmpresaLucroReal.getButtonCalcularCsll().addActionListener(this);
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == telaEmpresaLucroReal.getButtonCadastro()) {
			cadastrar();
		} else if (e.getSource() == telaEmpresaLucroReal.getButtonLimpar()) {
			limpar();
		} else if (e.getSource() == telaEmpresaLucroReal.getButtonCalcularLucroReal()) {
			calcularLucroReal();
		} else if (e.getSource() == telaEmpresaLucroReal.getButtonCalcularIrpj()) {
			calcularIrpj();
		} else if (e.getSource() == telaEmpresaLucroReal.getButtonCalcularCsll()) {
			calcularCsll();
		}
	}

	// Limpa todos os campos
	private void limpar() {
		telaEmpresaLucroReal.getJTextFieldCnpj().setText("");
		telaEmpresaLucroReal.getJTextFieldRazaoSocial().setText("");
		telaEmpresaLucroReal.getJTextFieldNomeFantasia().setText("");
		telaEmpresaLucroReal.getJTextFieldMunicipio().setText("");
		telaEmpresaLucroReal.getJTextFieldDataDeInicio().setText("");
		telaEmpresaLucroReal.getJTextFieldReceitaBrutaAnual().setText("");
		telaEmpresaLucroReal.getJTextFieldDespesasDedutiveis().setText("");
		telaEmpresaLucroReal.getJTextFieldLucroContabil().setText("");
		telaEmpresaLucroReal.getJTextFieldPrejuizoFiscal().setText("");
		telaEmpresaLucroReal.getJTextFieldAliquotaIrpj().setText("");
		telaEmpresaLucroReal.getJTextFieldAliquotaCsll().setText("");
		telaEmpresaLucroReal.getJTextFieldLucroAjustado().setText("");
		telaEmpresaLucroReal.getJTextFieldLucroReal().setText("");
		telaEmpresaLucroReal.getJTextFieldIrpjDevido().setText("");
		telaEmpresaLucroReal.getJTextFieldCsllDevida().setText("");
		telaEmpresaLucroReal.getjComboBoxEstado().setSelectedIndex(0);
		telaEmpresaLucroReal.getjComboBoxAtividadePrincipal().setSelectedIndex(0);
		telaEmpresaLucroReal.getjComboBoxAtividadeSecundaria().setSelectedIndex(0);
	}

	private void cadastrar() {
		try {
			String cnpj = telaEmpresaLucroReal.getJTextFieldCnpj().getText();
			String razaoSocial = telaEmpresaLucroReal.getJTextFieldRazaoSocial().getText();
			String nomeFantasia = telaEmpresaLucroReal.getJTextFieldNomeFantasia().getText();
			String estado = telaEmpresaLucroReal.getjComboBoxEstado().getSelectedItem().toString();
			String municipio = telaEmpresaLucroReal.getJTextFieldMunicipio().getText();
			String atividadePrincipal = telaEmpresaLucroReal.getjComboBoxAtividadePrincipal().getSelectedItem().toString();
			String atividadeSecundaria = telaEmpresaLucroReal.getjComboBoxAtividadeSecundaria().getSelectedItem().toString();

			BigDecimal receitaBrutaAnual = new BigDecimal(telaEmpresaLucroReal.getJTextFieldReceitaBrutaAnual().getText().trim().replace(",", "."));

			DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			LocalDate dataDeInicio = LocalDate.parse(telaEmpresaLucroReal.getJTextFieldDataDeInicio().getText().trim(), formato);

			EmpresaLucroReal calculo = montarEmpresaParaCalculo();
			calculo.setAliquotaIRPJ(new BigDecimal(telaEmpresaLucroReal.getJTextFieldAliquotaIrpj().getText().trim().replace(",", ".").replace("%", "")).divide(new BigDecimal("100")));
			calculo.setAliquotaCSLL(new BigDecimal(telaEmpresaLucroReal.getJTextFieldAliquotaCsll().getText().trim().replace(",", ".").replace("%", "")).divide(new BigDecimal("100")));

			BigDecimal despesasDedutiveis = calculo.getDespesasDedutiveis();
			BigDecimal aliquotaIRPJ = calculo.getAliquotaIRPJ();
			BigDecimal aliquotaCSLL = calculo.getAliquotaCSLL();
			BigDecimal lucroContabil = calculo.getLucroContabil();
			BigDecimal PrejuizoFiscal = calculo.getPrejuizoFiscal();
			// O calculo do Lucro Real tambem preenche o Lucro Ajustado
			BigDecimal lucroReal = calculo.calcularLucroReal();
			BigDecimal lucroAjustado = calculo.getLucroAjustado();
			BigDecimal irpj = calculo.calcularIRPJ();
			BigDecimal csll = calculo.calcularCSLL();

			EmpresaLucroReal empresa = new EmpresaLucroReal(cnpj, razaoSocial, nomeFantasia, estado, municipio,
					atividadePrincipal, atividadeSecundaria, receitaBrutaAnual, despesasDedutiveis,
					aliquotaIRPJ, aliquotaCSLL, lucroContabil, lucroAjustado, PrejuizoFiscal, dataDeInicio);

			telaEmpresaLucroReal.getJTextFieldLucroAjustado().setText("R$ " + calculo.getLucroAjustado().setScale(2, RoundingMode.HALF_UP).toString().replace(".", ","));
			telaEmpresaLucroReal.getJTextFieldLucroReal().setText("R$ " + lucroReal.setScale(2, RoundingMode.HALF_UP).toString().replace(".", ","));
			telaEmpresaLucroReal.getJTextFieldIrpjDevido().setText("R$ " + irpj.setScale(2, RoundingMode.HALF_UP).toString().replace(".", ","));
			telaEmpresaLucroReal.getJTextFieldCsllDevida().setText("R$ " + csll.setScale(2, RoundingMode.HALF_UP).toString().replace(".", ","));

			empresaLucroReal.add(empresa);
			empresa.exibir();
			empresa.salvar();

			telaEmpresaLucroReal.getTextMensagem().setText("Cadastro da Empresa " + razaoSocial + "!");
		} catch (NumberFormatException e) { // erros relacionados a formatacao de numeros
			telaEmpresaLucroReal.getTextMensagem().setText("Digite valores numéricos válidos!");
		} catch (java.time.format.DateTimeParseException e) { // erros de formatacao de data
			telaEmpresaLucroReal.getTextMensagem().setText("Data inválida! Use dd/MM/yyyy.");
		} catch (IllegalArgumentException | IllegalStateException e) { // mensagens dos setters do Model
			telaEmpresaLucroReal.getTextMensagem().setText(e.getMessage());
		} catch (Exception e) {
			telaEmpresaLucroReal.getTextMensagem().setText("Erro no cadastro: " + e.getMessage());
		}
	}

	// Dados usados por todos os calculos
	private EmpresaLucroReal montarEmpresaParaCalculo() {
		EmpresaLucroReal empresa = new EmpresaLucroReal();
		empresa.setLucroContabil(new BigDecimal(telaEmpresaLucroReal.getJTextFieldLucroContabil().getText().trim().replace(",", ".")));
		empresa.setDespesasDedutiveis(new BigDecimal(telaEmpresaLucroReal.getJTextFieldDespesasDedutiveis().getText().trim().replace(",", ".")));
		empresa.setPrejuizoFiscal(new BigDecimal(telaEmpresaLucroReal.getJTextFieldPrejuizoFiscal().getText().trim().replace(",", ".")));
		return empresa;
	}

	private void calcularLucroReal() {
		try {
			EmpresaLucroReal empresa = montarEmpresaParaCalculo();
			BigDecimal lucroReal = empresa.calcularLucroReal();
			telaEmpresaLucroReal.getJTextFieldLucroAjustado().setText("R$ " + empresa.getLucroAjustado().setScale(2, RoundingMode.HALF_UP).toString().replace(".", ","));
			telaEmpresaLucroReal.getJTextFieldLucroReal().setText("R$ " + lucroReal.setScale(2, RoundingMode.HALF_UP).toString().replace(".", ","));
			telaEmpresaLucroReal.getTextMensagem().setText("Lucro Real calculado com sucesso!");
		} catch (NumberFormatException e) {
			telaEmpresaLucroReal.getTextMensagem().setText("Digite valores numéricos válidos!");
		} catch (IllegalArgumentException | IllegalStateException e) {
			telaEmpresaLucroReal.getTextMensagem().setText(e.getMessage());
		} catch (Exception e) {
			telaEmpresaLucroReal.getTextMensagem().setText("Erro ao calcular Lucro Real: " + e.getMessage());
		}
	}

	private void calcularIrpj() {
		try {
			EmpresaLucroReal empresa = montarEmpresaParaCalculo();
			empresa.setAliquotaIRPJ(new BigDecimal(telaEmpresaLucroReal.getJTextFieldAliquotaIrpj().getText().trim().replace(",", ".").replace("%", "")).divide(new BigDecimal("100")));
			BigDecimal irpj = empresa.calcularIRPJ();
			telaEmpresaLucroReal.getJTextFieldIrpjDevido().setText("R$ " + irpj.setScale(2, RoundingMode.HALF_UP).toString().replace(".", ","));
			telaEmpresaLucroReal.getTextMensagem().setText("IRPJ calculado com sucesso!");
		} catch (NumberFormatException e) {
			telaEmpresaLucroReal.getTextMensagem().setText("Digite valores numéricos válidos!");
		} catch (IllegalArgumentException | IllegalStateException e) {
			telaEmpresaLucroReal.getTextMensagem().setText(e.getMessage());
		} catch (Exception e) {
			telaEmpresaLucroReal.getTextMensagem().setText("Erro ao calcular IRPJ: " + e.getMessage());
		}
	}

	private void calcularCsll() {
		try {
			EmpresaLucroReal empresa = montarEmpresaParaCalculo();
			empresa.setAliquotaCSLL(new BigDecimal(telaEmpresaLucroReal.getJTextFieldAliquotaCsll().getText().trim().replace(",", ".").replace("%", "")).divide(new BigDecimal("100")));
			BigDecimal csll = empresa.calcularCSLL();
			telaEmpresaLucroReal.getJTextFieldCsllDevida().setText("R$ " + csll.setScale(2, RoundingMode.HALF_UP).toString().replace(".", ","));
			telaEmpresaLucroReal.getTextMensagem().setText("CSLL calculada com sucesso!");
		} catch (NumberFormatException e) {
			telaEmpresaLucroReal.getTextMensagem().setText("Digite valores numéricos válidos!");
		} catch (IllegalArgumentException | IllegalStateException e) {
			telaEmpresaLucroReal.getTextMensagem().setText(e.getMessage());
		} catch (Exception e) {
			telaEmpresaLucroReal.getTextMensagem().setText("Erro ao calcular CSLL: " + e.getMessage());
		}
	}

}