package View;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.*;

public class TelaSimplesNacional extends JInternalFrame  {

	private static final long serialVersionUID = 1L;

	// Paineis: cada parte da tela fica em um painel separado
	private JPanel JPainelCampos, JPainelBotoes, JPainelMensagem, JPainelRodape;

	// Labels
	private JLabel JLabelCnpj, JLabelRazaoSocial, JLabelNomeFantasia, JLabelEstado, JLabelMunicipio, JLabelAtividadePrincipal, JLabelFaturamentoAnual,
	JLabelFaturamentoMensal, JLabelDataDeAbertura, JLabelNumeroDeFuncionarios, JLabelAliquotaEfetiva, JLabelTributoMensal, JLabelMensagem;

	// Campos de texto 
	private JTextField JTextFieldCnpj, JTextFieldRazaoSocial, JTextFieldNomeFantasia, JTextFieldMunicipio, JTextFieldFaturamentoAnual,
	JTextFieldFaturamentoMensal, JTextFieldDataDeAbertura, JTextFieldNumeroDeFuncionarios, JTextFieldAliquotaEfetiva, JTextFieldTributoMensal;

	// Botoes
	private JButton jButtonCadastro, jButtonLimpar, jButtonCalcularAliquotaEfetiva, jButtonCalcularTributoMensal, jButtonVer;

	// ComboBox
	private JComboBox<String> jComboBoxEstado, jComboBoxAtividadePrincipal;

	// Opcoes dos ComboBox
	private static String[] estados = {
			"AC", "AL", "AP", "AM", "BA", "CE", "DF", "ES", "GO", "MA",
			"MT", "MS", "MG", "PA", "PB", "PR", "PE", "PI", "RJ",
			"RN", "RS", "RO", "RR", "SC", "SP", "SE", "TO"
	};
	private static String[] principal = {"Anexo 1 - Comercio", "Anexo 2 - Industria", "Anexo 3 - Serviço", "Anexo 4 - Serviço",  "Anexo 5 - Serviço"};


	public TelaSimplesNacional() {
		// título, redimensionar, fechar, maximizar, minimizar
		super("Cadastro Empresa Simples Nacional", true, true, true, true);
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
			JPainelCampos.add(getLabelFaturamentoAnual());
			JPainelCampos.add(getJTextFieldFaturamentoAnual());
			JPainelCampos.add(getLabelFaturamentoMensal());
			JPainelCampos.add(getJTextFieldFaturamentoMensal());
			JPainelCampos.add(getLabelDataDeAbertura());
			JPainelCampos.add(getJTextFieldDataDeAbertura());
			JPainelCampos.add(getLabelNumeroDeFuncionarios());
			JPainelCampos.add(getJTextFieldNumeroDeFuncionarios());
			JPainelCampos.add(getLabelAliquotaEfetiva());
			JPainelCampos.add(getJTextFieldAliquotaEfetiva());
			JPainelCampos.add(getLabelTributoMensal());
			JPainelCampos.add(getJTextFieldTributoMensal());
		}
		return JPainelCampos;
	}

	// Painel dos botoes
	public JPanel getPainelBotoes() {
		if (JPainelBotoes == null) {
			JPainelBotoes = new JPanel();
			JPainelBotoes.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10)); // Faz os botões ficarem alinhados em uma linha
			JPainelBotoes.setBackground(Color.white);
			JPainelBotoes.add(getButtonCadastro());
			JPainelBotoes.add(getButtonLimpar());
			JPainelBotoes.add(getButtonCalcularAliquotaEfetiva());
			JPainelBotoes.add(getButtonCalcularTributoMensal());
			JPainelBotoes.add(getButtonVer());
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

	// Painel do rodape: botoes em cima, mensagem embaixo
	public JPanel getPainelRodape() {
		if (JPainelRodape == null) {
			JPainelRodape = new JPanel();
			JPainelRodape.setLayout(new GridLayout(2, 1));
			JPainelRodape.add(getPainelBotoes());
			JPainelRodape.add(getPainelMensagem());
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

	public JLabel getLabelFaturamentoAnual() {
		if (JLabelFaturamentoAnual == null) {
			JLabelFaturamentoAnual = new JLabel("Faturamento Anual: ");
		}
		return JLabelFaturamentoAnual;
	}

	public JLabel getLabelFaturamentoMensal() {
		if (JLabelFaturamentoMensal == null) {
			JLabelFaturamentoMensal = new JLabel("Faturamento Mensal: ");
		}
		return JLabelFaturamentoMensal;
	}

	public JLabel getLabelDataDeAbertura() {
		if (JLabelDataDeAbertura == null) {
			JLabelDataDeAbertura = new JLabel("Data de Abertura (dd/MM/aaaa): ");
		}
		return JLabelDataDeAbertura;
	}

	public JLabel getLabelNumeroDeFuncionarios() {
		if (JLabelNumeroDeFuncionarios == null) {
			JLabelNumeroDeFuncionarios = new JLabel("Número de Funcionários: ");
		}
		return JLabelNumeroDeFuncionarios;
	}

	public JLabel getLabelAliquotaEfetiva() {
		if (JLabelAliquotaEfetiva == null) {
			JLabelAliquotaEfetiva = new JLabel("Alíquota Efetiva: ");
		}
		return JLabelAliquotaEfetiva;
	}

	public JLabel getLabelTributoMensal() {
		if (JLabelTributoMensal == null) {
			JLabelTributoMensal = new JLabel("Tributo Mensal: ");
		}
		return JLabelTributoMensal;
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

	public JTextField getJTextFieldFaturamentoAnual() {
		if (JTextFieldFaturamentoAnual == null) {
			JTextFieldFaturamentoAnual = new JTextField();
		}
		return JTextFieldFaturamentoAnual;
	}

	public JTextField getJTextFieldFaturamentoMensal() {
		if (JTextFieldFaturamentoMensal == null) {
			JTextFieldFaturamentoMensal = new JTextField();
		}
		return JTextFieldFaturamentoMensal;
	}

	public JTextField getJTextFieldDataDeAbertura() {
		if (JTextFieldDataDeAbertura == null) {
			JTextFieldDataDeAbertura = new JTextField();
		}
		return JTextFieldDataDeAbertura;
	}

	public JTextField getJTextFieldNumeroDeFuncionarios() {
		if (JTextFieldNumeroDeFuncionarios == null) {
			JTextFieldNumeroDeFuncionarios = new JTextField();
		}
		return JTextFieldNumeroDeFuncionarios;
	}

	public JTextField getJTextFieldAliquotaEfetiva() {
		if (JTextFieldAliquotaEfetiva == null) {
			JTextFieldAliquotaEfetiva = new JTextField();
			JTextFieldAliquotaEfetiva.setEditable(false);
		}
		return JTextFieldAliquotaEfetiva;
	}

	public JTextField getJTextFieldTributoMensal() {
		if (JTextFieldTributoMensal == null) {
			JTextFieldTributoMensal = new JTextField();
			JTextFieldTributoMensal.setEditable(false);
		}
		return JTextFieldTributoMensal;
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

	public JButton getButtonCalcularAliquotaEfetiva() {
		if (jButtonCalcularAliquotaEfetiva == null) {
			jButtonCalcularAliquotaEfetiva = new JButton("Calcular Alíquota Efetiva");
		}
		return jButtonCalcularAliquotaEfetiva;
	}

	public JButton getButtonCalcularTributoMensal() {
		if (jButtonCalcularTributoMensal == null) {
			jButtonCalcularTributoMensal = new JButton("Calcular Tributo Mensal");
		}
		return jButtonCalcularTributoMensal;
	}

	public JButton getButtonVer() {
		if (jButtonVer == null) {
			jButtonVer = new JButton("Verificar Limite");
		}
		return jButtonVer;
	}

}