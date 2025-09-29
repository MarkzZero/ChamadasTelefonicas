package controller;

import fila.Fila;

public class telefoneController {

	public telefoneController() {}
	
	public void insereLigacao(Fila<String> f, String numeroTelefone) {
		f.Insert(numeroTelefone);
	}
	
	public void consultaLigacoes(Fila<String> f) {
		if(f.isEmpty()) {
			System.out.println("Não há ligações!");
		}
		while(!f.isEmpty()) {
			try {
				String num = f.remove();
				System.out.println(num);
			}catch(Exception e) {
				System.err.println(e.getMessage());
			}
		}
	}

}
