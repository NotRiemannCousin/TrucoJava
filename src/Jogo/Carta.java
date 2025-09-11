package Jogo;

public class Carta {
    public enum Naipe {
        ESPADAS,
        PAUS,
        OUROS,
        COPAS
    }
    
    public enum Valor {
        TRES,
        DOIS,
        AS,
        REI,
        VALETE,
        DAMA,
        SETE,
        SEIS,
        CINCO,
QUATRO
    }

    private Valor valor;
    private Naipe naipe;

    static final Carta[] manilhas = {
            new Carta(Valor.QUATRO, Naipe.PAUS),
            new Carta(Valor.SETE, Naipe.COPAS),
            new Carta(Valor.AS, Naipe.ESPADAS),
            new Carta(Valor.SETE, Naipe.OUROS)
    };

    public Carta(Valor valor, Naipe naipe) {
        this.valor = valor;
        this.naipe = naipe;
    }

    public Valor getValor() {
        return this.valor;
    }

    public Naipe getNaipe() {
        return this.naipe;
    }

    public boolean ehManilha() {
        for (Carta m : manilhas)
            if (this.equals(m))
                return true;
        return false;
    }

    public int getPrioridade() {
        for (int i = 0; i < manilhas.length; i++)
            if (this.equals(manilhas[i]))
                return i;
        return valor.ordinal() + manilhas.length;
    }

    public boolean equals(Carta c) {
        return this.getNaipe() == c.getNaipe() && this.getValor() == c.getValor();
    }

    @Override
    public String toString() {
        return valor + " de " + naipe;
    }
}