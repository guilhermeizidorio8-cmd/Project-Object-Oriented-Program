package Control;

import View.TelaSimplesNacional;
import Model.EmpresaSimplesNacional;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


public class ControlTelaEmpresaSimplesNacional implements ActionListener{

	TelaSimplesNacional telaSimplesNacional;
	
	public static void main(String[]arg) {
		new ControlTelaEmpresaSimplesNacional();
	}
	
	public ControlTelaEmpresaSimplesNacional() {
		telaSimplesNacional = new TelaSimplesNacional();
		addEvents();
	}
	
	public void addEvents() {
		telaSimplesNacional.getButtonCadastro().addActionListener(this);
		telaSimplesNacional.getButtonLimpar().addActionListener(this);
		telaSimplesNacional.getButtonCalcularAliquotaEfetiva().addActionListener(this);
		telaSimplesNacional.getButtonCalcularTributoMensal().addActionListener(this);
		telaSimplesNacional.getButtonVer().addActionListener(this);
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == telaSimplesNacional.getButtonCadastro()) {
			cadastrar();
		} else if (e.getSource() == telaSimplesNacional.getButtonLimpar()) {
			limpar();
		} else if (e.getSource() == telaSimplesNacional.getButtonCalcularAliquotaEfetiva()) {
			calcularAliquota();
		} else if (e.getSource() == telaSimplesNacional.getButtonCalcularTributoMensal()) {
			calcularTributo();
		} else if (e.getSource() == telaSimplesNacional.getButtonVer()) {
			try {
				BigDecimal faturamentoAnual = new BigDecimal(telaSimplesNacional.getJTextFieldFaturamentoAnual().getText().trim().replace(",", "."));
				verificarLimite(faturamentoAnual);
				
			} catch (NumberFormatException E) {	// erros relacionado a formatacao de números
				telaSimplesNacional.getTextMensagem().setText("Digite valores numéricos válidos!"); 
		    }catch(Exception E) {
		    	telaSimplesNacional.getTextMensagem().setText("Erro no cadastro: " + E.getMessage());
			}
		}
	}
	
	// Limpa todos os campos
	private void limpar() {
		telaSimplesNacional.getJTextFieldCnpj().setText("");
		telaSimplesNacional.getJTextFieldRazaoSocial().setText("");
		telaSimplesNacional.getJTextFieldNomeFantasia().setText("");
		telaSimplesNacional.getJTextFieldMunicipio().setText("");
		telaSimplesNacional.getJTextFieldFaturamentoAnual().setText("");
		telaSimplesNacional.getJTextFieldFaturamentoMensal().setText("");
		telaSimplesNacional.getJTextFieldDataDeAbertura().setText("");
		telaSimplesNacional.getJTextFieldNumeroDeFuncionarios().setText("");
		telaSimplesNacional.getJTextFieldAliquotaEfetiva().setText("");
		telaSimplesNacional.getJTextFieldTributoMensal().setText("");
		telaSimplesNacional.getjComboBoxEstado().setSelectedIndex(0);
		telaSimplesNacional.getjComboBoxAtividadePrincipal().setSelectedIndex(0);
	}


	private void cadastrar() {
		try {
			String cnpj = telaSimplesNacional.getJTextFieldCnpj().getText();
			String razaoSocial = telaSimplesNacional.getJTextFieldRazaoSocial().getText();
			String nomeFantasia = telaSimplesNacional.getJTextFieldNomeFantasia().getText();
			String estado = telaSimplesNacional.getjComboBoxEstado().getSelectedItem().toString();
			String municipio = telaSimplesNacional.getJTextFieldMunicipio().getText();
			String atividadePrincipal = telaSimplesNacional.getjComboBoxAtividadePrincipal().getSelectedItem().toString();
			BigDecimal faturamentoAnual = new BigDecimal(telaSimplesNacional.getJTextFieldFaturamentoAnual().getText().replace(",", ".").replace("R$","").trim());
			if(!verificarLimite(faturamentoAnual)) return;

			BigDecimal faturamentoMensal = new BigDecimal(telaSimplesNacional.getJTextFieldFaturamentoMensal().getText().replace(",", ".").replace("R$","").trim());
			if(faturamentoMensal.compareTo(EmpresaSimplesNacional.LIMITES[5].divide(new BigDecimal("12"),2, RoundingMode.HALF_UP)) > 0){
				telaSimplesNacional.getTextMensagem().setText("O faturamento Mensal fora do limite!");
				return;
			} else if(faturamentoMensal.compareTo(BigDecimal.ZERO) < 0){ 
				telaSimplesNacional.getTextMensagem().setText("O faturamento Mensal não pode ser negativo");
				return;
			}
			DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			LocalDate datadeAbertura = LocalDate.parse(telaSimplesNacional.getJTextFieldDataDeAbertura().getText().trim(), formato);
			int numeroFuncionario = Integer.parseInt(telaSimplesNacional.getJTextFieldNumeroDeFuncionarios().getText());
			if (!calcularTributo()) {
				return;
			}
			BigDecimal aliquitaEfetiva = new BigDecimal(telaSimplesNacional.getJTextFieldAliquotaEfetiva().getText().replace(",", ".").replace("%", "").trim());
			BigDecimal tributoMensal = new BigDecimal(telaSimplesNacional.getJTextFieldTributoMensal().getText().replace(",", ".").replace("R$","").trim());
			
			EmpresaSimplesNacional empresa = new EmpresaSimplesNacional(cnpj, razaoSocial, nomeFantasia, estado, municipio, atividadePrincipal,
					faturamentoAnual, faturamentoMensal, aliquitaEfetiva, tributoMensal, datadeAbertura, numeroFuncionario);
			
			empresa.exibir();
			empresa.salvar();
			
			telaSimplesNacional.getTextMensagem().setText("Cadastro da Empresa " + razaoSocial + "!");
		} catch (NumberFormatException e) {// erros relacionado a formatacao de números
	        telaSimplesNacional.getTextMensagem().setText("Digite valores numéricos válidos! " + e); 
	    } catch (java.time.format.DateTimeParseException e) {  // erros de formatacao de data
	        telaSimplesNacional.getTextMensagem().setText("Data inválida! Use dd/MM/yyyy.");
	    } catch (IllegalArgumentException | IllegalStateException e) {// mensagens dos setters do Model 
	        telaSimplesNacional.getTextMensagem().setText(e.getMessage());
	    } catch (IOException e) {
	    	telaSimplesNacional.getTextMensagem().setText(e.getMessage());
		} catch (Exception e){
			telaSimplesNacional.getTextMensagem().setText("Erro no cadastro: " + e.getMessage());
		}
		
	}

	private EmpresaSimplesNacional montarEmpresaParaCalculo(boolean exigirFaturamentoMensal) {
		EmpresaSimplesNacional empresa = new EmpresaSimplesNacional();

		String atividadePrincipal = telaSimplesNacional.getjComboBoxAtividadePrincipal().getSelectedItem().toString();

		empresa.setAtividadePrincipal(atividadePrincipal);

		BigDecimal fatuAnual = new BigDecimal(telaSimplesNacional.getJTextFieldFaturamentoAnual().getText().replace("R$", "").replace(",", ".").trim());
		if (fatuAnual == null || fatuAnual.compareTo(BigDecimal.ZERO) <= 0) {
			throw new IllegalArgumentException("Preencha o Faturamento Anual!");
		}
		empresa.setFaturamentoAnual(fatuAnual);

		if (exigirFaturamentoMensal) {
			BigDecimal fatuMensal =  new BigDecimal(telaSimplesNacional.getJTextFieldFaturamentoMensal().getText().replace(",", ".").replace("R$", "").trim());
			if (fatuMensal == null || fatuMensal.compareTo(BigDecimal.ZERO) <= 0) {
				throw new IllegalArgumentException("Preencha o Faturamento Mensal!");
			}
			empresa.setFaturamentoMensal(fatuMensal);
		}

		return empresa;
	}

	private void calcularAliquota() {
		try {
			EmpresaSimplesNacional empresa = montarEmpresaParaCalculo(false);
			BigDecimal aliquota = empresa.calcularAliquotaEfetiva();

			// Converte de decimal (ex: 0.067280) para percentual legível (6.73%)
			BigDecimal percentual = aliquota.multiply(new BigDecimal("100")).setScale(2, RoundingMode.HALF_UP);
			telaSimplesNacional.getJTextFieldAliquotaEfetiva().setText(percentual.toString().replace(".", ",") + "%");
			telaSimplesNacional.getTextMensagem().setText("Alíquota efetiva calculada com sucesso!");

		} catch (NumberFormatException e) {
			telaSimplesNacional.getTextMensagem().setText("Digite valores numéricos válidos para o faturamento!");
		} catch (IllegalArgumentException | IllegalStateException e) {
			telaSimplesNacional.getTextMensagem().setText(e.getMessage());
		} catch (Exception e) {
			telaSimplesNacional.getTextMensagem().setText("Erro ao calcular alíquota: " + e.getMessage());
		}
	}

	private boolean calcularTributo() {
		try {
			EmpresaSimplesNacional empresa = montarEmpresaParaCalculo(true);
			BigDecimal aliquota = empresa.calcularAliquotaEfetiva();
			BigDecimal tributo = empresa.calcularTributoMensal();

			// Atualiza também o campo da alíquota caso o usuário clique direto em Calcular Tributo
			BigDecimal percentual = aliquota.multiply(new BigDecimal("100")).setScale(2, RoundingMode.HALF_UP);
			telaSimplesNacional.getJTextFieldAliquotaEfetiva().setText(percentual.toString().replace(".", ",") + "%");
			telaSimplesNacional.getJTextFieldTributoMensal().setText("R$ " + tributo.toString().replace(".", ","));
			return true;
		} catch (NumberFormatException e) {
			telaSimplesNacional.getTextMensagem().setText("Digite valores numéricos válidos nos faturamentos!");
		} catch (IllegalArgumentException | IllegalStateException e) {
			telaSimplesNacional.getTextMensagem().setText(e.getMessage());
		} catch (Exception e) {
			telaSimplesNacional.getTextMensagem().setText("Erro ao calcular tributo: " + e.getMessage());
		}
		return false;
	}


	private boolean verificarLimite(BigDecimal faturamentoAnual) {
		try {
			if(faturamentoAnual.compareTo(EmpresaSimplesNacional.LIMITES[5]) <= 0 && faturamentoAnual.compareTo(BigDecimal.ZERO) >= 0) {
				telaSimplesNacional.getTextMensagem().setText("Faturamento Anual dentro do Limite!");
				return true;
			} else if(faturamentoAnual.compareTo(BigDecimal.ZERO) < 0){
				telaSimplesNacional.getTextMensagem().setText("Seu faturamento anual está abaixo de zero!");
			}else {
				telaSimplesNacional.getTextMensagem().setText("Faturamento Anual acima do Limite!");
				return false;
			}
		} catch (NumberFormatException e) {// erros relacionado a formatacao de números
			telaSimplesNacional.getTextMensagem().setText("Digite valores numéricos válidos!"); 
	    } catch (Exception e){
	    	telaSimplesNacional.getTextMensagem().setText("Erro ao verificar: " + e.getMessage());
		}
		return false;
	}

}
