package Jogo;

import App.Jogo.JogoInterface;
import Cadastro.Dupla;
import Cadastro.Jogador;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Jogo {

    private List<Carta> baralho = new ArrayList<>();
    private Dupla dupla1;
    private Dupla dupla2;
    private List<Jogador> jogadores = new ArrayList<>();
    private int jogadorInicial;
    private int jogadorAtual;
    private int valorMao;
    private List<Carta> cartasNaMesa = new ArrayList<>();
    private int[] vitoriasVaza = new int[2];
    private int vazaAtual;
    private JogoInterface jogoInterface;

    public Jogo(Dupla dupla1, Dupla dupla2, JogoInterface jogoInterface) {
        this.dupla1 = dupla1;
        this.dupla2 = dupla2;
        this.jogoInterface = jogoInterface;

        jogadores.add(dupla1.getJogador1());
        jogadores.add(dupla2.getJogador1());
        jogadores.add(dupla1.getJogador2());
        jogadores.add(dupla2.getJogador2());

        iniciarNovaQueda();
    }

    private void iniciarNovaQueda() {
        dupla1.zeraPontosJogo();
        dupla2.zeraPontosJogo();
        dupla1.incrementaQuedasJogadas();
        dupla2.incrementaQuedasJogadas();
        jogadorInicial = (int) (Math.random() * 4);
        iniciarNovaMao();
    }

    public void iniciarNovaMao() {
        criarBaralho();
        Collections.shuffle(baralho);
        distribuirCartas();

        vazaAtual = 1;
        valorMao = 1;
        vitoriasVaza[0] = 0;
        vitoriasVaza[1] = 0;
        cartasNaMesa.clear();

        jogadorAtual = jogadorInicial;
        jogadorInicial = (jogadorInicial + 1) % 4;

        jogoInterface.atualizarInterface();
    }

    private void criarBaralho() {
        baralho.clear();
        for (Carta.Valor v : Carta.Valor.values()) {
            for (Carta.Naipe n : Carta.Naipe.values()) {
                baralho.add(new Carta(v, n));
            }
        }
    }

    private void distribuirCartas() {
        for (Jogador j : jogadores) {
            j.mao.clear();
            j.mao.addAll(baralho.subList(0, 3));
            baralho.subList(0, 3).clear();
        }
    }

    public void jogadorJogaCarta(Carta carta) {
        Jogador jogador = getJogadorAtual();
        jogador.jogar(carta);
        cartasNaMesa.add(carta);

        if (cartasNaMesa.size() == 4) {
            determinarVencedorVaza();
        } else {
            proximoJogador();
        }
        jogoInterface.atualizarInterface();
    }

    private void determinarVencedorVaza() {
        int maiorPrioridade = -1;
        int jogadorVencedor = -1;
        boolean empate = false;

        int primeiroJogadorDaVaza = (jogadorAtual + 1) % 4;

        for (int i = 0; i < 4; i++) {
            int jogadorIndex = (primeiroJogadorDaVaza + i) % 4;
            Carta c = cartasNaMesa.get(i);
            if (c.getPrioridade() > maiorPrioridade) {
                maiorPrioridade = c.getPrioridade();
                jogadorVencedor = jogadorIndex;
                empate = false;
            } else if (c.getPrioridade() == maiorPrioridade) {
                empate = true;
            }
        }

        if (empate) {
            if (vazaAtual == 1) {
                vitoriasVaza[0] = -1;
                vitoriasVaza[1] = -1;
            }
        } else {
            if (jogadores.get(jogadorVencedor).getDupla() == dupla1) {
                vitoriasVaza[0]++;
            } else {
                vitoriasVaza[1]++;
            }
            jogadorAtual = jogadorVencedor;
        }

        cartasNaMesa.clear();
        vazaAtual++;

        if (verificarFimDeMao()) {
            finalizarMao();
        } else {
            jogoInterface.atualizarInterface();
        }
    }

    private boolean verificarFimDeMao() {
        if(vitoriasVaza[0] == 2 || vitoriasVaza[1] == 2) return true;
        if(vitoriasVaza[0] == 1 && vitoriasVaza[1] == -1) return true;
        if(vitoriasVaza[0] == -1 && vitoriasVaza[1] == 1) return true;
        if(vazaAtual > 3) return true;
        return false;
    }

    private void finalizarMao() {
        Dupla vencedora = null;

        if (vitoriasVaza[0] > vitoriasVaza[1]) {
            vencedora = dupla1;
        } else if (vitoriasVaza[1] > vitoriasVaza[0]) {
            vencedora = dupla2;
        } else {
            vencedora = jogadores.get(jogadorInicial).getDupla() == dupla1 ? dupla2 : dupla1;
        }

        vencedora.adicionaPontosJogo(valorMao);

        if (dupla1.getPontosJogo() >= 12 || dupla2.getPontosJogo() >= 12) {
            finalizarQueda(vencedora);
        } else {
            iniciarNovaMao();
        }
    }

    private void finalizarQueda(Dupla vencedora) {
        vencedora.incrementaQuedasGanhas();
        jogoInterface.mostrarFimDeQueda(vencedora);
    }

    public void trucar() {
        boolean maoDeDez = (getJogadorAtual().getDupla().getPontosJogo() == 10);
        if(maoDeDez){
            getJogadorAtual().getDupla().adicionaPontosJogo(-valorMao); // Perde os pontos
            finalizarMao();
            return;
        }

        if (valorMao == 1) valorMao = 3;
        else if (valorMao == 3) valorMao = 6;
        else if (valorMao == 6) valorMao = 9;
        else if (valorMao == 9) valorMao = 12;

        proximoJogador();
        jogoInterface.pedirRespostaTruco();
    }

    public void aceitarTruco() {
        proximoJogador();
        jogoInterface.atualizarInterface();
    }

    public void recusarTruco() {
        Dupla vencedora = getJogadorAtual().getDupla() == dupla1 ? dupla2 : dupla1;
        vencedora.adicionaPontosJogo(valorMao == 3 ? 1 : (valorMao == 6 ? 3 : (valorMao == 9 ? 6 : 9)));
        iniciarNovaMao();
    }

    public void correr() {
        Dupla vencedora = getJogadorAtual().getDupla() == dupla1 ? dupla2 : dupla1;
        vencedora.adicionaPontosJogo(1);
        iniciarNovaMao();
    }

    private void proximoJogador() {
        jogadorAtual = (jogadorAtual + 1) % 4;
    }

    public Jogador getJogadorAtual() {
        return jogadores.get(jogadorAtual);
    }

    public Dupla getDupla1() { return dupla1; }
    public Dupla getDupla2() { return dupla2; }
    public int getValorMao() { return valorMao; }
    public List<Carta> getCartasNaMesa() { return cartasNaMesa; }
}