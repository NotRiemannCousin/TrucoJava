package Jogo;

import Cadastro.Dupla;
import Cadastro.Jogador;

import java.util.*;

public class Jogo {
    private ArrayList<Carta> baralho = new ArrayList<>();
    private Dupla dupla1;
    private Dupla dupla2;
    
    
    int jogadorIndex = 0;
    
    private Jogo() {
        for(Carta.Valor v : Carta.Valor.values())
            for(Carta.Naipe n : Carta.Naipe.values())
                baralho.add(new Carta(v, n));
    }
    
    
    public void embaralhar() {
        Collections.shuffle(baralho);
        
        dupla1.getJogador1().mao.addAll(baralho.subList(0, 3));
        dupla1.getJogador2().mao.addAll(baralho.subList(3, 6));
        dupla2.getJogador1().mao.addAll(baralho.subList(6, 9));
        dupla2.getJogador2().mao.addAll(baralho.subList(9, 12));
    }
    
    
    public Jogador jogadorAJogar() {
        return switch (jogadorIndex % 4) {
            case 0 -> dupla1.getJogador1();
            case 1 -> dupla1.getJogador2();
            case 2 -> dupla2.getJogador1();
            case 3 -> dupla2.getJogador2();
            default -> null;
        };
    }
}