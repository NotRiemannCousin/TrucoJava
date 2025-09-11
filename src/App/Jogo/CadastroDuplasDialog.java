package App.Jogo;

import Cadastro.Dupla;
import Cadastro.Jogador;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class CadastroDuplasDialog extends JDialog {
    private JList<String> jogadoresList;
    private DefaultListModel<String> jogadoresModel;
    private JList<String> duplasList;
    private DefaultListModel<String> duplasModel;
    private List<Jogador> jogadores;
    private List<Dupla> duplas;

    public CadastroDuplasDialog(Frame parent, List<Jogador> jogadores, List<Dupla> duplas) {
        super(parent, "Cadastrar Duplas", true);
        this.jogadores = jogadores;
        this.duplas = duplas;
        setSize(500, 400);
        setLocationRelativeTo(parent);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.add(new JLabel("Jogadores Disponíveis"), BorderLayout.NORTH);
        jogadoresModel = new DefaultListModel<>();
        for (Jogador j : jogadores) {
            jogadoresModel.addElement(j.getNome());
        }
        jogadoresList = new JList<>(jogadoresModel);
        leftPanel.add(new JScrollPane(jogadoresList), BorderLayout.CENTER);

        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.add(new JLabel("Duplas Cadastradas"), BorderLayout.NORTH);
        duplasModel = new DefaultListModel<>();
        duplas.forEach(d -> duplasModel.addElement(d.toString()));
        duplasList = new JList<>(duplasModel);
        rightPanel.add(new JScrollPane(duplasList), BorderLayout.CENTER);

        JPanel centerPanel = new JPanel(new FlowLayout());
        JButton addDuplaButton = new JButton("Adicionar Dupla");
        addDuplaButton.addActionListener(e -> adicionarDupla());
        centerPanel.add(addDuplaButton);

        panel.add(leftPanel, BorderLayout.WEST);
        panel.add(centerPanel, BorderLayout.CENTER);
        panel.add(rightPanel, BorderLayout.EAST);

        JPanel bottomPanel = new JPanel(new FlowLayout());
        JButton okButton = new JButton("OK");
        okButton.addActionListener(e -> dispose());
        bottomPanel.add(okButton);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        add(panel);
    }

    private void adicionarDupla() {
        int[] selectedIndices = jogadoresList.getSelectedIndices();
        if (selectedIndices.length == 2) {
            Jogador j1 = jogadores.get(selectedIndices[0]);
            Jogador j2 = jogadores.get(selectedIndices[1]);
            Dupla novaDupla = new Dupla(j1, j2);
            duplas.add(novaDupla);
            duplasModel.addElement(novaDupla.toString());
        } else {
            JOptionPane.showMessageDialog(this, "Selecione exatamente 2 jogadores.");
        }
    }
}