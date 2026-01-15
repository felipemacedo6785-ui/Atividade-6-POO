package aluno;

public class Aluno {

    String nome;
    double media;

    // Construtor com lógica de atribuição
    public Aluno(String nome, double media) {
        this.nome = nome;
        this.media = media;
    }

    // Construtor com valor pré-definido
    public Aluno() {
        this.nome = "Aluno Padrão";
        this.media = 6.0;
    }

    // Construtor à escolha
    public Aluno(String nome) {
        this.nome = nome;
        this.media = 0.0;
    }
}
