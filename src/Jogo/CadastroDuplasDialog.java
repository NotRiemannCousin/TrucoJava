import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class CadastroDuplasDialog extends JDialog {
    private JList<String> jogadoresList;
    private DefaultListModel<String> jogadoresModel;
    private JList<String> duplasList;
    private DefaultListModel<String> duplasModel;
    private List<String> jogadores;
    private List<String> duplas;

    public CadastroDuplasDialog(Frame parent) {
        super(parent, "Cadastrar Duplas", true);
        setSize(500, 400);
        setLocationRelativeTo(parent);

        jogadores = new ArrayList<>();
        
        jogadores.add("Jogador 1");
        jogadores.add("Jogador 2");
        jogadores.add("Jogador 3");
        jogadores.add("Jogador 4");

        duplas = new ArrayList<>();

        JPanel panel = new JPanel(new BorderLayout());

        
        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.add(new JLabel("Jogadores Disponíveis"), BorderLayout.NORTH);
        jogadoresModel = new DefaultListModel<>();
        for (String j : jogadores) {
            jogadoresModel.addElement(j);
        }
        jogadoresList = new JList<>(jogadoresModel);
        leftPanel.add(new JScrollPane(jogadoresList), BorderLayout.CENTER);

        
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.add(new JLabel("Duplas Cadastradas"), BorderLayout.NORTH);
        duplasModel = new DefaultListModel<>();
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
        List<String> selected = jogadoresList.getSelectedValuesList();
        if (selected.size() == 2) {
            String dupla = selected.get(0) + " e " + selected.get(1);
            duplas.add(dupla);
            duplasModel.addElement(dupla + " - Jogos: 0, Ganhos: 0");
        }
    }
}