package Cadastro;

public class Dupla {
    private Jogador jogador1;
    private Jogador jogador2;
    private int quedasJogadas = 0;
    private int quedasGanhas = 0;
    private int pontosJogo = 0;

    public Dupla(Jogador jogador1, Jogador jogador2) {
        this.jogador1 = jogador1;
        this.jogador2 = jogador2;
        jogador1.setDupla(this);
        jogador2.setDupla(this);
    }

    public Jogador getJogador1() {
        return jogador1;
    }

    public Jogador getJogador2() {
        return jogador2;
    }

    public int getPontosJogo() {
        return pontosJogo;
    }

    public void adicionaPontosJogo(int pontos) {
        this.pontosJogo += pontos;
    }

    public void zeraPontosJogo() {
        this.pontosJogo = 0;
    }

    public void incrementaQuedasJogadas() {
        this.quedasJogadas++;
    }

    public void incrementaQuedasGanhas() {
        this.quedasGanhas++;
    }

    @Override
    public String toString() {
        return jogador1.getNome() + " e " + jogador2.getNome() + " - Jogos: " + quedasJogadas + ", Ganhos: " + quedasGanhas;
    }
}