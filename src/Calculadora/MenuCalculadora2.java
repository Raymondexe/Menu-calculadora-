package Calculadora;

import java.util.Scanner;

public class MenuCalculadora2 {

	public static void main(String[] args) {
		// Menu Calculadora 2
		
		
		Scanner entradaDado = new Scanner(System.in);
		
		double v1, v2, soma, subtracao, multiplicacao, potenciacao, raiz, divisao;
		
		int decisao;
		String top;
		
		System.out.println("Seja bem-vindo à calculadora!");
		
		System.out.println(" | Soma, digite 1            |");
		System.out.println(" | Subtração, digite 2       | ");
		System.out.println(" | Multiplicação, digite 3   |");
		System.out.println(" | Potência, digite 4        |");
		System.out.println(" | Raiz, digite 5            |");
		System.out.println(" | Divisão, digite 6         |");
		
		
		decisao = entradaDado.nextInt();
		
		switch (decisao){
			case 1:
				System.out.println("Insira o valor 1:");
				v1 = entradaDado.nextDouble();
				System.out.println("Insira o valor 2:");
				v2 = entradaDado.nextDouble();
				soma = (v1+v2);
				System.out.println("O resultado da soma é: " + soma);
				break;
				
			case 2:
				System.out.println("Insira o valor 1:");
				v1 = entradaDado.nextDouble();
				System.out.println("Insira o valor 2:");
				v2 = entradaDado.nextDouble();
				subtracao = (v1-v2);
				System.out.println("O resultado da subtração é: " + subtracao);
				break;
				
			case 3:
				System.out.println("Insira o valor 1:");
				v1 = entradaDado.nextDouble();
				System.out.println("Insira o valor 2:");
				v2 = entradaDado.nextDouble();
				multiplicacao = (v1*v2);
				System.out.println("O resultado da multiplicação é: " + multiplicacao);
				break;
				
			case 4:
				System.out.println("Insira o valor da base:");
				v1 = entradaDado.nextDouble();
				System.out.println("Insira o valor do expoente:");
				v2 = entradaDado.nextDouble();
				potenciacao = (v1+v2);
				System.out.println("O resultado da potência é: " + potenciacao);
				break;
				
			case 5:
				System.out.println("Insira o valor 1:");
				v1 = entradaDado.nextDouble();
				
				if (v1 < 0) {
                    System.out.println("Erro: não é possível calcular raiz quadrada de número negativo!");
                } 
				
				else {
                    raiz= Math.sqrt(v1);
                    System.out.println("O resultado da soma é: " + raiz);
                }
				
				break;
				
				
			case 6:
				System.out.println("Insira o valor 1:");
				v1 = entradaDado.nextDouble();
				System.out.println("Insira o valor 2:");
				v2 = entradaDado.nextDouble();
				
				if (v2 == 0) {
					System.out.println("Não é possível dividir por 0");
				}
				
				else {
					divisao = (v1/v2);
					System.out.println("O resultado da divisão é: " + divisao);
				}
				
				break;
				
			

            case 0:
                System.out.println("Saindo...");
                break;

            default:
                System.out.println("Opção inválida! Tente novamente.");
				
		}
		

	}

}
