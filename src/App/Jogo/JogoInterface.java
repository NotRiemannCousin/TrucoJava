package App.Jogo;

import Cadastro.Dupla;
import Cadastro.Jogador;
import Jogo.Carta;
import Jogo.Jogo;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class JogoInterface extends JDialog {
    private Jogo jogo;
    private Dupla dupla1, dupla2;
    private JLabel dupla1PontosLabel, dupla2PontosLabel, valorMaoLabel, jogadorAtualLabel;
    private JPanel maoJogadorPanel, mesaPanel;
    private JButton trucarButton, correrButton;
    private List<JButton> cardButtons = new ArrayList<>();

    public JogoInterface(Frame parent, Dupla d1, Dupla d2) {
        super(parent, "Jogo de Truco", true);
        this.dupla1 = d1;
        this.dupla2 = d2;
        this.jogo = new Jogo(dupla1, dupla2, this);

        setSize(800, 600);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        JPanel infoPanel = new JPanel(new FlowLayout());
        dupla1PontosLabel = new JLabel();
        dupla2PontosLabel = new JLabel();
        valorMaoLabel = new JLabel();
        jogadorAtualLabel = new JLabel();
        infoPanel.add(dupla1PontosLabel);
        infoPanel.add(dupla2PontosLabel);
        infoPanel.add(valorMaoLabel);
        infoPanel.add(jogadorAtualLabel);
        add(infoPanel, BorderLayout.NORTH);

        mesaPanel = new JPanel(new FlowLayout());
        add(mesaPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        maoJogadorPanel = new JPanel(new FlowLayout());
        bottomPanel.add(maoJogadorPanel, BorderLayout.CENTER);

        JPanel actionsPanel = new JPanel(new FlowLayout());
        trucarButton = new JButton("Truco");
        trucarButton.addActionListener(e -> jogo.trucar());
        correrButton = new JButton("Correr");
        correrButton.addActionListener(e -> jogo.correr());
        actionsPanel.add(trucarButton);
        actionsPanel.add(correrButton);
        bottomPanel.add(actionsPanel, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);

        jogo.iniciarNovaMao();
    }

    public void atualizarInterface() {
        Jogador jogadorAtual = jogo.getJogadorAtual();
        dupla1PontosLabel.setText(dupla1.getJogador1().getNome() + " & " + dupla1.getJogador2().getNome() + ": " + dupla1.getPontosJogo());
        dupla2PontosLabel.setText(dupla2.getJogador1().getNome() + " & " + dupla2.getJogador2().getNome() + ": " + dupla2.getPontosJogo());
        valorMaoLabel.setText("Valor da Mão: " + jogo.getValorMao());
        jogadorAtualLabel.setText("Vez de: " + jogadorAtual.getNome());

        maoJogadorPanel.removeAll();
        cardButtons.clear();
        for (Carta carta : jogadorAtual.mao) {
            JButton cardButton = new JButton(carta.toString());
            cardButton.addActionListener(new CardButtonListener(carta));
            maoJogadorPanel.add(cardButton);
            cardButtons.add(cardButton);
        }

        mesaPanel.removeAll();
        for (Carta carta : jogo.getCartasNaMesa()) {
            String naipe = carta.getNaipe().toString().toLowerCase();
            String valor = carta.getValor().toString().toLowerCase();
            
            mesaPanel.add(new JLabel(new ImageIcon(String.format("imgs/cartas/%s/%s.png", naipe, valor))));
        }

        boolean podeTrucar = jogo.getValorMao() < 12 && dupla1.getPontosJogo() < 11 && dupla2.getPontosJogo() < 11;
        trucarButton.setEnabled(podeTrucar);

        revalidate();
        repaint();
    }

    public void pedirRespostaTruco() {
        Object[] options = {"Aceitar", "Recusar", "Aumentar Aposta"};
        int n = JOptionPane.showOptionDialog(this,
                "A dupla adversária trucou! O que você faz?",
                "Truco!",
                JOptionPane.YES_NO_CANCEL_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[2]);
        if (n == 0) jogo.aceitarTruco();
        else if (n == 1) jogo.recusarTruco();
        else if (n == 2) jogo.trucar();
    }

    public void mostrarFimDeQueda(Dupla vencedora) {
        JOptionPane.showMessageDialog(this, "A dupla " + vencedora.getJogador1().getNome() + " e " + vencedora.getJogador2().getNome() + " venceu a queda!");
        dispose();
    }

    private class CardButtonListener implements ActionListener {
        private Carta carta;
        public CardButtonListener(Carta carta) {
            this.carta = carta;
        }
        @Override
        public void actionPerformed(ActionEvent e) {
            jogo.jogadorJogaCarta(carta);
        }
    }
}