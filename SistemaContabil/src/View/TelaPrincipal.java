package View;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.GridLayout;

import javax.swing.*;

public class TelaPrincipal extends JFrame {

	private static final long serialVersionUID = 1L;

	// Paineis: titulo em cima, botoes centralizados no meio
	private JPanel painelTextos, painelCentro, painelBotaos;
	
	private JLabel JLabelCadastro, JLabelFerramentas;

	// Textos da tela
	private JLabel textTitulo, textInstrucao;

	// Um botao para cada tela de cadastro
	private JButton botaoMei, botaoSimples, botaoReal, botaoPresumido, botaoConsulta;	

	private JDesktopPane desktop;
	
	
	public TelaPrincipal() {
		super("Sistema Contábil");
		this.setSize(1400, 1050);
		this.setLocationRelativeTo(null);
		this.setExtendedState(JFrame.MAXIMIZED_BOTH);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLayout(new BorderLayout(10, 10));
		this.add(getPainelTextos(), BorderLayout.NORTH);
		this.add(getPainelCentro(), BorderLayout.WEST);   // botões na lateral
		this.add(getDesktop(), BorderLayout.CENTER);      // área das telas internas
		this.setVisible(true);
	}
	public JDesktopPane getDesktop() {
		if (desktop == null) {
			desktop = new JDesktopPane();
		}
		return desktop;
	}

	public JPanel getPainelTextos() {
		if (painelTextos == null) {
			painelTextos = new JPanel();
			painelTextos.setLayout(new GridLayout(2, 1, 0, 5));
			painelTextos.setBackground(Color.white);
			painelTextos.setBorder(BorderFactory.createEmptyBorder(20, 10, 10, 10));
			painelTextos.add(getTextTitulo());
			painelTextos.add(getTextInstrucao());
		}
		return painelTextos;
	}


	public JPanel getPainelCentro() {
		if (painelCentro == null) {
			painelCentro = new JPanel();
			painelCentro.setLayout(new GridBagLayout());
			painelCentro.setBackground(Color.white);
			painelCentro.add(getPainelBotaos());
		}
		return painelCentro;
	}

	public JPanel getPainelBotaos() {
		if (painelBotaos == null) {
			painelBotaos = new JPanel();
			painelBotaos.setLayout(new GridLayout(0, 1, 0, 15));
			painelBotaos.setBackground(Color.white);
			painelBotaos.add(getJLabelCadastro());
			painelBotaos.add(getBotaoMei());
			painelBotaos.add(getBotaoSimples());
			painelBotaos.add(getBotaoPresumido());
			painelBotaos.add(getBotaoReal());
			painelBotaos.add(getJLabelFerramentas());
			painelBotaos.add(getBotaoConsulta());
		}
		return painelBotaos;
	}

	public JLabel getTextTitulo() {
		if (textTitulo == null) {
			textTitulo = new JLabel("Sistema Contábil", SwingConstants.CENTER);
			textTitulo.setFont(new Font("Arial", Font.BOLD, 35));
		}
		return textTitulo;
	}

	public JLabel getTextInstrucao() {
		if (textInstrucao == null) {
			textInstrucao = new JLabel("Escolha o tipo de empresa que deseja cadastrar:", SwingConstants.CENTER);
		}
		return textInstrucao;
	}

	public JButton getBotaoMei() {
		if (botaoMei == null) {
			botaoMei = new JButton("Empresa MEI");
			//botaoMei.setPreferredSize(new Dimension(280, 50));
		}
		return botaoMei;
	}

	public JButton getBotaoSimples() {
		if (botaoSimples == null) {
			botaoSimples = new JButton("Empresa Simples Nacional");
			//botaoSimples.setPreferredSize(new Dimension(280, 50));
		}
		return botaoSimples;
	}

	public JButton getBotaoPresumido() {
		if (botaoPresumido == null) {
			botaoPresumido = new JButton("Empresa Lucro Presumido");
			//botaoPresumido.setPreferredSize(new Dimension(280, 50));
		}
		return botaoPresumido;
	}

	public JButton getBotaoReal() {
		if (botaoReal == null) {
			botaoReal = new JButton("Empresa Lucro Real");
			botaoReal.setPreferredSize(new Dimension(280, 50));
		}
		return botaoReal;
	}	

	public JButton getBotaoConsulta() {
		if(botaoConsulta == null) {
			botaoConsulta = new JButton("Consulta");
		}
		return botaoConsulta;
	}

	public JLabel getJLabelCadastro() {
		if(JLabelCadastro == null) {
			JLabelCadastro = new JLabel("Cadastro", SwingConstants.CENTER);
			JLabelCadastro.setFont(new Font("Arial", Font.BOLD, 15));
		}
		return JLabelCadastro;
	}
	
	public JLabel getJLabelFerramentas() {
		if(JLabelFerramentas == null) {
			JLabelFerramentas = new JLabel("Ferramentas", SwingConstants.CENTER);
			JLabelFerramentas.setFont(new Font("Arial", Font.BOLD, 15));
		}
		return JLabelFerramentas;
	}

}
