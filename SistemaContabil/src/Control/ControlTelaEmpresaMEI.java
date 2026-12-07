package Control;

import View.TelaEmpresaMEI;
import Model.EmpresaMEI;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.io.IOException;

public class ControlTelaEmpresaMEI implements ActionListener {

	TelaEmpresaMEI telaEmpresaMei;
	
	public static void main (String[]arg) {
		new ControlTelaEmpresaMEI();
	}
	
	public ControlTelaEmpresaMEI() {
		telaEmpresaMei = new TelaEmpresaMEI();
		addEventos();
	}
	
	public void addEventos() {
		telaEmpresaMei.getButtonCadastro().addActionListener(this);
		telaEmpresaMei.getButtonLimpar().addActionListener(this);
		telaEmpresaMei.getButtonCalcularDas().addActionListener(this);
		telaEmpresaMei.getButtonVer().addActionListener(this);
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == telaEmpresaMei.getButtonCadastro()) {
			cadastrar();
		} else if (e.getSource() == telaEmpresaMei.getButtonLimpar()) {
			limpar();
		} else if (e.getSource() == telaEmpresaMei.getButtonCalcularDas()) {
			calcularDas();
		} else if (e.getSource() == telaEmpresaMei.getButtonVer()) {
			try {
				BigDecimal faturamentoAnual = new BigDecimal(telaEmpresaMei.getJTextFieldFaturamentoAnual().getText().trim().replace(",", "."));
				verificarLimite(faturamentoAnual);

			} catch (NumberFormatException E) {	// erros relacionado a formatacao de números
		        telaEmpresaMei.getTextMensagem().setText("Digite valores numéricos válidos!"); 
		    }catch(Exception E) {
				telaEmpresaMei.getTextMensagem().setText("Erro no cadastro: " + E.getMessage());
			}
		}
		
	}

	private void cadastrar() {
		try {
			String cnpj = telaEmpresaMei.getJTextFieldCnpj().getText();
			String razaoSocial = telaEmpresaMei.getJTextFieldRazaoSocial().getText();
			String nomeFantasia = telaEmpresaMei.getJTextFieldNomeFantasia().getText();
			String estado = telaEmpresaMei.getjComboBoxEstado().getSelectedItem().toString(); // Captura o item selecionado no Combo box e Tranforma ele em String
			String municipio = telaEmpresaMei.getJTextFieldMunicipio().getText();
			String ocupacaoPrincipal = telaEmpresaMei.getjComboBoxOcupacaoPrincipal().getSelectedItem().toString();
			String ocupacaoSecundaria = telaEmpresaMei.getjComboBoxOcupacaoSecundaria().getSelectedItem().toString();
			if (ocupacaoSecundaria.equals("Nenhuma")) {
	            ocupacaoSecundaria = "";
	        }
			// Aqui ele vai armazenar como BigDecimal a String do texto
			BigDecimal faturamentoAnual = new BigDecimal(telaEmpresaMei.getJTextFieldFaturamentoAnual().getText().replace(",", ".").replace("R$", "").trim());
			if(!verificarLimite(faturamentoAnual)) return;
			BigDecimal faturamentoMensal = new BigDecimal(telaEmpresaMei.getJTextFieldFaturamentoMensal().getText().replace(",", ".").replace("R$", "").trim());
			if(faturamentoMensal.compareTo(EmpresaMEI.LIMITEFATURAMENTO.divide(new BigDecimal("12"),2, RoundingMode.HALF_UP)) > 0){
				telaEmpresaMei.getTextMensagem().setText("O faturamento Mensal fora do limite!");
				return;
			} else if(faturamentoMensal.compareTo(BigDecimal.ZERO) < 0){ 
				telaEmpresaMei.getTextMensagem().setText("O faturamento Mensal não pode ser negativo");
				return;
			}
			if(!calcularDas()) {
				return;
			}
			BigDecimal valorMensalDAS = new BigDecimal(telaEmpresaMei.getJTextFieldValorMensalDas().getText().replace(",", ".").replace("R$", "").trim());
			DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			LocalDate datadeAbertura = LocalDate.parse(telaEmpresaMei.getJTextFieldDataDeAbertura().getText().trim(), formato);
			boolean temFuncionario = telaEmpresaMei.getjCheckBoxFuncionario().isSelected();
			String existeEmpregado;
			if (temFuncionario) {
			    existeEmpregado = "Sim";
			} else {
			    existeEmpregado = "Não";
			}
			
			EmpresaMEI empresa = new EmpresaMEI(cnpj, razaoSocial, nomeFantasia, estado, municipio, ocupacaoPrincipal,
					ocupacaoSecundaria, faturamentoAnual, faturamentoMensal, valorMensalDAS, datadeAbertura, existeEmpregado);
			
			empresa.exibir();
			empresa.salvar();
			
			telaEmpresaMei.getTextMensagem().setText("Empresa cadastrada " + razaoSocial + "!");
			limpar();
		} catch (NumberFormatException e) {// erros relacionado a formatacao de números
	        telaEmpresaMei.getTextMensagem().setText("Digite valores numéricos válidos!"); 
	    } catch (java.time.format.DateTimeParseException e) {  // erros de formatacao de data
	        telaEmpresaMei.getTextMensagem().setText("Data inválida! Use dd/MM/yyyy.");
	    } catch (IllegalArgumentException e) {// mensagens dos setters do Model 
	        telaEmpresaMei.getTextMensagem().setText(e.getMessage());
	    } catch (IOException e) {
	    	telaEmpresaMei.getTextMensagem().setText(e.getMessage());
		} catch (Exception e){
			telaEmpresaMei.getTextMensagem().setText("Erro no cadastro: " + e.getMessage());
		}
	}
	
	private void limpar() {
		telaEmpresaMei.getJTextFieldCnpj().setText("");
		telaEmpresaMei.getJTextFieldRazaoSocial().setText("");
		telaEmpresaMei.getJTextFieldNomeFantasia().setText("");
		telaEmpresaMei.getJTextFieldMunicipio().setText("");
		telaEmpresaMei.getJTextFieldFaturamentoAnual().setText("");
		telaEmpresaMei.getJTextFieldFaturamentoMensal().setText("");
		telaEmpresaMei.getJTextFieldDataDeAbertura().setText("");
		telaEmpresaMei.getJTextFieldValorMensalDas().setText("");
		telaEmpresaMei.getjComboBoxEstado().setSelectedIndex(0);
		telaEmpresaMei.getjComboBoxOcupacaoPrincipal().setSelectedIndex(0);
		telaEmpresaMei.getjComboBoxOcupacaoSecundaria().setSelectedIndex(0);
		telaEmpresaMei.getjCheckBoxFuncionario().setSelected(false);
	}
	
	private EmpresaMEI montarEmpresaParaCalculo() {
		EmpresaMEI empresa = new EmpresaMEI();
		
		String ocupacaoPrincipal = telaEmpresaMei.getjComboBoxOcupacaoPrincipal().getSelectedItem().toString();
		String ocupacaoSecundaria = telaEmpresaMei.getjComboBoxOcupacaoSecundaria().getSelectedItem().toString();
		if (ocupacaoSecundaria.equals("Nenhuma")) {
            ocupacaoSecundaria = "";
        }
		
		empresa.setOcupacaoPrincipal(ocupacaoPrincipal);
		empresa.setOcupacaoSecundaria(ocupacaoSecundaria);
		
		return empresa;
		
	}
	
	private boolean calcularDas() {
		try {
			EmpresaMEI empresa = montarEmpresaParaCalculo();
			BigDecimal valorMensalDAS = empresa.calcularDas();
			
			telaEmpresaMei.getJTextFieldValorMensalDas().setText("R$ " + valorMensalDAS);
		
			return true;
		} catch (NumberFormatException e) {
			telaEmpresaMei.getTextMensagem().setText("Digite valores numéricos válidos nos faturamentos!");
		} catch (IllegalArgumentException | IllegalStateException e) {
			telaEmpresaMei.getTextMensagem().setText(e.getMessage());
		} catch (Exception e) {
			telaEmpresaMei.getTextMensagem().setText("Erro ao calcular tributo: " + e.getMessage());
		}
		
		return false;
	}
	
	
	private boolean verificarLimite(BigDecimal faturamentoAnual) {
		try {
		    if(faturamentoAnual.compareTo(EmpresaMEI.LIMITEFATURAMENTO) <= 0 && faturamentoAnual.compareTo(BigDecimal.ZERO) >= 0) {
		    	telaEmpresaMei.getTextMensagem().setText("Seu faturamento anual está dentro do Limite!"); 
		    	return true;
		    } else if(faturamentoAnual.compareTo(BigDecimal.ZERO) < 0){
		    	telaEmpresaMei.getTextMensagem().setText("Seu faturamento anual está abaixo de zero!");
		    } else {
		    	telaEmpresaMei.getTextMensagem().setText("Seu faturamento anual está acima do limite!");
		    }
		} catch (NumberFormatException e) {// erros relacionado a formatacao de números
	        telaEmpresaMei.getTextMensagem().setText("Digite valores numéricos válidos!"); 
	    } catch (Exception e){
			telaEmpresaMei.getTextMensagem().setText("Erro ao verificar: " + e.getMessage());
		}
		return false;
	}
	
}
