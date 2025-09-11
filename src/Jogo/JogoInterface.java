import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JogoInterface extends JDialog {
    public JogoInterface(Frame parent) {
        super(parent, "Jogo de Truco", true);
        setSize(800, 600);
        setLocationRelativeTo(parent);

        JPanel panel = new JPanel(new BorderLayout());

        // Top Panel - Info
        JPanel infoPanel = new JPanel(new FlowLayout());
        infoPanel.add(new JLabel("Dupla 1: 0 pontos"));
        infoPanel.add(new JLabel("Dupla 2: 0 pontos"));
        infoPanel.add(new JLabel("Valor da Mão: 1"));
        panel.add(infoPanel, BorderLayout.NORTH);

        // Center Panel - Cards
        JPanel cardsPanel = new JPanel(new GridLayout(4, 3));
        for (int i = 0; i < 12; i++) {
            JButton cardButton = new JButton("Carta " + (i + 1));
            cardButton.addActionListener(e -> JOptionPane.showMessageDialog(this, "Carta selecionada"));
            cardsPanel.add(cardButton);
        }
        panel.add(cardsPanel, BorderLayout.CENTER);

        // Bottom Panel - Actions
        JPanel actionsPanel = new JPanel(new FlowLayout());
        JButton descartarButton = new JButton("Descartar");
        descartarButton.addActionListener(e -> JOptionPane.showMessageDialog(this, "Descartar"));
        actionsPanel.add(descartarButton);

        JButton trucarButton = new JButton("Trucar");
        trucarButton.addActionListener(e -> JOptionPane.showMessageDialog(this, "Trucar"));
        actionsPanel.add(trucarButton);

        JButton correrButton = new JButton("Correr");
        correrButton.addActionListener(e -> JOptionPane.showMessageDialog(this, "Correr"));
        actionsPanel.add(correrButton);

        JButton chamar6Button = new JButton("Chamar 6");
        chamar6Button.addActionListener(e -> JOptionPane.showMessageDialog(this, "Chamar 6"));
        actionsPanel.add(chamar6Button);

        JButton chamar9Button = new JButton("Chamar 9");
        chamar9Button.addActionListener(e -> JOptionPane.showMessageDialog(this, "Chamar 9"));
        actionsPanel.add(chamar9Button);

        JButton aceitarButton = new JButton("Aceitar");
        aceitarButton.addActionListener(e -> JOptionPane.showMessageDialog(this, "Aceitar"));
        actionsPanel.add(aceitarButton);

        JButton recusarButton = new JButton("Recusar");
        recusarButton.addActionListener(e -> JOptionPane.showMessageDialog(this, "Recusar"));
        actionsPanel.add(recusarButton);

        panel.add(actionsPanel, BorderLayout.SOUTH);

        add(panel);
    }
}