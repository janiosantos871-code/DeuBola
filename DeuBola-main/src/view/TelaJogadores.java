
package view;

import service.GerenciadorPelada;
import javax.swing.*;
import java.awt.*;
import model.Jogador;
import service.CamisaIndisponivelException;
import java.util.List;

public class TelaJogadores extends JFrame {

    private GerenciadorPelada gerenciador;

    public TelaJogadores(GerenciadorPelada gerenciador) {

        this.gerenciador = gerenciador;

        setTitle("DeuBola - Jogadores");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        getContentPane().setBackground(new Color(18, 22, 25));
        setLayout(null);

        JLabel titulo = new JLabel("Gerenciar Jogadores");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titulo.setBounds(40, 35, 500, 45);
        add(titulo);

        JLabel subtitulo = new JLabel(
                "Cadastre e gerencie os jogadores da sua pelada."
        );
        subtitulo.setForeground(new Color(160, 170, 175));
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        subtitulo.setBounds(42, 80, 500, 30);
        add(subtitulo);

        JButton botaoCadastrar = criarBotao("Cadastrar jogador", 40, 150);
        JButton botaoListar = criarBotao("Listar jogadores", 260, 150);
        JButton botaoPesquisar = criarBotao("Pesquisar jogador", 480, 150);
        JButton botaoEditar = criarBotao("Editar jogador", 40, 210);
        JButton botaoRemover = criarBotao("Remover jogador", 260, 210);
        JButton botaoEstatisticas = criarBotao(
                "Atualizar gols/estrelas", 480, 210
        );

        botaoCadastrar.addActionListener(e -> cadastrarJogador());
        botaoListar.addActionListener(e -> listarJogadores());
        botaoPesquisar.addActionListener(e -> pesquisarJogador());
        botaoEditar.addActionListener(e -> editarJogador());
        botaoRemover.addActionListener(e -> removerJogador());
        botaoEstatisticas.addActionListener(e -> atualizarEstatisticas());
    }

    private JButton criarBotao(String texto, int x, int y) {

        JButton botao = new JButton(texto);

        botao.setBounds(x, y, 200, 45);
        botao.setBackground(new Color(38, 48, 52));
        botao.setForeground(Color.WHITE);
        botao.setFont(new Font("Segoe UI", Font.BOLD, 14));
        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));

        add(botao);

        return botao;
    }

    private void cadastrarJogador() {

        JTextField campoNome = new JTextField();
        JTextField campoApelido = new JTextField();
        JTextField campoPosicao = new JTextField();
        JTextField campoCamisa = new JTextField();

        Object[] campos = {
                "Nome:", campoNome,
                "Apelido:", campoApelido,
                "Posição:", campoPosicao,
                "Número da camisa:", campoCamisa
        };

        int opcao = JOptionPane.showConfirmDialog(
                this, campos, "Cadastrar jogador",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (opcao == JOptionPane.OK_OPTION) {

            try {

                int numeroCamisa = Integer.parseInt(campoCamisa.getText());

                String nome = campoNome.getText();
                String apelido = campoApelido.getText();
                String posicao = campoPosicao.getText();

                if (nome.isBlank() || apelido.isBlank() || posicao.isBlank()) {
                    JOptionPane.showMessageDialog(this,
                            "Preencha todos os campos!");
                    return;
                }

                int id = 1;

                for (Jogador jogador : gerenciador.listarJogadores()) {
                    if (jogador.getId() >= id) {
                        id = jogador.getId() + 1;
                    }
                }

                Jogador jogador = new Jogador(
                        nome, apelido, posicao, numeroCamisa, id
                );

                gerenciador.cadastrarJogador(jogador);

                JOptionPane.showMessageDialog(this,
                        "Jogador cadastrado com sucesso!\nID: " + id);

            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(this,
                        "O número da camisa deve ser válido!");

            } catch (CamisaIndisponivelException e) {

                JOptionPane.showMessageDialog(this, e.getMessage());
            }
        }
    }

    private void listarJogadores() {

        List<Jogador> jogadores = gerenciador.listarJogadores();

        if (jogadores.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Ainda não existem jogadores cadastrados!");
            return;
        }

        StringBuilder lista = new StringBuilder();

        for (Jogador jogador : jogadores) {
            lista.append(jogador.toString());
            lista.append("\n\n");
        }

        JTextArea areaTexto = new JTextArea(lista.toString());
        areaTexto.setEditable(false);
        areaTexto.setFont(new Font("Monospaced", Font.PLAIN, 13));
        areaTexto.setBackground(new Color(28, 35, 39));
        areaTexto.setForeground(Color.WHITE);

        JScrollPane rolagem = new JScrollPane(areaTexto);
        rolagem.setPreferredSize(new Dimension(450, 350));

        JOptionPane.showMessageDialog(
                this, rolagem, "Jogadores cadastrados",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void pesquisarJogador() {

        String resposta = JOptionPane.showInputDialog(
                this, "Digite o ID do jogador:"
        );

        if (resposta == null) {
            return;
        }

        try {

            int id = Integer.parseInt(resposta);

            Jogador jogador = gerenciador.pesquisarJogador(id);

            if (jogador == null) {

                JOptionPane.showMessageDialog(this,
                        "Jogador não encontrado!");

            } else {

                JOptionPane.showMessageDialog(
                        this, jogador.toString(),
                        "Jogador encontrado",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                    "Digite um ID válido!");
        }
    }

    private void editarJogador() {

        String resposta = JOptionPane.showInputDialog(
                this, "Digite o ID do jogador que deseja editar:"
        );

        if (resposta == null) {
            return;
        }

        try {

            int id = Integer.parseInt(resposta);

            Jogador jogador = gerenciador.pesquisarJogador(id);

            if (jogador == null) {
                JOptionPane.showMessageDialog(this,
                        "Jogador não encontrado!");
                return;
            }

            JTextField campoPosicao = new JTextField(jogador.getPosicao());
            JTextField campoCamisa = new JTextField(
                    String.valueOf(jogador.getNumeroCamisa())
            );

            Object[] campos = {
                    "Nova posição:", campoPosicao,
                    "Novo número da camisa:", campoCamisa
            };

            int opcao = JOptionPane.showConfirmDialog(
                    this, campos, "Editar jogador",
                    JOptionPane.OK_CANCEL_OPTION
            );

            if (opcao == JOptionPane.OK_OPTION) {

                String novaPosicao = campoPosicao.getText();
                int novaCamisa = Integer.parseInt(campoCamisa.getText());

                if (novaPosicao.isBlank()) {
                    JOptionPane.showMessageDialog(this,
                            "A posição não pode ficar vazia!");
                    return;
                }

                boolean alterado = gerenciador.alterarPosicao(
                        id, novaPosicao, novaCamisa
                );

                if (alterado) {
                    JOptionPane.showMessageDialog(this,
                            "Jogador atualizado com sucesso!");
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Número da camisa já está em uso!");
                }
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                    "Digite números válidos!");
        }
    }

    private void removerJogador() {

        String resposta = JOptionPane.showInputDialog(
                this, "Digite o ID do jogador que deseja remover:"
        );

        if (resposta == null) {
            return;
        }

        try {

            int id = Integer.parseInt(resposta);

            Jogador jogador = gerenciador.pesquisarJogador(id);

            if (jogador == null) {
                JOptionPane.showMessageDialog(this,
                        "Jogador não encontrado!");
                return;
            }

            int opcao = JOptionPane.showConfirmDialog(
                    this,
                    "Deseja realmente remover " + jogador.getNome() + "?",
                    "Confirmar remoção",
                    JOptionPane.YES_NO_OPTION
            );

            if (opcao == JOptionPane.YES_OPTION) {

                gerenciador.removerJogador(id);

                JOptionPane.showMessageDialog(this,
                        "Jogador removido com sucesso!");
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                    "Digite um ID válido!");
        }
    }

    private void atualizarEstatisticas() {

        String resposta = JOptionPane.showInputDialog(
                this, "Digite o ID do jogador:"
        );

        if (resposta == null) {
            return;
        }

        try {

            int id = Integer.parseInt(resposta);

            Jogador jogador = gerenciador.pesquisarJogador(id);

            if (jogador == null) {
                JOptionPane.showMessageDialog(this,
                        "Jogador não encontrado!");
                return;
            }

            JTextField campoGols = new JTextField(
                    String.valueOf(jogador.getGols())
            );

            JTextField campoEstrelas = new JTextField(
                    String.valueOf(jogador.getEstrelas())
            );

            Object[] campos = {
                    "Jogador: " + jogador.getNome(),
                    "Total de gols:", campoGols,
                    "Total de estrelas:", campoEstrelas
            };

            int opcao = JOptionPane.showConfirmDialog(
                    this, campos, "Atualizar estatísticas",
                    JOptionPane.OK_CANCEL_OPTION
            );

            if (opcao == JOptionPane.OK_OPTION) {

                int gols = Integer.parseInt(campoGols.getText());
                int estrelas = Integer.parseInt(campoEstrelas.getText());

                if (gols < 0 || estrelas < 0) {
                    JOptionPane.showMessageDialog(this,
                            "Os valores não podem ser negativos!");
                    return;
                }

                jogador.setGols(gols);
                jogador.setEstrelas(estrelas);

                JOptionPane.showMessageDialog(this,
                        "Estatísticas atualizadas com sucesso!");
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                    "Digite apenas números válidos!");
        }
    }
}
