package View;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.*;

public class TelaEmpresaLucroPresumido extends JInternalFrame  {

	private static final long serialVersionUID = 1L;

	// Paineis: cada parte da tela fica em um painel separado
	private JPanel JPainelCampos, JPainelResultados, JPainelBotoes, JPainelMensagem, JPainelRodape;

	// Labels
	private JLabel JLabelCnpj, JLabelRazaoSocial, JLabelNomeFantasia, JLabelEstado, JLabelMunicipio, JLabelAtividadePrincipal, JLabelAtividadeSecundaria,
	JLabelDataDeInicio, JLabelReceitaBrutaAnual, JLabelReceitaBrutaTrimestral, JLabelPercentualPresuncao, JLabelAliquotaIrpj, JLabelAliquotaCsll,
	JLabelBasePresumida, JLabelTotalTributos, JLabelIrpjDevido, JLabelCsllDevida, JLabelValorPis, JLabelValorCofins, JLabelMensagem;

	// Campos de texto (BasePresumida, TotalTributos, IrpjDevido, CsllDevida, ValorPis e ValorCofins sao somente leitura: quem calcula e a classe)
	private JTextField JTextFieldCnpj, JTextFieldRazaoSocial, JTextFieldNomeFantasia, JTextFieldMunicipio, JTextFieldDataDeInicio,
	JTextFieldReceitaBrutaAnual, JTextFieldReceitaBrutaTrimestral, JTextFieldPercentualPresuncao, JTextFieldAliquotaIrpj, JTextFieldAliquotaCsll,
	JTextFieldBasePresumida, JTextFieldTotalTributos, JTextFieldIrpjDevido, JTextFieldCsllDevida, JTextFieldValorPis, JTextFieldValorCofins;

	// Botoes
	private JButton jButtonCadastro, jButtonLimpar, jButtonSugerirPercentual, jButtonCalcularBasePresumida, jButtonCalcularIrpj, jButtonCalcularCsll,
	jButtonCalcularPis, jButtonCalcularCofins, jButtonCalcularTotal;

	// ComboBox
	private JComboBox<String> jComboBoxEstado, jComboBoxAtividadePrincipal, jComboBoxAtividadeSecundaria;

	// Opcoes dos ComboBox
	private static String[] estados = {
			"AC", "AL", "AP", "AM", "BA", "CE", "DF", "ES", "GO", "MA",
			"MT", "MS", "MG", "PA", "PB", "PR", "PE", "PI", "RJ",
			"RN", "RS", "RO", "RR", "SC", "SP", "SE", "TO"
	};

	private static String[] principal = {
			"Revenda a varejo de combustiveis e gas natural",
			"Venda de mercadorias ou produtos",
			"Transporte de cargas",
			"Atividades imobiliarias",
			"Servicos hospitalares",
			"Atividade rural",
			"Industrializacao com materiais fornecidos pelo encomendante",
			"Outras atividades nao especificadas",
			"Servicos de transporte",
			"Servicos gerais",
			"Servicos profissionais",
			"Intermediacao de negocios",
			"Administracao, locacao ou cessao de bens",
			"Servicos de construcao civil",
			"Servicos em geral",
			"Comercializacao de veiculos usados"
	};
	private static String[] secundaria = {
			"Nenhuma",
			"Revenda a varejo de combustiveis e gas natural",
			"Venda de mercadorias ou produtos",
			"Transporte de cargas",
			"Atividades imobiliarias",
			"Servicos hospitalares",
			"Atividade rural",
			"Industrializacao com materiais fornecidos pelo encomendante",
			"Outras atividades nao especificadas",
			"Servicos de transporte",
			"Servicos gerais",
			"Servicos profissionais",
			"Intermediacao de negocios",
			"Administracao, locacao ou cessao de bens",
			"Servicos de construcao civil",
			"Servicos em geral",
			"Comercializacao de veiculos usados"
	};


	public TelaEmpresaLucroPresumido() {
		// título, redimensionar, fechar, maximizar, minimizar
		super("Cadastro Empresa Lucro Presumido", true, true, true, true);
		this.setSize(1000, 850);
		this.setDefaultCloseOperation(JInternalFrame.HIDE_ON_CLOSE);
		this.setLayout(new BorderLayout(10, 10));
		this.add(getPainelCampos(), BorderLayout.CENTER);
		this.add(getPainelRodape(), BorderLayout.SOUTH);
	}

	// Painel dos campos: duas colunas (texto e campo)
	public JPanel getPainelCampos() {
		if (JPainelCampos == null) {
			JPainelCampos = new JPanel();
			JPainelCampos.setLayout(new GridLayout(0, 2, 10, 8));
			JPainelCampos.setBackground(Color.white);
			JPainelCampos.add(getLabelCnpj());
			JPainelCampos.add(getJTextFieldCnpj());
			JPainelCampos.add(getLabelRazaoSocial());
			JPainelCampos.add(getJTextFieldRazaoSocial());
			JPainelCampos.add(getLabelNomeFantasia());
			JPainelCampos.add(getJTextFieldNomeFantasia());
			JPainelCampos.add(getLabelEstado());
			JPainelCampos.add(getjComboBoxEstado());
			JPainelCampos.add(getLabelMunicipio());
			JPainelCampos.add(getJTextFieldMunicipio());
			JPainelCampos.add(getLabelAtividadePrincipal());
			JPainelCampos.add(getjComboBoxAtividadePrincipal());
			JPainelCampos.add(getLabelAtividadeSecundaria());
			JPainelCampos.add(getjComboBoxAtividadeSecundaria());
			JPainelCampos.add(getLabelDataDeInicio());
			JPainelCampos.add(getJTextFieldDataDeInicio());
			JPainelCampos.add(getLabelReceitaBrutaAnual());
			JPainelCampos.add(getJTextFieldReceitaBrutaAnual());
			JPainelCampos.add(getLabelReceitaBrutaTrimestral());
			JPainelCampos.add(getJTextFieldReceitaBrutaTrimestral());
			JPainelCampos.add(getLabelPercentualPresuncao());
			JPainelCampos.add(getJTextFieldPercentualPresuncao());
			JPainelCampos.add(getLabelAliquotaIrpj());
			JPainelCampos.add(getJTextFieldAliquotaIrpj());
			JPainelCampos.add(getLabelAliquotaCsll());
			JPainelCampos.add(getJTextFieldAliquotaCsll());
		}
		return JPainelCampos;
	}

	// Painel dos resultados dos calculos: quatro colunas (texto, campo, texto, campo)
	public JPanel getPainelResultados() {
		if (JPainelResultados == null) {
			JPainelResultados = new JPanel();
			JPainelResultados.setLayout(new GridLayout(0, 4, 10, 8));
			JPainelResultados.setBackground(Color.white);
			JPainelResultados.add(getLabelBasePresumida());
			JPainelResultados.add(getJTextFieldBasePresumida());
			JPainelResultados.add(getLabelTotalTributos());
			JPainelResultados.add(getJTextFieldTotalTributos());
			JPainelResultados.add(getLabelIrpjDevido());
			JPainelResultados.add(getJTextFieldIrpjDevido());
			JPainelResultados.add(getLabelCsllDevida());
			JPainelResultados.add(getJTextFieldCsllDevida());
			JPainelResultados.add(getLabelValorPis());
			JPainelResultados.add(getJTextFieldValorPis());
			JPainelResultados.add(getLabelValorCofins());
			JPainelResultados.add(getJTextFieldValorCofins());
		}
		return JPainelResultados;
	}

	// Painel dos botoes
	public JPanel getPainelBotoes() {
		if (JPainelBotoes == null) {
			JPainelBotoes = new JPanel();
			JPainelBotoes.setLayout(new GridLayout(0, 5, 10, 5));
			JPainelBotoes.setBackground(Color.white);
			JPainelBotoes.add(getButtonCadastro());
			JPainelBotoes.add(getButtonLimpar());
			JPainelBotoes.add(getButtonSugerirPercentual());
			JPainelBotoes.add(getButtonCalcularBasePresumida());
			JPainelBotoes.add(getButtonCalcularIrpj());
			JPainelBotoes.add(getButtonCalcularCsll());
			JPainelBotoes.add(getButtonCalcularPis());
			JPainelBotoes.add(getButtonCalcularCofins());
			JPainelBotoes.add(getButtonCalcularTotal());
		}
		return JPainelBotoes;
	}

	// Painel da mensagem, painel focado em mostrar futuramente os erros e acertos do usuario
	public JPanel getPainelMensagem() {
		if (JPainelMensagem == null) {
			JPainelMensagem = new JPanel();
			JPainelMensagem.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));
			JPainelMensagem.setBackground(Color.white);
			JPainelMensagem.add(getTextMensagem());
		}
		return JPainelMensagem;
	}

	public JLabel getTextMensagem() {
		if (JLabelMensagem == null) {
			JLabelMensagem = new JLabel("Preencha os dados e clique em Cadastro.");
		}
		return JLabelMensagem;
	}

	// Painel do rodape: resultados em cima, depois botoes e mensagem
	public JPanel getPainelRodape() {
		if (JPainelRodape == null) {
			JPainelRodape = new JPanel();
			JPainelRodape.setLayout(new BorderLayout(5, 5));
			JPainelRodape.add(getPainelResultados(), BorderLayout.NORTH);
			JPainelRodape.add(getPainelBotoes(), BorderLayout.CENTER);
			JPainelRodape.add(getPainelMensagem(), BorderLayout.SOUTH);
		}
		return JPainelRodape;
	}

	public JLabel getLabelCnpj() {
		if (JLabelCnpj == null) {
			JLabelCnpj = new JLabel("CNPJ: ");
		}
		return JLabelCnpj;
	}

	public JLabel getLabelRazaoSocial() {
		if (JLabelRazaoSocial == null) {
			JLabelRazaoSocial = new JLabel("Razão Social: ");
		}
		return JLabelRazaoSocial;
	}

	public JLabel getLabelNomeFantasia() {
		if (JLabelNomeFantasia == null) {
			JLabelNomeFantasia = new JLabel("Nome Fantasia: ");
		}
		return JLabelNomeFantasia;
	}

	public JLabel getLabelEstado() {
		if (JLabelEstado == null) {
			JLabelEstado = new JLabel("Estado: ");
		}
		return JLabelEstado;
	}

	public JLabel getLabelMunicipio() {
		if (JLabelMunicipio == null) {
			JLabelMunicipio = new JLabel("Município: ");
		}
		return JLabelMunicipio;
	}

	public JLabel getLabelAtividadePrincipal() {
		if (JLabelAtividadePrincipal == null) {
			JLabelAtividadePrincipal = new JLabel("Atividade Principal: ");
		}
		return JLabelAtividadePrincipal;
	}

	public JLabel getLabelAtividadeSecundaria() {
		if (JLabelAtividadeSecundaria == null) {
			JLabelAtividadeSecundaria = new JLabel("Atividade Secundária: ");
		}
		return JLabelAtividadeSecundaria;
	}

	public JLabel getLabelDataDeInicio() {
		if (JLabelDataDeInicio == null) {
			JLabelDataDeInicio = new JLabel("Data de Início (dd/MM/aaaa): ");
		}
		return JLabelDataDeInicio;
	}

	public JLabel getLabelReceitaBrutaAnual() {
		if (JLabelReceitaBrutaAnual == null) {
			JLabelReceitaBrutaAnual = new JLabel("Receita Bruta Anual: ");
		}
		return JLabelReceitaBrutaAnual;
	}

	public JLabel getLabelReceitaBrutaTrimestral() {
		if (JLabelReceitaBrutaTrimestral == null) {
			JLabelReceitaBrutaTrimestral = new JLabel("Receita Bruta Trimestral: ");
		}
		return JLabelReceitaBrutaTrimestral;
	}

	public JLabel getLabelPercentualPresuncao() {
		if (JLabelPercentualPresuncao == null) {
			JLabelPercentualPresuncao = new JLabel("Percentual de Presunção em % (ex.: 32): ");
		}
		return JLabelPercentualPresuncao;
	}

	public JLabel getLabelAliquotaIrpj() {
		if (JLabelAliquotaIrpj == null) {
			JLabelAliquotaIrpj = new JLabel("Alíquota do IRPJ em % (ex.: 15): ");
		}
		return JLabelAliquotaIrpj;
	}

	public JLabel getLabelAliquotaCsll() {
		if (JLabelAliquotaCsll == null) {
			JLabelAliquotaCsll = new JLabel("Alíquota da CSLL em % (ex.: 9): ");
		}
		return JLabelAliquotaCsll;
	}

	public JLabel getLabelBasePresumida() {
		if (JLabelBasePresumida == null) {
			JLabelBasePresumida = new JLabel("Base Presumida: ");
		}
		return JLabelBasePresumida;
	}

	public JLabel getLabelTotalTributos() {
		if (JLabelTotalTributos == null) {
			JLabelTotalTributos = new JLabel("Total de Tributos: ");
		}
		return JLabelTotalTributos;
	}

	public JLabel getLabelIrpjDevido() {
		if (JLabelIrpjDevido == null) {
			JLabelIrpjDevido = new JLabel("IRPJ devido: ");
		}
		return JLabelIrpjDevido;
	}

	public JLabel getLabelCsllDevida() {
		if (JLabelCsllDevida == null) {
			JLabelCsllDevida = new JLabel("CSLL devida: ");
		}
		return JLabelCsllDevida;
	}

	public JLabel getLabelValorPis() {
		if (JLabelValorPis == null) {
			JLabelValorPis = new JLabel("Valor do PIS: ");
		}
		return JLabelValorPis;
	}

	public JLabel getLabelValorCofins() {
		if (JLabelValorCofins == null) {
			JLabelValorCofins = new JLabel("Valor do COFINS: ");
		}
		return JLabelValorCofins;
	}

	public JTextField getJTextFieldCnpj() {
		if (JTextFieldCnpj == null) {
			JTextFieldCnpj = new JTextField();
		}
		return JTextFieldCnpj;
	}

	public JTextField getJTextFieldRazaoSocial() {
		if (JTextFieldRazaoSocial == null) {
			JTextFieldRazaoSocial = new JTextField();
		}
		return JTextFieldRazaoSocial;
	}

	public JTextField getJTextFieldNomeFantasia() {
		if (JTextFieldNomeFantasia == null) {
			JTextFieldNomeFantasia = new JTextField();
		}
		return JTextFieldNomeFantasia;
	}

	public JTextField getJTextFieldMunicipio() {
		if (JTextFieldMunicipio == null) {
			JTextFieldMunicipio = new JTextField();
		}
		return JTextFieldMunicipio;
	}

	public JTextField getJTextFieldDataDeInicio() {
		if (JTextFieldDataDeInicio == null) {
			JTextFieldDataDeInicio = new JTextField();
		}
		return JTextFieldDataDeInicio;
	}

	public JTextField getJTextFieldReceitaBrutaAnual() {
		if (JTextFieldReceitaBrutaAnual == null) {
			JTextFieldReceitaBrutaAnual = new JTextField();
		}
		return JTextFieldReceitaBrutaAnual;
	}

	public JTextField getJTextFieldReceitaBrutaTrimestral() {
		if (JTextFieldReceitaBrutaTrimestral == null) {
			JTextFieldReceitaBrutaTrimestral = new JTextField();
		}
		return JTextFieldReceitaBrutaTrimestral;
	}

	public JTextField getJTextFieldPercentualPresuncao() {
		if (JTextFieldPercentualPresuncao == null) {
			JTextFieldPercentualPresuncao = new JTextField();
		}
		return JTextFieldPercentualPresuncao;
	}

	public JTextField getJTextFieldAliquotaIrpj() {
		if (JTextFieldAliquotaIrpj == null) {
			JTextFieldAliquotaIrpj = new JTextField();
		}
		return JTextFieldAliquotaIrpj;
	}

	public JTextField getJTextFieldAliquotaCsll() {
		if (JTextFieldAliquotaCsll == null) {
			JTextFieldAliquotaCsll = new JTextField();
		}
		return JTextFieldAliquotaCsll;
	}

	public JTextField getJTextFieldBasePresumida() {
		if (JTextFieldBasePresumida == null) {
			JTextFieldBasePresumida = new JTextField();
			JTextFieldBasePresumida.setEditable(false);
		}
		return JTextFieldBasePresumida;
	}

	public JTextField getJTextFieldTotalTributos() {
		if (JTextFieldTotalTributos == null) {
			JTextFieldTotalTributos = new JTextField();
			JTextFieldTotalTributos.setEditable(false);
		}
		return JTextFieldTotalTributos;
	}

	public JTextField getJTextFieldIrpjDevido() {
		if (JTextFieldIrpjDevido == null) {
			JTextFieldIrpjDevido = new JTextField();
			JTextFieldIrpjDevido.setEditable(false);
		}
		return JTextFieldIrpjDevido;
	}

	public JTextField getJTextFieldCsllDevida() {
		if (JTextFieldCsllDevida == null) {
			JTextFieldCsllDevida = new JTextField();
			JTextFieldCsllDevida.setEditable(false);
		}
		return JTextFieldCsllDevida;
	}

	public JTextField getJTextFieldValorPis() {
		if (JTextFieldValorPis == null) {
			JTextFieldValorPis = new JTextField();
			JTextFieldValorPis.setEditable(false);
		}
		return JTextFieldValorPis;
	}

	public JTextField getJTextFieldValorCofins() {
		if (JTextFieldValorCofins == null) {
			JTextFieldValorCofins = new JTextField();
			JTextFieldValorCofins.setEditable(false);
		}
		return JTextFieldValorCofins;
	}

	public JComboBox<String> getjComboBoxEstado() {
		if (jComboBoxEstado == null) {
			jComboBoxEstado = new JComboBox<>(estados);
		}
		return jComboBoxEstado;
	}

	public JComboBox<String> getjComboBoxAtividadePrincipal() {
		if (jComboBoxAtividadePrincipal == null) {
			jComboBoxAtividadePrincipal = new JComboBox<>(principal);
		}
		return jComboBoxAtividadePrincipal;
	}

	public JComboBox<String> getjComboBoxAtividadeSecundaria() {
		if (jComboBoxAtividadeSecundaria == null) {
			jComboBoxAtividadeSecundaria = new JComboBox<>(secundaria);
		}
		return jComboBoxAtividadeSecundaria;
	}

	public JButton getButtonCadastro() {
		if (jButtonCadastro == null) {
			jButtonCadastro = new JButton("Cadastro");
		}
		return jButtonCadastro;
	}

	public JButton getButtonLimpar() {
		if (jButtonLimpar == null) {
			jButtonLimpar = new JButton("Limpar");
		}
		return jButtonLimpar;
	}

	public JButton getButtonSugerirPercentual() {
		if (jButtonSugerirPercentual == null) {
			jButtonSugerirPercentual = new JButton("Sugerir Percentual");
		}
		return jButtonSugerirPercentual;
	}

	public JButton getButtonCalcularBasePresumida() {
		if (jButtonCalcularBasePresumida == null) {
			jButtonCalcularBasePresumida = new JButton("Calcular Base Presumida");
		}
		return jButtonCalcularBasePresumida;
	}

	public JButton getButtonCalcularIrpj() {
		if (jButtonCalcularIrpj == null) {
			jButtonCalcularIrpj = new JButton("Calcular IRPJ");
		}
		return jButtonCalcularIrpj;
	}

	public JButton getButtonCalcularCsll() {
		if (jButtonCalcularCsll == null) {
			jButtonCalcularCsll = new JButton("Calcular CSLL");
		}
		return jButtonCalcularCsll;
	}

	public JButton getButtonCalcularPis() {
		if (jButtonCalcularPis == null) {
			jButtonCalcularPis = new JButton("Calcular PIS");
		}
		return jButtonCalcularPis;
	}

	public JButton getButtonCalcularCofins() {
		if (jButtonCalcularCofins == null) {
			jButtonCalcularCofins = new JButton("Calcular COFINS");
		}
		return jButtonCalcularCofins;
	}

	public JButton getButtonCalcularTotal() {
		if (jButtonCalcularTotal == null) {
			jButtonCalcularTotal = new JButton("Calcular Total");
		}
		return jButtonCalcularTotal;
	}

}