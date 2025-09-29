package view;

import javax.swing.JOptionPane;

import controller.telefoneController;
import fila.Fila;

public class Principal {

	public static void main(String[] args) {
		Fila<String> f = new Fila<>();
		telefoneController t = new telefoneController();
		String[] op = {"Inserir números", "Consultar chamadas", "Fim"};
		while(true) {
			 int menu =JOptionPane.showOptionDialog(null, "Escolha uma opcao", "Menu Principal", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, op, op[0]);
			 
			 switch(menu) {
			 	case 0:
			 		String num = JOptionPane.showInputDialog("Insira o número de telefone:");
			 		t.insereLigacao(f, num);
			 		break;
			 	case 1:
			 		t.consultaLigacoes(f);
			 		break;
			 	case 2:
			 		System.exit(0);
			 }
		}
	}

}
