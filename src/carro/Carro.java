package carro;

public class Carro {

    String modelo;
    int ano;

    // Construtor com lógica de atribuição
    public Carro(String modelo, int ano) {
        this.modelo = modelo;
        this.ano = ano;
    }

    // Construtor com valor pré-definido
    public Carro() {
        this.modelo = "Fusca";
        this.ano = 1970;
    }

    // Construtor à escolha
    public Carro(String modelo) {
        this.modelo = modelo;
        this.ano = 2024;
    }
}
