
package view;

import service.GerenciadorPelada;
import model.Movimentacao;

import javax.swing.*;
import java.awt.*;
import java.text.NumberFormat;
import java.util.Locale;

public class TelaFinanceiro extends JFrame {

    private GerenciadorPelada gerenciador;
    private JTextArea area;
    private JLabel saldoLabel;

    public TelaFinanceiro(GerenciadorPelada gerenciador) {
        this.gerenciador = gerenciador;

        setTitle("DeuBola - Financeiro");
        setSize(750, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        getContentPane().setBackground(new Color(18, 22, 25));

        JPanel topo = new JPanel(new BorderLayout());
        topo.setBackground(new Color(28, 35, 39));

        JLabel titulo = new JLabel("  FINANCEIRO DA PELADA");
        titulo.setForeground(new Color(120, 220, 90));
        titulo.setFont(new Font("Arial", Font.BOLD, 20));

        saldoLabel = new JLabel();
        saldoLabel.setForeground(Color.WHITE);
        saldoLabel.setFont(new Font("Arial", Font.BOLD, 16));

        topo.add(titulo, BorderLayout.NORTH);
        topo.add(saldoLabel, BorderLayout.SOUTH);

        add(topo, BorderLayout.NORTH);

        area = new JTextArea();
        area.setEditable(false);
        area.setBackground(new Color(28, 35, 39));
        area.setForeground(Color.WHITE);
        area.setFont(new Font("Arial", Font.PLAIN, 14));

        add(new JScrollPane(area), BorderLayout.CENTER);

        JPanel botoes = new JPanel();
        botoes.setBackground(new Color(18, 22, 25));

        JButton entrada = new JButton("Registrar entrada");
        JButton saida = new JButton("Registrar saída");
        JButton listar = new JButton("Atualizar");

        entrada.addActionListener(e -> cadastrar("ENTRADA"));
        saida.addActionListener(e -> cadastrar("SAIDA"));
        listar.addActionListener(e -> atualizar());

        botoes.add(entrada);
        botoes.add(saida);
        botoes.add(listar);

        add(botoes, BorderLayout.SOUTH);

        atualizar();
    }

    private void cadastrar(String tipo) {
        try {
            String descricao = JOptionPane.showInputDialog(
                    this, "Descrição da movimentação:");

            if (descricao == null || descricao.trim().isEmpty()) {
                return;
            }

            String valorTexto = JOptionPane.showInputDialog(
                    this, "Valor em reais:");

            if (valorTexto == null) return;

            double valor = Double.parseDouble(
                    valorTexto.replace(",", "."));

            if (valor <= 0) {
                JOptionPane.showMessageDialog(this,
                        "Digite um valor maior que zero.");
                return;
            }

            String data = JOptionPane.showInputDialog(
                    this, "Data (DD/MM/AAAA):");

            if (data == null || data.trim().isEmpty()) return;

            Movimentacao movimentacao = new Movimentacao(
                    descricao, valor, tipo, data);

            gerenciador.cadastrarMovimentacao(movimentacao);

            atualizar();

            JOptionPane.showMessageDialog(this,
                    "Movimentação registrada!");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Digite um valor válido.");
        }
    }

    private void atualizar() {
        area.setText("");

        NumberFormat formato = NumberFormat.getCurrencyInstance(
                new Locale("pt", "BR"));

        double saldo = 0;

        for (Movimentacao m : gerenciador.listarMovimentacoes()) {
            area.append(
                    m.getData() + " | " +
                            m.getDescricao() + " | " +
                            m.getTipo() + " | " +
                            formato.format(m.getValor()) + "\n"
            );

            if (m.getTipo().equals("ENTRADA")) {
                saldo += m.getValor();
            } else {
                saldo -= m.getValor();
            }
        }

        saldoLabel.setText("  SALDO ATUAL: " + formato.format(saldo));
    }
}
