package App.Jogo;

import Cadastro.Jogador;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class CadastroJogadoresDialog extends JDialog {
    private final JTextField nomeField;
    private final DefaultListModel<String> listModel;
    private final List<Jogador> jogadores;
    private final JList<String> jogadoresList;

    public CadastroJogadoresDialog(Frame parent, List<Jogador> jogadores) {
        super(parent, "Cadastrar Jogadores", true);
        this.jogadores = jogadores;
        setSize(400, 400);
        setLocationRelativeTo(parent);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel inputPanel = new JPanel(new BorderLayout(5, 5));
        JLabel nomeLabel   = new JLabel("Nome do Jogador: ");
        nomeField         = new JTextField();
        JButton addButton = new JButton("Adicionar");
        
        
        addButton.addActionListener(e -> adicionarJogador());
        
        
        inputPanel.add(nomeLabel, BorderLayout.WEST);
        inputPanel.add(nomeField, BorderLayout.CENTER);
        inputPanel.add(addButton, BorderLayout.EAST);
        
        panel.add(inputPanel, BorderLayout.NORTH);

        listModel = new DefaultListModel<>();
        jogadoresList = new JList<>(listModel);
        JScrollPane scrollPane = new JScrollPane(jogadoresList);
        
        for (Jogador j : jogadores)
            listModel.addElement(j.getNome());

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton okButton = new JButton("OK");
        JButton removeButton = new JButton("Remover");
        
        removeButton.addActionListener(e -> removerJogador());
        okButton.addActionListener(e -> dispose());
        
        buttonPanel.add(removeButton);
        buttonPanel.add(okButton);
        
        panel.add(scrollPane, BorderLayout.CENTER); 
        panel.add(buttonPanel, BorderLayout.SOUTH);

        add(panel);
    }

    private void adicionarJogador() {
        String nome = nomeField.getText().trim();
        if (!nome.isEmpty()) {
            jogadores.add(new Jogador(nome));
            listModel.addElement(nome);
            nomeField.setText("");
        }
    }
    
    private void removerJogador() {
        int selectedIndex = jogadoresList.getSelectedIndex();
        
        if (selectedIndex == -1)
            return;
        
        jogadores.remove(selectedIndex);
        listModel.remove(selectedIndex);
    }
}