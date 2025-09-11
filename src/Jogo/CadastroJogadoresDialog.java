package Jogo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class CadastroJogadoresDialog extends JDialog {
    private JTextField nomeField;
    private JList<String> jogadoresList;
    private DefaultListModel<String> listModel;
    private List<String> jogadores;

    public CadastroJogadoresDialog(Frame parent) {
        super(parent, "Cadastrar Jogadores", true);
        setSize(400, 300);
        setLocationRelativeTo(parent);

        jogadores = new ArrayList<>();

        JPanel panel = new JPanel(new BorderLayout());

        
        JPanel inputPanel = new JPanel(new FlowLayout());
        inputPanel.add(new JLabel("Nome do Jogador:"));
        nomeField = new JTextField(20);
        inputPanel.add(nomeField);
        JButton addButton = new JButton("Adicionar");
        addButton.addActionListener(e -> adicionarJogador());
        inputPanel.add(addButton);
        panel.add(inputPanel, BorderLayout.NORTH);

        
        listModel = new DefaultListModel<>();
        jogadoresList = new JList<>(listModel);
        JScrollPane scrollPane = new JScrollPane(jogadoresList);
        panel.add(scrollPane, BorderLayout.CENTER);

        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton okButton = new JButton("OK");
        okButton.addActionListener(e -> dispose());
        buttonPanel.add(okButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        add(panel);
    }

    private void adicionarJogador() {
        String nome = nomeField.getText().trim();
        if (!nome.isEmpty()) {
            jogadores.add(nome);
            listModel.addElement(nome);
            nomeField.setText("");
        }
    }
}