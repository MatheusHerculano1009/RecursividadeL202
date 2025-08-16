//2. Criar uma função recursiva que receba o dividendo e o divisor de uma operação de divisão e, por
//subtrações, exiba o resto da divisão. Os números de entrada devem ser números inteiros.

package view;

import javax.swing.JOptionPane;
import controller.RecursividadeL202Controller;

public class RecursividadeL202View {

	public static void main(String[] args) {
		
		RecursividadeL202Controller m = new RecursividadeL202Controller();
		int dividendo = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor do dividendo: "));
		int divisor = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor do divisor: "));
		while (divisor == 0) {
			JOptionPane.showMessageDialog(null, "Não é possível dividir por 0!");
			divisor = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor do divisor: "));

		}
		JOptionPane.showMessageDialog(null, "O resto da divisão é " +m.Divisao(dividendo, divisor));
		

	}

}
