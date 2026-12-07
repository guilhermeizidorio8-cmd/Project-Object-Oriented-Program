package View;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class TelaConsulta extends JInternalFrame {

	private static final long serialVersionUID = 1L;

	// Paineis: cada parte da tela fica em um painel separado
	private JPanel JPainelFiltros, JPainelBotoes, JPainelMensagem, JPainelRodape;

	// Labels
	private JLabel JLabelCnpj, JLabelRazaoSocial, JLabelNomeFantasia, JLabelRegime, JLabelEstado, JLabelMunicipio,
	JLabelAtividadePrincipal, JLabelMensagem;

	// Campos de texto (usados como filtro da pesquisa)
	private JTextField JTextFieldCnpj, JTextFieldRazaoSocial, JTextFieldNomeFantasia, JTextFieldMunicipio,
	JTextFieldAtividadePrincipal;

	// Botoes
	private JButton jButtonLimpar, jButtonEditar, jButtonExcluir;

	// ComboBox
	private JComboBox<String> jComboBoxRegime, jComboBoxEstado;

	// Tabela (somente leitura: quem preenche e o controle, lendo os arquivos)
	private JTable jTableEmpresas;
	private JScrollPane JScrollPaneTabela;
	private DefaultTableModel modeloTabela;

	// Opcoes dos ComboBox e colunas da tabela
	private static String[] regimes = {
			"Todos", "Simples Nacional", "MEI", "Lucro Presumido", "Lucro Real"
	};
	private static String[] estados = {
			"Todos", "AC", "AL", "AP", "AM", "BA", "CE", "DF", "ES", "GO", "MA",
			"MT", "MS", "MG", "PA", "PB", "PR", "PE", "PI", "RJ",
			"RN", "RS", "RO", "RR", "SC", "SP", "SE", "TO"
	};
	private static String[] colunas = {
			"Registro", "Regime", "CNPJ", "Razão Social", "Nome Fantasia", "Município", "UF", "Atividade Principal"
	};


	public TelaConsulta() {
		// título, redimensionar, fechar, maximizar, minimizar
		super("Consulta de Empresas", true, true, true, true);
		this.setSize(1100, 600);
		this.setDefaultCloseOperation(JInternalFrame.HIDE_ON_CLOSE);
		this.setLayout(new BorderLayout(10, 10));
		this.add(getPainelFiltros(), BorderLayout.WEST);
		this.add(getScrollTabela(), BorderLayout.CENTER);
		this.add(getPainelRodape(), BorderLayout.SOUTH);
	}

	// Painel dos filtros: uma coluna (texto em cima e campo embaixo)
	public JPanel getPainelFiltros() {
		if (JPainelFiltros == null) {
			JPanel painelCampos = new JPanel();
			painelCampos.setLayout(new GridLayout(0, 1, 5, 2));
			painelCampos.setBackground(Color.white);
			painelCampos.add(getLabelCnpj());
			painelCampos.add(getJTextFieldCnpj());
			painelCampos.add(getLabelRazaoSocial());
			painelCampos.add(getJTextFieldRazaoSocial());
			painelCampos.add(getLabelNomeFantasia());
			painelCampos.add(getJTextFieldNomeFantasia());
			painelCampos.add(getLabelRegime());
			painelCampos.add(getjComboBoxRegime());
			painelCampos.add(getLabelEstado());
			painelCampos.add(getjComboBoxEstado());
			painelCampos.add(getLabelMunicipio());
			painelCampos.add(getJTextFieldMunicipio());
			painelCampos.add(getLabelAtividadePrincipal());
			painelCampos.add(getJTextFieldAtividadePrincipal());
			painelCampos.add(getButtonLimpar());

			// Os campos ficam grudados no topo, sem esticar ate o rodape
			JPainelFiltros = new JPanel();
			JPainelFiltros.setLayout(new BorderLayout());
			JPainelFiltros.setBackground(Color.white);
			JPainelFiltros.add(painelCampos, BorderLayout.NORTH);
		}
		return JPainelFiltros;
	}

	// Tabela com a barra de rolagem
	public JScrollPane getScrollTabela() {
		if (JScrollPaneTabela == null) {
			JScrollPaneTabela = new JScrollPane(getJTableEmpresas());
		}
		return JScrollPaneTabela;
	}

	// Painel dos botoes
	public JPanel getPainelBotoes() {
		if (JPainelBotoes == null) {
			JPainelBotoes = new JPanel();
			JPainelBotoes.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10)); // Faz os botões ficarem alinhados em uma linha
			JPainelBotoes.setBackground(Color.white);
			JPainelBotoes.add(getButtonEditar());
			JPainelBotoes.add(getButtonExcluir());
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
			JLabelMensagem = new JLabel("Use os filtros para pesquisar as empresas.");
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

	public JLabel getLabelRegime() {
		if (JLabelRegime == null) {
			JLabelRegime = new JLabel("Regime: ");
		}
		return JLabelRegime;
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

	public JTextField getJTextFieldCnpj() {
		if (JTextFieldCnpj == null) {
			JTextFieldCnpj = new JTextField(15);
		}
		return JTextFieldCnpj;
	}

	public JTextField getJTextFieldRazaoSocial() {
		if (JTextFieldRazaoSocial == null) {
			JTextFieldRazaoSocial = new JTextField(15);
		}
		return JTextFieldRazaoSocial;
	}

	public JTextField getJTextFieldNomeFantasia() {
		if (JTextFieldNomeFantasia == null) {
			JTextFieldNomeFantasia = new JTextField(15);
		}
		return JTextFieldNomeFantasia;
	}

	public JTextField getJTextFieldMunicipio() {
		if (JTextFieldMunicipio == null) {
			JTextFieldMunicipio = new JTextField(15);
		}
		return JTextFieldMunicipio;
	}

	public JTextField getJTextFieldAtividadePrincipal() {
		if (JTextFieldAtividadePrincipal == null) {
			JTextFieldAtividadePrincipal = new JTextField(15);
		}
		return JTextFieldAtividadePrincipal;
	}

	public JComboBox<String> getjComboBoxRegime() {
		if (jComboBoxRegime == null) {
			jComboBoxRegime = new JComboBox<>(regimes);
		}
		return jComboBoxRegime;
	}

	public JComboBox<String> getjComboBoxEstado() {
		if (jComboBoxEstado == null) {
			jComboBoxEstado = new JComboBox<>(estados);
		}
		return jComboBoxEstado;
	}

	public DefaultTableModel getModeloTabela() {
		if (modeloTabela == null) {
			modeloTabela = new DefaultTableModel(colunas, 0);
		}
		return modeloTabela;
	}

	public JTable getJTableEmpresas() {
		if (jTableEmpresas == null) {
			jTableEmpresas = new JTable(getModeloTabela());
			jTableEmpresas.setDefaultEditor(Object.class, null); 
			jTableEmpresas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		}
		return jTableEmpresas;
	}

	public JButton getButtonLimpar() {
		if (jButtonLimpar == null) {
			jButtonLimpar = new JButton("Limpar Filtros");
		}
		return jButtonLimpar;
	}

	public JButton getButtonEditar() {
		if (jButtonEditar == null) {
			jButtonEditar = new JButton("Abrir / Editar");
		}
		return jButtonEditar;
	}

	public JButton getButtonExcluir() {
		if (jButtonExcluir == null) {
			jButtonExcluir = new JButton("Excluir");
		}
		return jButtonExcluir;
	}

}