package view;

import controller.VetorController;

public class Principal {
	public static void main(String[] args) {
		VetorController vetor = new VetorController();
		
		int tamanho = vetor.recebeTamanhoVetor();
		int[] vt = new int[tamanho];
		
		vt = vetor.carregaVetor(vt);
		vetor.mostraInfos(vt);
		
	}
}
