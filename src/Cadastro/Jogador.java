package Cadastro;

import Jogo.Carta;

import java.util.*;

public class Jogador {
    private String nome;
    private Dupla dupla;
    
    public ArrayList<Carta> mao = new ArrayList<>();
    
    public Jogador(String nome, Dupla dupla) {
        this.nome = nome;
        this.dupla = dupla;
    }
    
    public String getNome() {
        return this.nome;
    }

    public Dupla getDupla() {
        return this.dupla;
    }
    
    public void Jogar(Carta c) {
        if(!mao.contains(c))
            throw new IllegalArgumentException();
        
        mao.remove(c);
    }
}
