import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class SelecaoDuplasDialog extends JDialog {
    private JList<String> duplasList;
    private DefaultListModel<String> duplasModel;
    private List<String> duplasSelecionadas;
    private JTextField pontosDupla1Field;
    private JTextField pontosDupla2Field;

    public SelecaoDuplasDialog(Frame parent) {
        super(parent, "Selecionar Duplas", true);
        setSize(500, 400);
        setLocationRelativeTo(parent);

        List<String> duplas = new ArrayList<>();
        
        duplas.add("Dupla 1 - Jogos: 0, Ganhos: 0");
        duplas.add("Dupla 2 - Jogos: 0, Ganhos: 0");

        duplasSelecionadas = new ArrayList<>();

        JPanel panel = new JPanel(new BorderLayout());

        
        JPanel listPanel = new JPanel(new BorderLayout());
        listPanel.add(new JLabel("Duplas Disponíveis"), BorderLayout.NORTH);
        duplasModel = new DefaultListModel<>();
        for (String d : duplas) {
            duplasModel.addElement(d);
        }
        duplasList = new JList<>(duplasModel);
        duplasList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        listPanel.add(new JScrollPane(duplasList), BorderLayout.CENTER);

        JButton selecionarButton = new JButton("Selecionar para Jogo");
        selecionarButton.addActionListener(e -> selecionarDuplas());
        listPanel.add(selecionarButton, BorderLayout.SOUTH);

        panel.add(listPanel, BorderLayout.WEST);

        
        JPanel pontosPanel = new JPanel(new GridLayout(3, 2));
        pontosPanel.add(new JLabel("Pontos Dupla 1:"));
        pontosDupla1Field = new JTextField("0");
        pontosPanel.add(pontosDupla1Field);
        pontosPanel.add(new JLabel("Pontos Dupla 2:"));
        pontosDupla2Field = new JTextField("0");
        pontosPanel.add(pontosDupla2Field);
        JButton iniciarButton = new JButton("Iniciar Jogo");
        iniciarButton.addActionListener(e -> iniciarJogo());
        pontosPanel.add(iniciarButton);

        panel.add(pontosPanel, BorderLayout.CENTER);

       
        JPanel bottomPanel = new JPanel(new FlowLayout());
        JButton okButton = new JButton("OK");
        okButton.addActionListener(e -> dispose());
        bottomPanel.add(okButton);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        add(panel);
    }

    private void selecionarDuplas() {
        List<String> selected = duplasList.getSelectedValuesList();
        if (selected.size() == 2) {
            duplasSelecionadas.clear();
            duplasSelecionadas.addAll(selected);
            JOptionPane.showMessageDialog(this, "Duplas selecionadas: " + selected.get(0) + " vs " + selected.get(1));
        }
    }

    private void iniciarJogo() {
        if (duplasSelecionadas.size() == 2) {
            // Simulate initializing points
            JOptionPane.showMessageDialog(this, "Jogo iniciado com pontos: Dupla1 - " + pontosDupla1Field.getText() + ", Dupla2 - " + pontosDupla2Field.getText());
        }
    }
}