package main;

import carro.Carro;
import lampada.Lampada;
import aluno.Aluno;

public class Principal {

    public static void main(String[] args) {

        // Carro
        Carro c1 = new Carro("Gol", 2015);
        Carro c2 = new Carro();
        Carro c3 = new Carro("Civic");

        // Lâmpada
        Lampada l1 = new Lampada(true, "Amarela");
        Lampada l2 = new Lampada();
        Lampada l3 = new Lampada("Azul");

        // Aluno
        Aluno a1 = new Aluno("Felipe", 8.5);
        Aluno a2 = new Aluno();
        Aluno a3 = new Aluno("João");
    }
}
