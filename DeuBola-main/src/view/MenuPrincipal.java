
package view;

import service.GerenciadorPelada;
import model.Jogador;
import model.Partida;
import model.Movimentacao;

import javax.swing.*;
import java.awt.*;
import java.text.NumberFormat;
import java.util.Locale;

public class MenuPrincipal extends JFrame {

    private GerenciadorPelada gerenciador;
    private JPanel painelPrincipal;
    private JLabel jogadoresLabel;
    private JLabel partidasLabel;
    private JLabel golsLabel;
    private JLabel saldoLabel;

    public MenuPrincipal(GerenciadorPelada gerenciador) {
        this.gerenciador = gerenciador;

        setTitle("DeuBola");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        getContentPane().setBackground(new Color(18, 22, 25));
        setLayout(null);

        // MENU LATERAL
        JPanel menuLateral = new JPanel();
        menuLateral.setBackground(new Color(28, 35, 39));
        menuLateral.setBounds(0, 0, 230, 650);
        menuLateral.setLayout(null);
        add(menuLateral);

        JLabel titulo = new JLabel("⚽ DEUBOLA");
        titulo.setForeground(new Color(120, 220, 90));
        titulo.setFont(new Font("Segoe UI Emoji", Font.BOLD, 27));
        titulo.setBounds(20, 35, 200, 45);
        menuLateral.add(titulo);

        JLabel subtitulo = new JLabel("GERENCIADOR DE PELADA");
        subtitulo.setForeground(new Color(150, 160, 165));
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        subtitulo.setBounds(22, 75, 190, 20);
        menuLateral.add(subtitulo);

        JButton botaoDashboard = criarBotao("Dashboard", 120);
        menuLateral.add(botaoDashboard);
        botaoDashboard.addActionListener(e -> atualizarDashboard());

        JButton botaoJogadores = criarBotao("Jogadores", 175);
        menuLateral.add(botaoJogadores);
        botaoJogadores.addActionListener(e -> {
            TelaJogadores tela = new TelaJogadores(gerenciador);
            tela.setVisible(true);
        });

        JButton botaoPartidas = criarBotao("Partidas", 230);
        menuLateral.add(botaoPartidas);
        botaoPartidas.addActionListener(e -> {
            TelaPartidas tela = new TelaPartidas(gerenciador);
            tela.setVisible(true);
        });

        JButton botaoArtilharia = criarBotao("Artilharia", 285);
        menuLateral.add(botaoArtilharia);
        botaoArtilharia.addActionListener(e -> {
            TelaArtilharia tela = new TelaArtilharia(gerenciador);
            tela.setVisible(true);
        });

        JButton botaoFinanceiro = criarBotao("Financeiro", 340);
        menuLateral.add(botaoFinanceiro);
        botaoFinanceiro.addActionListener(e -> {
            TelaFinanceiro tela = new TelaFinanceiro(gerenciador);
            tela.setVisible(true);
        });

        JButton botaoPresenca = criarBotao("Presença", 395);
        menuLateral.add(botaoPresenca);
        botaoPresenca.addActionListener(e -> {
            TelaPresenca tela = new TelaPresenca(gerenciador);
            tela.setVisible(true);
        });

        JLabel rodape = new JLabel("DEUBOLA • VERSÃO 1.0");
        rodape.setForeground(new Color(110, 120, 125));
        rodape.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        rodape.setBounds(25, 580, 190, 25);
        menuLateral.add(rodape);

        // ÁREA PRINCIPAL
        painelPrincipal = new JPanel(null);
        painelPrincipal.setBackground(new Color(18, 22, 25));
        painelPrincipal.setBounds(230, 0, 770, 650);
        add(painelPrincipal);

        JLabel boasVindas = new JLabel("Bem-vindo ao DeuBola!");
        boasVindas.setForeground(Color.WHITE);
        boasVindas.setFont(new Font("Segoe UI", Font.BOLD, 28));
        boasVindas.setBounds(45, 45, 600, 45);
        painelPrincipal.add(boasVindas);

        JLabel descricao = new JLabel(
                "Resumo geral da sua pelada."
        );
        descricao.setForeground(new Color(160, 170, 175));
        descricao.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        descricao.setBounds(48, 90, 500, 30);
        painelPrincipal.add(descricao);

        jogadoresLabel = criarIndicador("Jogadores", 45, 170);
        partidasLabel = criarIndicador("Partidas", 380, 170);
        golsLabel = criarIndicador("Gols marcados", 45, 310);
        saldoLabel = criarIndicador("Saldo financeiro", 380, 310);

        painelPrincipal.add(jogadoresLabel);
        painelPrincipal.add(partidasLabel);
        painelPrincipal.add(golsLabel);
        painelPrincipal.add(saldoLabel);

        atualizarDashboard();
    }

    private JLabel criarIndicador(String titulo, int x, int y) {
        JLabel label = new JLabel(
                "<html><div style='text-align:center;'>" +
                        "<span style='color:#78DC5A;font-size:16px;'>" +
                        titulo +
                        "</span><br><br>" +
                        "<span style='color:white;font-size:28px;'>0</span>" +
                        "</div></html>"
        );

        label.setBackground(new Color(28, 35, 39));
        label.setOpaque(true);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setBounds(x, y, 280, 110);

        return label;
    }

    private void atualizarDashboard() {

        int totalJogadores = gerenciador.listarJogadores().size();
        int totalPartidas = gerenciador.listarPartidas().size();
        int totalGols = 0;
        double saldo = 0;

        for (Jogador jogador : gerenciador.listarJogadores()) {
            totalGols += jogador.getGols();
        }

        for (Partida partida : gerenciador.listarPartidas()) {
            totalGols += partida.getGolsTimeA();
            totalGols += partida.getGolsTimeB();
        }

        for (Movimentacao movimentacao :
                gerenciador.listarMovimentacoes()) {

            if (movimentacao.getTipo().equals("ENTRADA")) {
                saldo += movimentacao.getValor();
            } else {
                saldo -= movimentacao.getValor();
            }
        }

        NumberFormat formato =
                NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

        jogadoresLabel.setText(
                montarIndicador("Jogadores", String.valueOf(totalJogadores))
        );

        partidasLabel.setText(
                montarIndicador("Partidas", String.valueOf(totalPartidas))
        );

        golsLabel.setText(
                montarIndicador("Gols marcados", String.valueOf(totalGols))
        );

        saldoLabel.setText(
                montarIndicador("Saldo financeiro", formato.format(saldo))
        );
    }

    private String montarIndicador(String titulo, String valor) {
        return "<html><div style='text-align:center;'>" +
                "<span style='color:#78DC5A;font-size:16px;'>" +
                titulo +
                "</span><br><br>" +
                "<span style='color:white;font-size:28px;'>" +
                valor +
                "</span></div></html>";
    }

    private JButton criarBotao(String texto, int posicaoY) {

        JButton botao = new JButton(texto);

        botao.setBounds(15, posicaoY, 200, 45);
        botao.setBackground(new Color(38, 48, 52));
        botao.setForeground(Color.WHITE);
        botao.setFont(new Font("Segoe UI", Font.BOLD, 15));
        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        botao.setHorizontalAlignment(SwingConstants.LEFT);
        botao.setMargin(new Insets(0, 20, 0, 0));

        return botao;
    }
}
