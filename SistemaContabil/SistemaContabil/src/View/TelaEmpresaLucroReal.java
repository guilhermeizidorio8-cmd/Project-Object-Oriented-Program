package View;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.*;

public class TelaEmpresaLucroReal extends JInternalFrame  {

	private static final long serialVersionUID = 1L;

	// Paineis: cada parte da tela fica em um painel separado
	private JPanel JPainelCampos, JPainelResultados, JPainelBotoes, JPainelMensagem, JPainelRodape;

	// Labels
	private JLabel JLabelCnpj, JLabelRazaoSocial, JLabelNomeFantasia, JLabelEstado, JLabelMunicipio, JLabelAtividadePrincipal, JLabelAtividadeSecundaria,
	JLabelDataDeInicio, JLabelReceitaBrutaAnual, JLabelDespesasDedutiveis, JLabelLucroContabil, JLabelPrejuizoFiscal, JLabelAliquotaIrpj, JLabelAliquotaCsll,
	JLabelLucroAjustado, JLabelLucroReal, JLabelIrpjDevido, JLabelCsllDevida, JLabelMensagem;

	// Campos de texto (LucroAjustado, LucroReal, IrpjDevido e CsllDevida sao somente leitura: quem calcula e a classe)
	private JTextField JTextFieldCnpj, JTextFieldRazaoSocial, JTextFieldNomeFantasia, JTextFieldMunicipio, JTextFieldDataDeInicio,
	JTextFieldReceitaBrutaAnual, JTextFieldDespesasDedutiveis, JTextFieldLucroContabil, JTextFieldPrejuizoFiscal, JTextFieldAliquotaIrpj, JTextFieldAliquotaCsll,
	JTextFieldLucroAjustado, JTextFieldLucroReal, JTextFieldIrpjDevido, JTextFieldCsllDevida;

	// Botoes
	private JButton jButtonCadastro, jButtonLimpar, jButtonCalcularLucroReal, jButtonCalcularIrpj, jButtonCalcularCsll;

	// ComboBox
	private JComboBox<String> jComboBoxEstado, jComboBoxAtividadePrincipal, jComboBoxAtividadeSecundaria;

	// Opcoes dos ComboBox
	private static String[] estados = {
			"AC", "AL", "AP", "AM", "BA", "CE", "DF", "ES", "GO", "MA",
			"MT", "MS", "MG", "PA", "PB", "PR", "PE", "PI", "RJ",
			"RN", "RS", "RO", "RR", "SC", "SP", "SE", "TO"
	};
	private static String[] principal = {"Comercio", "Industria", "Servico"};
	private static String[] secundaria = {"Nenhuma", "Comercio", "Industria", "Servico"};


	public TelaEmpresaLucroReal() {
		// título, redimensionar, fechar, maximizar, minimizar
		super("Cadastro Empresa Lucro Real", true, true, true, true);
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
			JPainelCampos.add(getLabelDespesasDedutiveis());
			JPainelCampos.add(getJTextFieldDespesasDedutiveis());
			JPainelCampos.add(getLabelLucroContabil());
			JPainelCampos.add(getJTextFieldLucroContabil());
			JPainelCampos.add(getLabelPrejuizoFiscal());
			JPainelCampos.add(getJTextFieldPrejuizoFiscal());
			JPainelCampos.add(getLabelAliquotaIrpj());
			JPainelCampos.add(getJTextFieldAliquotaIrpj());
			JPainelCampos.add(getLabelAliquotaCsll());
			JPainelCampos.add(getJTextFieldAliquotaCsll());
		}
		return JPainelCampos;
	}

	// Painel dos resultados dos calculos: duas colunas (texto e campo)
	public JPanel getPainelResultados() {
		if (JPainelResultados == null) {
			JPainelResultados = new JPanel();
			JPainelResultados.setLayout(new GridLayout(0, 2, 10, 8));
			JPainelResultados.setBackground(Color.white);
			JPainelResultados.add(getLabelLucroAjustado());
			JPainelResultados.add(getJTextFieldLucroAjustado());
			JPainelResultados.add(getLabelLucroReal());
			JPainelResultados.add(getJTextFieldLucroReal());
			JPainelResultados.add(getLabelIrpjDevido());
			JPainelResultados.add(getJTextFieldIrpjDevido());
			JPainelResultados.add(getLabelCsllDevida());
			JPainelResultados.add(getJTextFieldCsllDevida());
		}
		return JPainelResultados;
	}

	// Painel dos botoes
	public JPanel getPainelBotoes() {
		if (JPainelBotoes == null) {
			JPainelBotoes = new JPanel();
			JPainelBotoes.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
			JPainelBotoes.setBackground(Color.white);
			JPainelBotoes.add(getButtonCadastro());
			JPainelBotoes.add(getButtonLimpar());
			JPainelBotoes.add(getButtonCalcularLucroReal());
			JPainelBotoes.add(getButtonCalcularIrpj());
			JPainelBotoes.add(getButtonCalcularCsll());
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

	public JLabel getLabelDespesasDedutiveis() {
		if (JLabelDespesasDedutiveis == null) {
			JLabelDespesasDedutiveis = new JLabel("Despesas Dedutíveis: ");
		}
		return JLabelDespesasDedutiveis;
	}

	public JLabel getLabelLucroContabil() {
		if (JLabelLucroContabil == null) {
			JLabelLucroContabil = new JLabel("Lucro Contábil (pode ser negativo): ");
		}
		return JLabelLucroContabil;
	}

	public JLabel getLabelPrejuizoFiscal() {
		if (JLabelPrejuizoFiscal == null) {
			JLabelPrejuizoFiscal = new JLabel("Prejuízo Fiscal: ");
		}
		return JLabelPrejuizoFiscal;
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

	public JLabel getLabelLucroAjustado() {
		if (JLabelLucroAjustado == null) {
			JLabelLucroAjustado = new JLabel("Lucro Ajustado: ");
		}
		return JLabelLucroAjustado;
	}

	public JLabel getLabelLucroReal() {
		if (JLabelLucroReal == null) {
			JLabelLucroReal = new JLabel("Lucro Real: ");
		}
		return JLabelLucroReal;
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

	public JTextField getJTextFieldDespesasDedutiveis() {
		if (JTextFieldDespesasDedutiveis == null) {
			JTextFieldDespesasDedutiveis = new JTextField();
		}
		return JTextFieldDespesasDedutiveis;
	}

	public JTextField getJTextFieldLucroContabil() {
		if (JTextFieldLucroContabil == null) {
			JTextFieldLucroContabil = new JTextField();
		}
		return JTextFieldLucroContabil;
	}

	public JTextField getJTextFieldPrejuizoFiscal() {
		if (JTextFieldPrejuizoFiscal == null) {
			JTextFieldPrejuizoFiscal = new JTextField();
		}
		return JTextFieldPrejuizoFiscal;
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

	public JTextField getJTextFieldLucroAjustado() {
		if (JTextFieldLucroAjustado == null) {
			JTextFieldLucroAjustado = new JTextField();
			JTextFieldLucroAjustado.setEditable(false);
		}
		return JTextFieldLucroAjustado;
	}

	public JTextField getJTextFieldLucroReal() {
		if (JTextFieldLucroReal == null) {
			JTextFieldLucroReal = new JTextField();
			JTextFieldLucroReal.setEditable(false);
		}
		return JTextFieldLucroReal;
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

	public JButton getButtonCalcularLucroReal() {
		if (jButtonCalcularLucroReal == null) {
			jButtonCalcularLucroReal = new JButton("Calcular Lucro Real");
		}
		return jButtonCalcularLucroReal;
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

}