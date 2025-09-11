package App;

import Cadastro.Dupla;
import Cadastro.Jogador;
import App.Jogo.CadastroDuplasDialog;
import App.Jogo.CadastroJogadoresDialog;
import App.Jogo.JogoInterface;
import App.Jogo.SelecaoDuplasDialog;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TrucoGUI().setVisible(true));
    }
}

class TrucoGUI extends JFrame {
    private List<Jogador> jogadoresCadastrados = new ArrayList<>();
    private List<Dupla> duplasCadastradas = new ArrayList<>();

    public TrucoGUI() {
        
        // adiciona AiKath, KG, Karin Gulin e King Goblin
        jogadoresCadastrados.add(new Jogador("AiKath"));
        jogadoresCadastrados.add(new Jogador("KG"));
        jogadoresCadastrados.add(new Jogador("Karin Gulin"));
        jogadoresCadastrados.add(new Jogador("King Goblin"));
        
        setTitle("Jogo de Truco");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JMenuBar menuBar = new JMenuBar();
        setJMenuBar(menuBar);

        JMenu menuCadastro = new JMenu("Cadastro");
        menuBar.add(menuCadastro);

        JMenuItem menuItemCadastrarJogadores = new JMenuItem("Cadastrar Jogadores");
        menuItemCadastrarJogadores.addActionListener(e -> abrirCadastroJogadores());
        menuCadastro.add(menuItemCadastrarJogadores);

        JMenuItem menuItemCadastrarDuplas = new JMenuItem("Cadastrar Duplas");
        menuItemCadastrarDuplas.addActionListener(e -> abrirCadastroDuplas());
        menuCadastro.add(menuItemCadastrarDuplas);

        JMenu menuJogo = new JMenu("Jogo");
        menuBar.add(menuJogo);

        JMenuItem menuItemSelecionarDuplas = new JMenuItem("Selecionar Duplas");
        menuItemSelecionarDuplas.addActionListener(e -> abrirSelecaoDuplas());
        menuJogo.add(menuItemSelecionarDuplas);

        JPanel mainPanel = new JPanel(new BorderLayout());
        JLabel label = new JLabel("Bem-vindo ao Jogo de Truco!", SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 24));
        mainPanel.add(label, BorderLayout.CENTER);
        add(mainPanel);
    }

    private void abrirCadastroJogadores() {
        CadastroJogadoresDialog dialog = new CadastroJogadoresDialog(this, jogadoresCadastrados);
        dialog.setVisible(true);
    }

    private void abrirCadastroDuplas() {
        CadastroDuplasDialog dialog = new CadastroDuplasDialog(this, jogadoresCadastrados, duplasCadastradas);
        dialog.setVisible(true);
    }

    private void abrirSelecaoDuplas() {
        SelecaoDuplasDialog dialog = new SelecaoDuplasDialog(this, duplasCadastradas);
        dialog.setVisible(true);
        if (dialog.getDuplasSelecionadas().size() == 2) {
            abrirJogo(dialog.getDuplasSelecionadas().get(0), dialog.getDuplasSelecionadas().get(1));
        }
    }

    private void abrirJogo(Dupla d1, Dupla d2) {
        new JogoInterface(this, d1, d2).setVisible(true);
    }
}