package messageDecoder;

import java.util.Scanner;

public class MessageDecoder {

	public static void main(String[] args) {
		
		//Variáveis
		int count = 0;
		String mensagem = "";
		
		Scanner scanner = new Scanner(System.in);
		
		//Pergunta (10 vezes número válido)
		while (count < 10) {
			System.out.print("Digite um número entre 1 e 7: ");
			int num = scanner.nextInt();
			
			// Decodificação (número para letra)
			switch(num) {
			case 1: mensagem += "D"; count++; break;
			case 2: mensagem += "W"; count++; break;
			case 3: mensagem += "E"; count++; break;
			case 4: mensagem += "L"; count++; break;
			case 5: mensagem += "H"; count++; break;
			case 6: mensagem += "O"; count++; break;
			case 7: mensagem += "R"; count++; break;
			//Erro ao escrever número invalido
			default:
				System.out.println("Número Inválido, Tente Novamente.");

			}
			
		}
		//Mensagem Decodificada
		System.out.println("Mensagem Decodificada: " + mensagem);
		
		//Encerra Programa
		scanner.close();
	}

}
