package View;
 
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.*;
 
public class TelaEmpresaMEI extends JInternalFrame  {
 
	private static final long serialVersionUID = 1L;
 
	// Paineis: cada parte da tela fica em um painel separado
	private JPanel JPainelCampos, JPainelBotoes, JPainelMensagem, JPainelRodape;
 
	// Labels
	private JLabel JLabelCnpj, JLabelRazaoSocial, JLabelNomeFantasia, JLabelEstado, JLabelMunicipio, JLabelOcupacaoPrincipal, JLabelOcupacaoSecundaria,
	JLabelFaturamentoAnual, JLabelFaturamentoMensal, JLabelDataDeAbertura, JLabelPossuiFuncionario, JLabelValorMensalDas, JLabelMensagem;
 
	// Campos de texto (JTextFieldValorMensalDas e somente leitura: quem calcula e a classe)
	private JTextField JTextFieldCnpj, JTextFieldRazaoSocial, JTextFieldNomeFantasia, JTextFieldMunicipio, JTextFieldFaturamentoAnual,
	JTextFieldFaturamentoMensal, JTextFieldDataDeAbertura, JTextFieldValorMensalDas;
 
	// Botoes
	private JButton jButtonCadastro, jButtonLimpar, jButtonCalcularDas, jButtonVer;
 
	// CheckBox (indicador de existencia de funcionario, ja que e um valor boolean)
	private JCheckBox jCheckBoxFuncionario;
 
	// ComboBox
	private JComboBox<String> jComboBoxEstado, jComboBoxOcupacaoPrincipal, jComboBoxOcupacaoSecundaria;
 
	// Opcoes dos ComboBox
	private static String[] estados = {
			"AC", "AL", "AP", "AM", "BA", "CE", "DF", "ES", "GO", "MA",
			"MT", "MS", "MG", "PA", "PB", "PR", "PE", "PI", "RJ",
			"RN", "RS", "RO", "RR", "SC", "SP", "SE", "TO"
	};
	private static String[] principal = {"Comercio", "Industria", "Servico"};
	private static String[] secundaria = {"Nenhuma", "Comercio", "Industria", "Servico"};
 
 
	public TelaEmpresaMEI() {
		// título, redimensionar, fechar, maximizar, minimizar
		super("Cadastro Empresa MEI", true, true, true, true);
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
			JPainelCampos.add(getLabelOcupacaoPrincipal());
			JPainelCampos.add(getjComboBoxOcupacaoPrincipal());
			JPainelCampos.add(getLabelOcupacaoSecundaria());
			JPainelCampos.add(getjComboBoxOcupacaoSecundaria());
			JPainelCampos.add(getLabelFaturamentoAnual());
			JPainelCampos.add(getJTextFieldFaturamentoAnual());
			JPainelCampos.add(getLabelFaturamentoMensal());
			JPainelCampos.add(getJTextFieldFaturamentoMensal());
			JPainelCampos.add(getLabelDataDeAbertura());
			JPainelCampos.add(getJTextFieldDataDeAbertura());
			JPainelCampos.add(getLabelPossuiFuncionario());
			JPainelCampos.add(getjCheckBoxFuncionario());
			JPainelCampos.add(getLabelValorMensalDas());
			JPainelCampos.add(getJTextFieldValorMensalDas());
		}
		return JPainelCampos;
	}
 
	// Painel dos botoes
	public JPanel getPainelBotoes() {
		if (JPainelBotoes == null) {
			JPainelBotoes = new JPanel();
			JPainelBotoes.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
			JPainelBotoes.setBackground(Color.white);
			JPainelBotoes.add(getButtonCadastro());
			JPainelBotoes.add(getButtonLimpar());
			JPainelBotoes.add(getButtonCalcularDas());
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
 
	public JLabel getLabelOcupacaoPrincipal() {
		if (JLabelOcupacaoPrincipal == null) {
			JLabelOcupacaoPrincipal = new JLabel("Ocupação Principal: ");
		}
		return JLabelOcupacaoPrincipal;
	}
 
	public JLabel getLabelOcupacaoSecundaria() {
		if (JLabelOcupacaoSecundaria == null) {
			JLabelOcupacaoSecundaria = new JLabel("Ocupação Secundária: ");
		}
		return JLabelOcupacaoSecundaria;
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
 
	public JLabel getLabelPossuiFuncionario() {
		if (JLabelPossuiFuncionario == null) {
			JLabelPossuiFuncionario = new JLabel("Possui Funcionário? ");
		}
		return JLabelPossuiFuncionario;
	}
 
	public JLabel getLabelValorMensalDas() {
		if (JLabelValorMensalDas == null) {
			JLabelValorMensalDas = new JLabel("Valor Mensal do DAS: ");
		}
		return JLabelValorMensalDas;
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
 
	public JTextField getJTextFieldValorMensalDas() {
		if (JTextFieldValorMensalDas == null) {
			JTextFieldValorMensalDas = new JTextField();
			JTextFieldValorMensalDas.setEditable(false);
		}
		return JTextFieldValorMensalDas;
	}
 
	public JComboBox<String> getjComboBoxEstado() {
		if (jComboBoxEstado == null) {
			jComboBoxEstado = new JComboBox<>(estados);
		}
		return jComboBoxEstado;
	}
 
	public JComboBox<String> getjComboBoxOcupacaoPrincipal() {
		if (jComboBoxOcupacaoPrincipal == null) {
			jComboBoxOcupacaoPrincipal = new JComboBox<>(principal);
		}
		return jComboBoxOcupacaoPrincipal;
	}
 
	public JComboBox<String> getjComboBoxOcupacaoSecundaria() {
		if (jComboBoxOcupacaoSecundaria == null) {
			jComboBoxOcupacaoSecundaria = new JComboBox<>(secundaria);
		}
		return jComboBoxOcupacaoSecundaria;
	}
 
	public JCheckBox getjCheckBoxFuncionario() {
		if (jCheckBoxFuncionario == null) {
			jCheckBoxFuncionario = new JCheckBox();
		}
		return jCheckBoxFuncionario;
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
 
	public JButton getButtonCalcularDas() {
		if (jButtonCalcularDas == null) {
			jButtonCalcularDas = new JButton("Calcular DAS");
		}
		return jButtonCalcularDas;
	}
 
	public JButton getButtonVer() {
		if (jButtonVer == null) {
			jButtonVer = new JButton("Verificar Limite");
		}
		return jButtonVer;
	}
 
}
 