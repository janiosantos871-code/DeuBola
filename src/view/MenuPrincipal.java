
package view;

import service.GerenciadorPelada;

import javax.swing.*;
import java.awt.*;

public class MenuPrincipal extends JFrame {
    private GerenciadorPelada gerenciador = new GerenciadorPelada();

    public MenuPrincipal() {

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

        // TÍTULO
        JLabel titulo = new JLabel("⚽ DEUBOLA");
        titulo.setForeground(new Color(120, 220, 90));
        titulo.setFont(new Font("Segoe UI Emoji", Font.BOLD, 27));
        titulo.setBounds(20, 35, 200, 45);
        menuLateral.add(titulo);

        // SUBTÍTULO
        JLabel subtitulo = new JLabel("GERENCIADOR DE PELADA");
        subtitulo.setForeground(new Color(150, 160, 165));
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        subtitulo.setBounds(22, 75, 190, 20);
        menuLateral.add(subtitulo);

        // BOTÕES
        JButton botaoDashboard = criarBotao("Dashboard", 120);
        menuLateral.add(botaoDashboard);

        JButton botaoJogadores = criarBotao("Jogadores", 175);
        menuLateral.add(botaoJogadores);
        botaoJogadores.addActionListener(e -> {
            TelaJogadores tela = new TelaJogadores(gerenciador);
            tela.setVisible(true);
        });


        JButton botaoPartidas = criarBotao("Partidas", 230);
        menuLateral.add(botaoPartidas);

        JButton botaoArtilharia = criarBotao("Artilharia", 285);
        menuLateral.add(botaoArtilharia);

        JButton botaoFinanceiro = criarBotao("Financeiro", 340);
        menuLateral.add(botaoFinanceiro);

        // RODAPÉ
        JLabel rodape = new JLabel("DEUBOLA • VERSÃO 1.0");
        rodape.setForeground(new Color(110, 120, 125));
        rodape.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        rodape.setBounds(25, 580, 190, 25);
        menuLateral.add(rodape);

        // TÍTULO DA ÁREA PRINCIPAL
        JLabel boasVindas = new JLabel("Bem-vindo ao DeuBola!");
        boasVindas.setForeground(Color.WHITE);
        boasVindas.setFont(new Font("Segoe UI", Font.BOLD, 28));
        boasVindas.setBounds(275, 45, 600, 45);
        add(boasVindas);

        JLabel descricao = new JLabel("Gerencie sua pelada em um só lugar.");
        descricao.setForeground(new Color(160, 170, 175));
        descricao.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        descricao.setBounds(278, 90, 500, 30);
        add(descricao);
    }

    // MÉTODO PARA CRIAR E ESTILIZAR BOTÕES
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
