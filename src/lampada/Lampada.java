package lampada;

public class Lampada {

    boolean ligada;
    String cor;

    // Construtor com lógica de atribuição
    public Lampada(boolean ligada, String cor) {
        this.ligada = ligada;
        this.cor = cor;
    }

    // Construtor com valor pré-definido
    public Lampada() {
        this.ligada = false;
        this.cor = "Branca";
    }

    // Construtor à escolha
    public Lampada(String cor) {
        this.cor = cor;
        this.ligada = true;
    }
}
