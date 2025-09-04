package Program;

import java.util.ArrayList;
import java.util.Scanner;

public class Sistema_De_Cadastro {

	public static void main(String[] args) {
		ArrayList<Aluno> list = new ArrayList<>();
		Scanner sc = new Scanner(System.in);

		System.out.print("Seja bem vindo ao SDCA (Sistema de Cadastro de Aluno )");
		System.out.println();
		System.out.println();
		int n;
		do {
		System.out.println("-------------------------------");	
		System.out.println("Escolha uma das opções a seguir:");
		System.out.println("1 - Cadastrar aluno");
		System.out.println("2 - Excluir aluno cadastrado");
		System.out.println("3 - Imprimir lista");
		System.out.println("4 - Encerrar sistema");
		System.out.println();

		System.out.print("Alternativa: ");
		n = sc.nextInt();
		System.out.println("------------------------------");

		switch (n) {

		case 1: {

			sc.nextLine();
			System.out.println("Me passe as seguintes informações:");
			System.out.println();

			System.out.print("Nome: ");
			String nome = sc.nextLine();
			System.out.print("CPF: ");
			String cpf = sc.nextLine();
			System.out.print("Idade: ");
			int idade = sc.nextInt();
			

			Aluno aluno = new Aluno(nome, cpf, idade);
			list.add(aluno);

			break;

		}

		case 2: {

			if (list.isEmpty()) {
				System.out.println("Nenhum aluno no cadastro");
			} else {
				sc.nextLine();
				System.out.print("Digite o nome do aluno que deseja excluir: ");
				String nomeExcluir = sc.nextLine();

				boolean encontrado = false;

				for (int i = 0; i < list.size(); i++) {
					if (list.get(i).getNome().equalsIgnoreCase(nomeExcluir)) {
						list.remove(i);
						System.out.println("Aluno " + nomeExcluir + " excluído com sucesso!");
						encontrado = true;
						break;
					}
				}

				if (!encontrado) {
					System.out.println("Aluno não encontrado.");
				}
			}
			break;
		}

		case 3: {

			if (list.isEmpty()) {

				System.out.println("Nenhum aluno na lista");

			} else {

				for (Aluno aluno : list) {
					System.out.println(aluno);
				}
			}

			break;
		}
		
		case 4: {
			
			System.out.println("Sistema encerrado");
			break;
		} 
		
		default : System.out.println("Alternativa não encontrada");
		
		} 
		
		} while(n!=4); 
				
		

			
		}

	}




