package Cadastro;

import Jogo.Carta;

import java.util.ArrayList;

public class Jogador {
    private String nome;
    private Dupla dupla;
    public ArrayList<Carta> mao = new ArrayList<>();

    public Jogador(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return this.nome;
    }

    public void setDupla(Dupla dupla) {
        this.dupla = dupla;
    }

    public Dupla getDupla() {
        return this.dupla;
    }

    public void jogar(Carta c) {
        if (!mao.contains(c))
            throw new IllegalArgumentException();
        mao.remove(c);
    }
}