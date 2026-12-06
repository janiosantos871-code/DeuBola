
package view;

import service.GerenciadorPelada;
import model.Partida;

import javax.swing.*;
import java.awt.*;

public class TelaPartidas extends JFrame {

    private GerenciadorPelada gerenciador;

    private JTextArea areaPartidas;

    public TelaPartidas(GerenciadorPelada gerenciador) {

        this.gerenciador = gerenciador;

        setTitle("DeuBola - Partidas");
        setSize(750, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel painel = new JPanel(new BorderLayout(15, 15));
        painel.setBackground(new Color(18, 22, 25));
        painel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titulo = new JLabel("GERENCIAMENTO DE PARTIDAS");
        titulo.setForeground(new Color(120, 220, 90));
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));

        painel.add(titulo, BorderLayout.NORTH);

        areaPartidas = new JTextArea();
        areaPartidas.setEditable(false);
        areaPartidas.setBackground(new Color(28, 35, 39));
        areaPartidas.setForeground(Color.WHITE);
        areaPartidas.setFont(new Font("Segoe UI", Font.PLAIN, 15));

        JScrollPane rolagem = new JScrollPane(areaPartidas);
        painel.add(rolagem, BorderLayout.CENTER);

        JPanel botoes = new JPanel();
        botoes.setBackground(new Color(18, 22, 25));

        JButton cadastrar = criarBotao("Cadastrar partida");
        JButton listar = criarBotao("Listar partidas");

        cadastrar.addActionListener(e -> cadastrarPartida());
        listar.addActionListener(e -> listarPartidas());

        botoes.add(cadastrar);
        botoes.add(listar);

        painel.add(botoes, BorderLayout.SOUTH);

        add(painel);

        listarPartidas();
    }

    private JButton criarBotao(String texto) {

        JButton botao = new JButton(texto);

        botao.setBackground(new Color(38, 48, 52));
        botao.setForeground(Color.WHITE);
        botao.setFont(new Font("Segoe UI", Font.BOLD, 13));
        botao.setFocusPainted(false);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return botao;
    }

    private void cadastrarPartida() {

        try {

            String data = JOptionPane.showInputDialog(
                    this, "Data da partida:"
            );

            if (data == null || data.trim().isEmpty()) return;

            String timeA = JOptionPane.showInputDialog(
                    this, "Nome do primeiro time:"
            );

            if (timeA == null || timeA.trim().isEmpty()) return;

            String timeB = JOptionPane.showInputDialog(
                    this, "Nome do segundo time:"
            );

            if (timeB == null || timeB.trim().isEmpty()) return;

            int golsA = Integer.parseInt(
                    JOptionPane.showInputDialog(this, "Gols do primeiro time:")
            );

            int golsB = Integer.parseInt(
                    JOptionPane.showInputDialog(this, "Gols do segundo time:")
            );

            if (golsA < 0 || golsB < 0) {
                JOptionPane.showMessageDialog(this, "Os gols não podem ser negativos.");
                return;
            }

            int id = 1;

            for (Partida partida : gerenciador.listarPartidas()) {
                if (partida.getId() >= id) {
                    id = partida.getId() + 1;
                }
            }

            Partida partida = new Partida(
                    id, data, timeA, timeB, golsA, golsB
            );

            gerenciador.cadastrarPartida(partida);

            JOptionPane.showMessageDialog(
                    this, "Partida cadastrada com sucesso!"
            );

            listarPartidas();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this, "Digite um número válido para os gols."
            );
        }
    }

    private void listarPartidas() {

        areaPartidas.setText("");

        if (gerenciador.listarPartidas().isEmpty()) {
            areaPartidas.setText("Nenhuma partida cadastrada.");
            return;
        }

        for (Partida partida : gerenciador.listarPartidas()) {

            areaPartidas.append(
                    "Partida #" + partida.getId() + "\n" +
                            "Data: " + partida.getData() + "\n" +
                            partida.getTimeA() + " " +
                            partida.getResultado() + " " +
                            partida.getTimeB() + "\n" +
                            "------------------------------------\n"
            );
        }
    }
}
