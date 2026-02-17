package controller;

import javax.swing.JOptionPane;

public class VetorController {
	
	public int recebeTamanhoVetor() {
		int tamanho;
		do {
		tamanho = Integer.parseInt(
				JOptionPane.showInputDialog("Digite o tamanho do vetor a ser criado: "));
		} while (tamanho >100 || tamanho <0);
		return tamanho;
	}
	
	public int[] carregaVetor(int[] vt) {
		
		int tamanho = vt.length;
		for (int i = 0; i<tamanho; i++) {
			vt[i]= Integer.parseInt(
					JOptionPane.showInputDialog("Digite o valor do índice " +i +" : "));
		}
		
		return vt;
	}
	
	public void mostraInfos(int[] vt) {
		for (int num : vt) {
			
			if (num%2 != 0) {
				System.out.println("O número " +num +" é ímpar.");
			}
			
			else if (num%10 == 0) {
				System.out.println("O número " +num +" é par e multiplo de 10.");
			}
			
		}
	}
}
