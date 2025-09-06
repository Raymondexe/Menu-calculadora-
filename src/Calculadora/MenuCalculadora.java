package Calculadora;


import  javax.swing.JOptionPane;


public class MenuCalculadora {

	public static void main(String[] args) {
		// Menu interativo de uma calculadora
		
		
		double v1, v2, resultado;
		
		
		String[] opcoes = {"Soma", "Subtração", "Multiplicação", "Potenciação", "Raiz Quadrada", "Divisão"};
        
        int escolha = JOptionPane.showOptionDialog( null, "Olá, seja bem-vindo a calculadora! Clique em algum botão para efetuar cálculos", "Calculadora",JOptionPane.DEFAULT_OPTION,JOptionPane.INFORMATION_MESSAGE, null, opcoes, opcoes[0]
        );

        
        
        switch (escolha) {
        
        case 0: // Soma
            v1 = Double.parseDouble(JOptionPane.showInputDialog("Digite o primeiro valor:"));
            v2 = Double.parseDouble(JOptionPane.showInputDialog("Digite o segundo valor:"));
            resultado = (v1 + v2);
            JOptionPane.showMessageDialog(null, "Resultado da soma: " + resultado);
            break;

        case 1: // Subtração
            v1 = Double.parseDouble(JOptionPane.showInputDialog("Digite o primeiro valor:"));
            v2 = Double.parseDouble(JOptionPane.showInputDialog("Digite o segundo valor:"));
            resultado = (v1 - v2);
            JOptionPane.showMessageDialog(null, "Resultado da subtração: " + resultado);
            break;

        case 2: // Multiplicação
            v1 = Double.parseDouble(JOptionPane.showInputDialog("Digite o primeiro valor:"));
            v2 = Double.parseDouble(JOptionPane.showInputDialog("Digite o segundo valor:"));
            resultado = (v1 * v2);
            JOptionPane.showMessageDialog(null, "Resultado da multiplicação: " + resultado);
            break;

        case 3: // Potenciação
            v1 = Double.parseDouble(JOptionPane.showInputDialog("Digite a base:"));
            v2 = Double.parseDouble(JOptionPane.showInputDialog("Digite o expoente:"));
            resultado = Math.pow(v1, v2);
            JOptionPane.showMessageDialog(null, "Resultado da potenciação: " + resultado);
            break;

        case 4: // Raiz Quadrada
            v1 = Double.parseDouble(JOptionPane.showInputDialog("Digite o número:"));
            resultado = Math.sqrt(v1);
            JOptionPane.showMessageDialog(null, "Raiz quadrada de " + v1 + " é: " + resultado);
            break;
            
        case 5: // Divisão
            v1 = Double.parseDouble(JOptionPane.showInputDialog("Digite o número:"));
            v2 = Double.parseDouble(JOptionPane.showInputDialog("Digite o segundo número:"));
            
            if (v2 == 0) {
            	System.out.println("Impossível realizar a divisão!");
            }
            
            else {
            	resultado = (v1 - v2);
            	JOptionPane.showMessageDialog(null, "Resultado da divisão: " + resultado);
            }
            
            break;

        default:
            JOptionPane.showMessageDialog(null, "Saindo...");
    }

	}

}
