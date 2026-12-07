package View;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.*;

public class TelaEdicao extends JInternalFrame {

	private static final long serialVersionUID = 1L;

	// Paineis: cada parte da tela fica em um painel separado
	private JPanel JPainelCampos, JPainelBotoes, JPainelMensagem, JPainelRodape;

	// Labels (os nomes e a quantidade dos campos mudam conforme o regime, por isso ficam em vetor)
	private JLabel[] JLabelCampos;
	private JLabel JLabelMensagem;

	// Campos de texto (um para cada nome recebido no construtor)
	private JTextField[] JTextFieldCampos;

	// Botoes
	private JButton jButtonSalvar;

	// Dados recebidos da consulta: nome de cada campo e o valor atual dele
	private String[] nomes;
	private String[] valores;

	public TelaEdicao(String regime, String[] nomes, String[] valores) {
		// título, redimensionar, fechar, maximizar, minimizar
		super("Editar Empresa - " + regime, true, true, true, true);
		this.nomes = nomes;
		this.valores = valores;
		this.setSize(700, 550);
		this.setDefaultCloseOperation(JInternalFrame.DISPOSE_ON_CLOSE); // a tela e criada de novo a cada edicao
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
			for (int i = 0; i < nomes.length; i++) {
				JPainelCampos.add(getLabelCampo(i));
				JPainelCampos.add(getJTextFieldCampo(i));
			}
		}
		return JPainelCampos;
	}

	// Painel dos botoes
	public JPanel getPainelBotoes() {
		if (JPainelBotoes == null) {
			JPainelBotoes = new JPanel();
			JPainelBotoes.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10)); // Faz os botões ficarem alinhados em uma linha
			JPainelBotoes.setBackground(Color.white);
			JPainelBotoes.add(getButtonSalvar());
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
			JLabelMensagem = new JLabel("Altere os dados e clique em Salvar Alterações.");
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

	// Label de um campo, na posicao i do vetor
	public JLabel getLabelCampo(int i) {
		if (JLabelCampos == null) {
			JLabelCampos = new JLabel[nomes.length];
		}
		if (JLabelCampos[i] == null) {
			JLabelCampos[i] = new JLabel(nomes[i] + ": ");
		}
		return JLabelCampos[i];
	}

	// Campo de texto de um campo, na posicao i do vetor (ja vem preenchido com o valor atual)
	public JTextField getJTextFieldCampo(int i) {
		if (JTextFieldCampos == null) {
			JTextFieldCampos = new JTextField[nomes.length];
		}
		if (JTextFieldCampos[i] == null) {
			JTextFieldCampos[i] = new JTextField(valores[i]);
		}
		return JTextFieldCampos[i];
	}

	// Todos os campos de texto, na mesma ordem dos nomes recebidos
	public JTextField[] getJTextFieldCampos() {
		for (int i = 0; i < nomes.length; i++) {
			getJTextFieldCampo(i);
		}
		return JTextFieldCampos;
	}

	public JButton getButtonSalvar() {
		if (jButtonSalvar == null) {
			jButtonSalvar = new JButton("Salvar Alterações");
		}
		return jButtonSalvar;
	}

}