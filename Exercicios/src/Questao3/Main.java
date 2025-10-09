package Questao3;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Filme filme = null;
        int opcao;

        do {
            System.out.println("\n======= PLATAFORMA DE STREAMING =======");
            System.out.println("1 - Cadastrar título");
            System.out.println("2 - Exibir detalhes do título");
            System.out.println("3 - Avaliar título");
            System.out.println("4 - Calcular e exibir média das avaliações");
            System.out.println("0 - Encerrar programa");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); // limpar buffer

            switch (opcao) {
                case 1:
                    System.out.print("Informe o nome do filme: ");
                    String nome = sc.nextLine();
                    System.out.print("Informe o gênero: ");
                    String genero = sc.nextLine();
                    System.out.print("Informe o ano de lançamento: ");
                    int ano = sc.nextInt();
                    System.out.print("Informe a duração (em minutos): ");
                    int duracao = sc.nextInt();

                    filme = new Filme(nome, genero, ano, duracao);
                    System.out.println("Filme cadastrado com sucesso!");
                    break;

                case 2:
                    if (filme != null) {
                        filme.exibirDetalhes();
                    } else {
                        System.out.println("Nenhum filme cadastrado ainda!");
                    }
                    break;

                case 3:
                    if (filme != null) {
                        System.out.print("Informe sua nota (0 a 10): ");
                        int nota = sc.nextInt();
                        filme.avaliar(nota);
                    } else {
                        System.out.println("Cadastre um filme antes de avaliar!");
                    }
                    break;

                case 4:
                    if (filme != null) {
                        System.out.println("Média das avaliações: " + filme.calcularMediaAvaliacoes());
                    } else {
                        System.out.println("Nenhum filme cadastrado ainda!");
                    }
                    break;

                case 0:
                    System.out.println("Encerrando o programa... Até logo!");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }

        } while (opcao != 0);

        sc.close();
    }
}

