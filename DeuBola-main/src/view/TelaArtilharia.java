
package view;

import service.GerenciadorPelada;
import model.Jogador;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TelaArtilharia extends JFrame {

    private GerenciadorPelada gerenciador;
    private JTextArea area;

    public TelaArtilharia(GerenciadorPelada gerenciador) {

        this.gerenciador = gerenciador;

        setTitle("DeuBola - Artilharia");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        getContentPane().setBackground(new Color(18, 22, 25));

        JLabel titulo = new JLabel("  RANKING DE ARTILHEIROS");
        titulo.setForeground(new Color(120, 220, 90));
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setBorder(
                BorderFactory.createEmptyBorder(20, 10, 20, 10)
        );

        add(titulo, BorderLayout.NORTH);

        area = new JTextArea();
        area.setEditable(false);
        area.setBackground(new Color(28, 35, 39));
        area.setForeground(Color.WHITE);
        area.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        area.setMargin(new Insets(15, 15, 15, 15));

        add(new JScrollPane(area), BorderLayout.CENTER);

        JButton atualizar = new JButton("Atualizar ranking");

        atualizar.setBackground(new Color(120, 220, 90));
        atualizar.setForeground(Color.BLACK);
        atualizar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        atualizar.setFocusPainted(false);
        atualizar.setBorderPainted(false);
        atualizar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        atualizar.setPreferredSize(new Dimension(200, 45));

        atualizar.addActionListener(e -> {
            atualizarRanking();

            JOptionPane.showMessageDialog(
                    this,
                    "Ranking atualizado com sucesso!"
            );
        });

        JPanel painel = new JPanel();
        painel.setBackground(new Color(18, 22, 25));
        painel.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        painel.add(atualizar);

        add(painel, BorderLayout.SOUTH);

        atualizarRanking();
    }

    private void atualizarRanking() {

        area.setText("");

        List<Jogador> ranking = new ArrayList<>(
                gerenciador.listarJogadores()
        );

        ranking.sort(
                Comparator.comparingInt(Jogador::getGols).reversed()
        );

        if (ranking.isEmpty()) {
            area.setText("Nenhum jogador cadastrado.");
            return;
        }

        area.append("======= ARTILHARIA =======\n\n");

        int posicao = 1;

        for (Jogador jogador : ranking) {

            area.append(
                    posicao + "º - " +
                            jogador.getNome() +
                            " (" + jogador.getApelido() + ")" +
                            " | " + jogador.getGols() + " gols\n"
            );

            posicao++;
        }
    }
}
