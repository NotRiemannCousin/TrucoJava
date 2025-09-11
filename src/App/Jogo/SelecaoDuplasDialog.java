package App.Jogo;

import Cadastro.Dupla;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class SelecaoDuplasDialog extends JDialog {
    private JList<Dupla> duplasList;
    private DefaultListModel<Dupla> duplasModel;
    private List<Dupla> duplasSelecionadas = new ArrayList<>();
    private List<Dupla> duplasDisponiveis;

    public SelecaoDuplasDialog(Frame parent, List<Dupla> duplas) {
        super(parent, "Selecionar Duplas", true);
        this.duplasDisponiveis = duplas;
        setSize(500, 400);
        setLocationRelativeTo(parent);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel listPanel = new JPanel(new BorderLayout());
        listPanel.add(new JLabel("Duplas Disponíveis"), BorderLayout.NORTH);
        duplasModel = new DefaultListModel<>();
        duplasDisponiveis.forEach(d -> duplasModel.addElement(d));
        duplasList = new JList<>(duplasModel);
        listPanel.add(new JScrollPane(duplasList), BorderLayout.CENTER);

        JButton selecionarButton = new JButton("Iniciar Jogo com Selecionadas");
        selecionarButton.addActionListener(e -> selecionarDuplas());
        panel.add(selecionarButton, BorderLayout.SOUTH);

        panel.add(listPanel, BorderLayout.CENTER);
        add(panel);
    }

    private void selecionarDuplas() {
        if (duplasList.getSelectedValuesList().size() == 2) {
            duplasSelecionadas.addAll(duplasList.getSelectedValuesList());
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Selecione exatamente 2 duplas.");
        }
    }

    public List<Dupla> getDuplasSelecionadas() {
        return duplasSelecionadas;
    }
}