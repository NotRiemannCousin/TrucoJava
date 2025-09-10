package Jogo;

import java.util.*;

public class Jogo {
    ArrayList<Carta> cartas = new ArrayList<>();
    
    public Jogo() {
        for(Carta.Valor v : Carta.Valor.values())
            for(Carta.Naipe n : Carta.Naipe.values())
                cartas.add(new Carta(v, n));
    }
    
    public void embaralhar() {
        Collections.shuffle(cartas);
    }
}
