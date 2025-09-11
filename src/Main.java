//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TrucoGUI().setVisible(true);
        });
    }
}

class TrucoGUI extends JFrame {
    public TrucoGUI() {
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

        JMenuItem menuItemIniciarJogo = new JMenuItem("Iniciar Jogo");
        menuItemIniciarJogo.addActionListener(e -> abrirJogo());
        menuJogo.add(menuItemIniciarJogo);


        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        JLabel label = new JLabel("Bem-vindo ao Jogo de Truco!", SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 24));
        mainPanel.add(label, BorderLayout.CENTER);
        add(mainPanel);
    }

private void abrirCadastroJogadores() {
        new CadastroJogadoresDialog(this).setVisible(true);
    }

    private void abrirCadastroDuplas() {
        new CadastroDuplasDialog(this).setVisible(true);
    }

    private void abrirSelecaoDuplas() {
        new SelecaoDuplasDialog(this).setVisible(true);
    }

    private void abrirJogo() {
        new JogoInterface(this).setVisible(tr