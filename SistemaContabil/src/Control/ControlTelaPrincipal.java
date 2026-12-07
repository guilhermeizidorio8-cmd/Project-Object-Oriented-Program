package Control;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JInternalFrame;

import View.*;

public class ControlTelaPrincipal implements ActionListener {

	TelaPrincipal telaPrincipal;
	ControlTelaEmpresaMEI controlTelaEmpresaMei;
	ControlTelaEmpresaSimplesNacional controlTelaEmpresaSimplesNacional;
	ControlTelaEmpresaLucroPresumido controlTelaEmrpesaLucroPresumido;
	ControlTelaEmpresaLucroReal controlTelatelaLucroReal;
	ControlTelaConsulta controlTelaConsulta;

	public ControlTelaPrincipal() {
		telaPrincipal = new TelaPrincipal();
		addEventos();
	}

	private void addEventos() {
		telaPrincipal.getBotaoMei().addActionListener(this);
		telaPrincipal.getBotaoSimples().addActionListener(this);
		telaPrincipal.getBotaoPresumido().addActionListener(this);
		telaPrincipal.getBotaoReal().addActionListener(this);
		telaPrincipal.getBotaoConsulta().addActionListener(this);
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == telaPrincipal.getBotaoMei()) {
			if (controlTelaEmpresaMei == null) {
				controlTelaEmpresaMei = new ControlTelaEmpresaMEI();
			}
			abrir(controlTelaEmpresaMei.telaEmpresaMei);
		} else if (e.getSource() == telaPrincipal.getBotaoSimples()) {
			if (controlTelaEmpresaSimplesNacional == null) {
				controlTelaEmpresaSimplesNacional = new ControlTelaEmpresaSimplesNacional();
			}
			abrir(controlTelaEmpresaSimplesNacional.telaSimplesNacional);
		} else if (e.getSource() == telaPrincipal.getBotaoPresumido()) {
			if (controlTelaEmrpesaLucroPresumido == null) {
				controlTelaEmrpesaLucroPresumido = new ControlTelaEmpresaLucroPresumido();
			}
			abrir(controlTelaEmrpesaLucroPresumido.telaEmpresaLucroPresumido);
		} else if (e.getSource() == telaPrincipal.getBotaoReal()) {
			if (controlTelatelaLucroReal == null) {
				controlTelatelaLucroReal = new ControlTelaEmpresaLucroReal();
			}
			abrir(controlTelatelaLucroReal.telaEmpresaLucroReal);
		} else if (e.getSource() == telaPrincipal.getBotaoConsulta()) {
			if (controlTelaConsulta == null) {
				controlTelaConsulta = new ControlTelaConsulta();
			}
			abrir(controlTelaConsulta.telaConsulta);
		}
	}

	// Coloca a tela dentro do desktop (uma vez só) e a traz para a frente
	private void abrir(JInternalFrame tela) {
		if (tela.getParent() == null) {
			telaPrincipal.getDesktop().add(tela);
		}
		tela.setVisible(true);
		tela.toFront();
	}

	public static void main(String[] arg) {
		new ControlTelaPrincipal();
	}
}