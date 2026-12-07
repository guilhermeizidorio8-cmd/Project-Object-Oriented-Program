package Control;

import Model.EmpresaLucroPresumido;
import Model.EmpresaLucroReal;
import Model.EmpresaMEI;
import Model.EmpresaSimplesNacional;
import View.TelaConsulta;
import View.TelaEdicao;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javax.swing.JOptionPane;

public class ControlTelaConsulta implements ActionListener {

	// A posicao 0, 1, 2 e 3 de cada vetor representa o mesmo regime
	private static final String[] REGIMES = { "Simples Nacional", "MEI", "Lucro Presumido", "Lucro Real" };
	private static final String[] ARQUIVOS = { "empresas_simples_nacional.txt", "empresas_mei.txt",
			"empresas_lucro_presumido.txt", "empresas_lucro_real.txt" };

	// Campos que podem ser editados (os valores calculados sao refeitos ao salvar)
	// Os nomes precisam ser iguais aos escritos pelo metodo salvar() de cada Model
	private static final String[][] CAMPOS = {
			{ "CNPJ", "Razão Social", "Nome Fantasia", "Estado", "Município", "Atividade Principal (Anexo)",
					"Faturamento Anual", "Faturamento Mensal", "Data de Inicio", "Número de Funcionarios" },
			{ "CNPJ", "Razão Social", "Nome Fantasia", "Estado", "Município", "Ocupação Principal",
					"Ocupação Secundária", "Faturamento Anual", "Faturamento Mensal", "Data de Abertura",
					"Possui Funcionário" },
			{ "CNPJ", "Razão Social", "Nome Fantasia", "Estado", "Municipio", "Atividade Principal",
					"Atividade Secundaria", "Receita Anual", "Receita Trimestral", "Percentual de Presunção",
					"Alíquota IRPJ", "Alíquota CSLL", "Data de início" },
			{ "CNPJ", "Razão Social", "Nome Fantasia", "Estado", "Municipio", "Atividade Principal",
					"Atividade Secundaria", "Receita Anual", "Despesas Dedutíveis", "Lucro Contabil",
					"Prejuízo Fiscal", "Alíquota IRPJ", "Alíquota CSLL", "Data de início" } };

	TelaConsulta telaConsulta;
	private TelaEdicao telaEdicaoAberta;

	public ControlTelaConsulta() {
		telaConsulta = new TelaConsulta();
		addEventos();
		pesquisar();
	}

	public void addEventos() {
		telaConsulta.getButtonLimpar().addActionListener(this);
		telaConsulta.getButtonEditar().addActionListener(this);
		telaConsulta.getButtonExcluir().addActionListener(this);
		telaConsulta.getjComboBoxRegime().addActionListener(this);
		telaConsulta.getjComboBoxEstado().addActionListener(this);

		// Atualiza a tabela enquanto o usuario digita
		KeyAdapter digitacao = new KeyAdapter() {
			public void keyReleased(KeyEvent e) {
				pesquisar();
			}
		};
		telaConsulta.getJTextFieldCnpj().addKeyListener(digitacao);
		telaConsulta.getJTextFieldRazaoSocial().addKeyListener(digitacao);
		telaConsulta.getJTextFieldNomeFantasia().addKeyListener(digitacao);
		telaConsulta.getJTextFieldMunicipio().addKeyListener(digitacao);
		telaConsulta.getJTextFieldAtividadePrincipal().addKeyListener(digitacao);
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == telaConsulta.getButtonLimpar()) {
			limpar();
		} else if (e.getSource() == telaConsulta.getButtonEditar()) {
			abrirEdicao();
		} else if (e.getSource() == telaConsulta.getButtonExcluir()) {
			excluir();
		} else {
			pesquisar();
		}
	}

	private void limpar() {
		telaConsulta.getJTextFieldCnpj().setText("");
		telaConsulta.getJTextFieldRazaoSocial().setText("");
		telaConsulta.getJTextFieldNomeFantasia().setText("");
		telaConsulta.getJTextFieldMunicipio().setText("");
		telaConsulta.getJTextFieldAtividadePrincipal().setText("");
		telaConsulta.getjComboBoxRegime().setSelectedIndex(0);
		telaConsulta.getjComboBoxEstado().setSelectedIndex(0);
		pesquisar();
	}

	// Le os arquivos e mostra na tabela somente as empresas que passam nos filtros
	private void pesquisar() {
		telaConsulta.getModeloTabela().setRowCount(0);
		String regimeEscolhido = telaConsulta.getjComboBoxRegime().getSelectedItem().toString();
		String estado = telaConsulta.getjComboBoxEstado().getSelectedItem().toString();
		String cnpj = telaConsulta.getJTextFieldCnpj().getText().replace(".", "").replace("/", "").replace("-", "").trim();
		String razaoSocial = telaConsulta.getJTextFieldRazaoSocial().getText();
		String nomeFantasia = telaConsulta.getJTextFieldNomeFantasia().getText();
		String municipio = telaConsulta.getJTextFieldMunicipio().getText();
		String atividadePrincipal = telaConsulta.getJTextFieldAtividadePrincipal().getText();

		try {
			for (int r = 0; r < REGIMES.length; r++) {
				if (!regimeEscolhido.equals("Todos") && !regimeEscolhido.equals(REGIMES[r])) {
					continue;
				}
				int registro = 1;
				String bloco = lerBloco(r, registro);
				while (bloco != null) {
					// Os campos 0 a 5 estao na mesma ordem em todos os regimes
					String[] c = CAMPOS[r];
					boolean aparece = contem(valor(bloco, c[0]), cnpj)
							&& contem(valor(bloco, c[1]), razaoSocial)
							&& contem(valor(bloco, c[2]), nomeFantasia)
							&& contem(valor(bloco, c[4]), municipio)
							&& contem(valor(bloco, c[5]), atividadePrincipal);
					if (!estado.equals("Todos") && !estado.equalsIgnoreCase(valor(bloco, c[3]))) {
						aparece = false;
					}
					if (aparece) {
						telaConsulta.getModeloTabela().addRow(new Object[] { registro, REGIMES[r], valor(bloco, c[0]),
								valor(bloco, c[1]), valor(bloco, c[2]), valor(bloco, c[4]), valor(bloco, c[3]), valor(bloco, c[5]) });
					}
					registro++;
					bloco = lerBloco(r, registro);
				}
			}
			telaConsulta.getTextMensagem().setText(telaConsulta.getModeloTabela().getRowCount() + " empresa(s) encontrada(s)");
		} catch (IOException e) {
			telaConsulta.getTextMensagem().setText("Erro ao ler arquivo: " + e.getMessage());
		}
	}

	private boolean contem(String texto, String pesquisa) {
		return texto.toLowerCase().contains(pesquisa.trim().toLowerCase());
	}

	// Devolve o texto da empresa de numero "registro" no arquivo, ou null se nao existir
	private String lerBloco(int regime, int registro) throws IOException {
		File arquivo = new File(ARQUIVOS[regime]);
		if (!arquivo.exists()) {
			return null;
		}
		try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
			int contador = 0;
			String bloco = "";
			String linha = br.readLine();
			while (linha != null) {
				if (linha.startsWith("=") && linha.contains("Dados da empresa")) {
					contador++;
				}
				if (contador == registro && !linha.isBlank()) {
					bloco = bloco + linha + "\n";
					if (linha.startsWith("=") && !linha.contains("Dados da empresa")) {
						return bloco;
					}
				}
				linha = br.readLine();
			}
		}
		return null;
	}

	// Procura a linha "nome: valor" dentro do bloco
	private String valor(String bloco, String nome) {
		String[] linhas = bloco.split("\n");
		for (int i = 0; i < linhas.length; i++) {
			String linha = linhas[i];
			if (linha.startsWith("- ")) {
				linha = linha.substring(2);
			}
			if (linha.startsWith(nome + ":")) {
				return linha.substring(nome.length() + 1).replace("R$", "").replace("%", "").trim();
			}
		}
		return "";
	}

	// Regrava o arquivo sem a empresa de numero "registro"
	private void removerBloco(int regime, int registro) throws IOException {
		String conteudo = "";
		File arquivo = new File(ARQUIVOS[regime]);
		try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
			int contador = 0;
			String linha = br.readLine();
			while (linha != null) {
				if (linha.startsWith("=") && linha.contains("Dados da empresa")) {
					contador++;
					if (contador != registro) {
						conteudo = conteudo + "\n";
					}
				}
				if (contador != registro && !linha.isBlank()) {
					conteudo = conteudo + linha + "\n";
				}
				linha = br.readLine();
			}
		}
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(arquivo, false))) {
			bw.write(conteudo);
		}
	}

	
	private boolean existeEdicaoAberta() {
		return telaEdicaoAberta != null && !telaEdicaoAberta.isClosed();
	}
	
	private void abrirEdicao() {
		int linha = telaConsulta.getJTableEmpresas().getSelectedRow();
		if (linha == -1) {
			telaConsulta.getTextMensagem().setText("Selecione uma empresa na tabela!");
			return;
		}
		if (existeEdicaoAberta()) {
			telaConsulta.getTextMensagem().setText("Feche a tela de edição aberta primeiro!");
			return;
		}
		int registro = Integer.parseInt(telaConsulta.getModeloTabela().getValueAt(linha, 0).toString());
		int regime = indiceRegime(telaConsulta.getModeloTabela().getValueAt(linha, 1).toString());

		try {
			String bloco = lerBloco(regime, registro);
			String[] valores = new String[CAMPOS[regime].length];
			for (int i = 0; i < valores.length; i++) {
				valores[i] = valor(bloco, CAMPOS[regime][i]);
			}
			TelaEdicao telaEdicao = new TelaEdicao(REGIMES[regime], CAMPOS[regime], valores);
			telaEdicaoAberta = telaEdicao;
			telaEdicao.getButtonSalvar().addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					salvarEdicao(telaEdicao, regime, registro);
				}
			});
			telaConsulta.getDesktopPane().add(telaEdicao);
			telaEdicao.setVisible(true);
			telaEdicao.toFront();
		} catch (IOException e) {
			telaConsulta.getTextMensagem().setText("Erro ao ler arquivo: " + e.getMessage());
		}
	}

	private int indiceRegime(String nome) {
		for (int i = 0; i < REGIMES.length; i++) {
			if (REGIMES[i].equals(nome)) {
				return i;
			}
		}
		return -1;
	}

	private void salvarEdicao(TelaEdicao tela, int regime, int registro) {
		try {
			String[] v = new String[CAMPOS[regime].length];
			for (int i = 0; i < v.length; i++) {
				v[i] = tela.getJTextFieldCampos()[i].getText().trim();
			}
			DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

			// Primeiro grava a versao nova no fim do arquivo (os setters validam antes)
			if (regime == 0) {
				EmpresaSimplesNacional empresa = new EmpresaSimplesNacional();
				empresa.setAtividadePrincipal(v[5]);
				empresa.setFaturamentoAnual(new BigDecimal(v[6].replace(",", ".")));
				empresa.setFaturamentoMensal(new BigDecimal(v[7].replace(",", ".")));
				BigDecimal aliquota = empresa.calcularAliquotaEfetiva().multiply(new BigDecimal("100")).setScale(2, RoundingMode.HALF_UP);
				new EmpresaSimplesNacional(v[0], v[1], v[2], v[3], v[4], v[5], empresa.getFaturamentoAnual(),
						empresa.getFaturamentoMensal(), aliquota, empresa.calcularTributoMensal(),
						LocalDate.parse(v[8], formato), Integer.parseInt(v[9])).salvar();
			} else if (regime == 1) {
				String secundaria = v[6];
				if (secundaria.equalsIgnoreCase("Nenhuma")) {
					secundaria = "";
				}
				// O DAS depende das ocupacoes, por isso e calculado de novo a cada edicao
				EmpresaMEI calculo = new EmpresaMEI();
				calculo.setOcupacaoPrincipal(v[5]);
				calculo.setOcupacaoSecundaria(secundaria);
				BigDecimal valorMensalDAS = calculo.calcularDas();
				new EmpresaMEI(v[0], v[1], v[2], v[3], v[4], v[5], secundaria,
						new BigDecimal(v[7].replace(",", ".")), new BigDecimal(v[8].replace(",", ".")),
						valorMensalDAS, LocalDate.parse(v[9], formato), v[10]).salvar();
			} else if (regime == 2) {
				EmpresaLucroPresumido calculo = new EmpresaLucroPresumido();
				calculo.setReceitaBrutaTrimestral(new BigDecimal(v[8].replace(",", ".")));
				new EmpresaLucroPresumido(v[0], v[1], v[2], v[3], v[4], v[5], v[6],
						new BigDecimal(v[7].replace(",", ".")), calculo.getReceitaBrutaTrimestral(),
						new BigDecimal(v[9].replace(",", ".")), new BigDecimal(v[10].replace(",", ".")),
						new BigDecimal(v[11].replace(",", ".")), calculo.calcularValorPIS(),
						calculo.calcularValorCOFINS(), LocalDate.parse(v[12], formato)).salvar();
			} else {
				EmpresaLucroReal calculo = new EmpresaLucroReal();
				calculo.setDespesasDedutiveis(new BigDecimal(v[8].replace(",", ".")));
				calculo.setLucroContabil(new BigDecimal(v[9].replace(",", ".")));
				calculo.setPrejuizoFiscal(new BigDecimal(v[10].replace(",", ".")));
				calculo.calcularLucroReal(); // preenche o lucro ajustado
				new EmpresaLucroReal(v[0], v[1], v[2], v[3], v[4], v[5], v[6], new BigDecimal(v[7].replace(",", ".")),
						calculo.getDespesasDedutiveis(), new BigDecimal(v[11].replace(",", ".")),
						new BigDecimal(v[12].replace(",", ".")), calculo.getLucroContabil(), calculo.getLucroAjustado(),
						calculo.getPrejuizoFiscal(), LocalDate.parse(v[13], formato)).salvar();
			}

			// So depois remove a versao antiga
			removerBloco(regime, registro);
			tela.dispose();
			pesquisar();
			telaConsulta.getTextMensagem().setText("Empresa alterada com sucesso!");
		} catch (NumberFormatException e) {
			tela.getTextMensagem().setText("Digite valores numéricos válidos!");
		} catch (java.time.format.DateTimeParseException e) {
			tela.getTextMensagem().setText("Data inválida! Use dd/MM/yyyy.");
		} catch (IllegalArgumentException | IllegalStateException e) {
			tela.getTextMensagem().setText(e.getMessage());
		} catch (Exception e) {
			tela.getTextMensagem().setText("Erro ao salvar: " + e.getMessage());
		}
	}

	private void excluir() {
		int linha = telaConsulta.getJTableEmpresas().getSelectedRow();
		if (linha == -1) {
			telaConsulta.getTextMensagem().setText("Selecione uma empresa na tabela!");
			return;
		}
		// Fecha a possibilidade de excluir com uma tela de edicao aberta, pois a numeracao muda
		if (existeEdicaoAberta()) {
			telaConsulta.getTextMensagem().setText("Feche a tela de edição antes de excluir!");
			return;
		}
		int resposta = JOptionPane.showConfirmDialog(telaConsulta, "Deseja excluir a empresa selecionada?",
				"Confirmação", JOptionPane.YES_NO_OPTION);
		if (resposta != JOptionPane.YES_OPTION) {
			return;
		}
		try {
			int registro = Integer.parseInt(telaConsulta.getModeloTabela().getValueAt(linha, 0).toString());
			int regime = indiceRegime(telaConsulta.getModeloTabela().getValueAt(linha, 1).toString());
			removerBloco(regime, registro);
			pesquisar();
			telaConsulta.getTextMensagem().setText("Empresa excluída com sucesso!");
		} catch (IOException e) {
			telaConsulta.getTextMensagem().setText("Erro ao excluir: " + e.getMessage());
		}
	}
}