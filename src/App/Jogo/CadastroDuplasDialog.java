package App.Jogo;

import Cadastro.Dupla;
import Cadastro.Jogador;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Vector;

public class CadastroDuplasDialog extends JDialog {
    private JList<String> jogadoresList;
    private DefaultListModel<String> jogadoresModel;
    private JList<String> duplasList;
    private DefaultListModel<String> duplasModel;
    private List<Jogador> jogadores;
    private List<Dupla> duplas;
    private Vector<Integer> jogadoresSelecionados = new Vector<>();

    public CadastroDuplasDialog(Frame parent, List<Jogador> jogadores, List<Dupla> duplas) {
        super(parent, "Cadastrar Duplas", true);
        this.jogadores = jogadores;
        this.duplas = duplas;
        setSize(600, 400);
        setLocationRelativeTo(parent);
        

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel leftPanel = new JPanel(new BorderLayout());
        jogadoresModel = new DefaultListModel<>();
        jogadoresList = new JList<>(jogadoresModel);
        
        for (Jogador j : jogadores)
            jogadoresModel.addElement(j.getNome());
        
        jogadoresList.addListSelectionListener(e -> {
            if (e.getValueIsAdjusting())
                return;

            int[] selecaoAtual = jogadoresList.getSelectedIndices();

            if (selecaoAtual.length > 2) {
                // Converte o Vector da última seleção válida para int[] e reverte a seleção na lista
                int[] selecaoAnterior = jogadoresSelecionados.stream()
                        .mapToInt(Integer::intValue)
                        .toArray();
                jogadoresList.setSelectedIndices(selecaoAnterior);
            } else {
                // A seleção atual é válida, então atualizamos nosso Vector
                jogadoresSelecionados.clear();
                for (int index : selecaoAtual) {
                    jogadoresSelecionados.add(index);
                }
            }
        });

        leftPanel.add(new JLabel("Jogadores Disponíveis"), BorderLayout.NORTH);
        leftPanel.add(new JScrollPane(jogadoresList), BorderLayout.CENTER);

        JPanel rightPanel = new JPanel(new BorderLayout());
        duplasModel = new DefaultListModel<>();
        duplasList = new JList<>(duplasModel);
        
        for (Dupla d : duplas)
            duplasModel.addElement(d.toString());
        
        rightPanel.add(new JLabel("Duplas Cadastradas"), BorderLayout.NORTH);
        rightPanel.add(new JScrollPane(duplasList), BorderLayout.CENTER);

        JPanel centerPanel = new JPanel(new FlowLayout());
        JButton addDuplaButton = new JButton("Adicionar Dupla");
        
//        addDuplaButton.setPreferredSize(new Dimension(100, 30));
        addDuplaButton.addActionListener(e -> adicionarDupla());
        centerPanel.add(addDuplaButton);

        panel.add(leftPanel, BorderLayout.WEST);
        panel.add(centerPanel, BorderLayout.CENTER);
        panel.add(rightPanel, BorderLayout.EAST);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton okButton = new JButton("OK");
        JButton removeButton = new JButton("Remover");
        
        
        okButton.addActionListener(e -> dispose());
        removeButton.addActionListener(e -> removerDupla());
        
        
        bottomPanel.add(removeButton);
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
    
    private void removerDupla() {
        int selectedIndex = duplasList.getSelectedIndex();
        
        if (selectedIndex == -1)
            return;
        
        duplas.remove(selectedIndex);
        duplasModel.remove(selectedIndex);
    }
}