
package view;

import service.GerenciadorPelada;
import model.Jogador;
import model.Presenca;

import javax.swing.*;
import java.awt.*;

public class TelaPresenca extends JFrame {

    private GerenciadorPelada gerenciador;
    private JTextArea area;

    public TelaPresenca(GerenciadorPelada gerenciador) {
        this.gerenciador = gerenciador;

        setTitle("DeuBola - Controle de Presença");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        getContentPane().setBackground(new Color(18, 22, 25));

        JLabel titulo = new JLabel("  CONTROLE DE PRESENÇA");
        titulo.setForeground(new Color(120, 220, 90));
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        add(titulo, BorderLayout.NORTH);

        area = new JTextArea();
        area.setEditable(false);
        area.setBackground(new Color(28, 35, 39));
        area.setForeground(Color.WHITE);
        area.setFont(new Font("Segoe UI", Font.PLAIN, 15));

        add(new JScrollPane(area), BorderLayout.CENTER);

        JPanel botoes = new JPanel();
        botoes.setBackground(new Color(18, 22, 25));

        JButton cadastrar = new JButton("Registrar presença");
        JButton listar = new JButton("Atualizar lista");

        cadastrar.addActionListener(e -> cadastrarPresenca());
        listar.addActionListener(e -> listarPresencas());

        botoes.add(cadastrar);
        botoes.add(listar);

        add(botoes, BorderLayout.SOUTH);

        listarPresencas();
    }

    private void cadastrarPresenca() {

        if (gerenciador.listarJogadores().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Cadastre um jogador primeiro!");
            return;
        }

        String[] jogadores = new String[
                gerenciador.listarJogadores().size()
                ];

        int i = 0;

        for (Jogador jogador : gerenciador.listarJogadores()) {
            jogadores[i] = jogador.getId() + " - " +
                    jogador.getNome();
            i++;
        }

        String escolhido = (String) JOptionPane.showInputDialog(
                this,
                "Selecione o jogador:",
                "Registrar presença",
                JOptionPane.QUESTION_MESSAGE,
                null,
                jogadores,
                jogadores[0]
        );

        if (escolhido == null) return;

        String data = JOptionPane.showInputDialog(
                this, "Informe a data (DD/MM/AAAA):");

        if (data == null || data.trim().isEmpty()) return;

        String nome = escolhido.substring(
                escolhido.indexOf(" - ") + 3
        );

        Presenca presenca = new Presenca(nome, data);

        gerenciador.cadastrarPresenca(presenca);

        listarPresencas();

        JOptionPane.showMessageDialog(this,
                "Presença registrada com sucesso!");
    }

    private void listarPresencas() {

        area.setText("");

        if (gerenciador.listarPresencas().isEmpty()) {
            area.setText("Nenhuma presença registrada.");
            return;
        }

        area.append("======= PRESENÇAS =======\n\n");

        for (Presenca presenca : gerenciador.listarPresencas()) {
            area.append(
                    "Jogador: " + presenca.getNomeJogador() +
                            " | Data: " + presenca.getData() + "\n"
            );
        }
    }
}
