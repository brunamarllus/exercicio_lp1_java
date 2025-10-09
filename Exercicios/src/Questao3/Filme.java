package Questao3;

public class Filme {
    private String nome;
    private String genero;
    private int ano;
    private int duracao; // em minutos
    private double somaNotas = 0;
    private int qtdAvaliacoes = 0;

    // Construtor
    public Filme(String nome, String genero, int ano, int duracao) {
        this.nome = nome;
        this.genero = genero;
        this.ano = ano;
        this.duracao = duracao;
    }

    // Métodos Getters e Setters
    public String getNome() {
        return nome;
    }

    public String getGenero() {
        return genero;
    }

    public int getAno() {
        return ano;
    }

    public int getDuracao() {
        return duracao;
    }

    // Metodo 1: Exibir detalhes do filme
    public void exibirDetalhes() {
        System.out.println("\n====== DETALHES DO FILME ======");
        System.out.println("Nome: " + nome);
        System.out.println("Gênero: " + genero);
        System.out.println("Ano de lançamento: " + ano);
        System.out.println("Duração: " + duracao + " minutos");
        System.out.println("Média de avaliações: " + calcularMediaAvaliacoes());
    }

    // Metodo 2: Avaliar o filme
    public void avaliar(int nota) {
        if (nota >= 0 && nota <= 10) {
            somaNotas += nota;
            qtdAvaliacoes++;
            System.out.println("Avaliação registrada com sucesso!");
        } else {
            System.out.println("Nota inválida! Informe uma nota entre 0 e 10.");
        }
    }

    // Metodo 3: Calcular media das avaliaçoes
    public double calcularMediaAvaliacoes() {
        if (qtdAvaliacoes == 0) {
            return 0.0;
        }
        return somaNotas / qtdAvaliacoes;
    }
}

