package Cadastro;

public class Dupla {
    private Jogador jogador1;
    private Jogador jogador2;
    
    int pontosTurno = 0;
    int pontosJogo = 0;
    
    public Dupla(String jogador1, String jogador2){
        this.jogador1 = new Jogador(jogador1, this);
        this.jogador2 = new Jogador(jogador2, this);
    }
    
    public Jogador getJogador1() {
        return jogador1;
    }

    public Jogador getJogador2() {
        return jogador2;
    }
}