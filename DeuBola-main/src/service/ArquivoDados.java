
package service;

import model.Jogador;
import model.Partida;
import model.Movimentacao;
import model.Presenca;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Base64;

public class ArquivoDados {

    private final String arquivo = "deubola.txt";

    private String codificar(String texto) {
        return Base64.getEncoder().encodeToString(
                texto.getBytes(java.nio.charset.StandardCharsets.UTF_8)
        );
    }

    private String decodificar(String texto) {
        return new String(
                Base64.getDecoder().decode(texto),
                java.nio.charset.StandardCharsets.UTF_8
        );
    }

    public void salvar(GerenciadorPelada gerenciador)
            throws IOException {

        try (BufferedWriter escritor =
                     new BufferedWriter(new FileWriter(arquivo))) {

            for (Jogador j : gerenciador.listarJogadores()) {
                escritor.write("J|" +
                        j.getId() + "|" +
                        codificar(j.getNome()) + "|" +
                        codificar(j.getApelido()) + "|" +
                        codificar(j.getPosicao()) + "|" +
                        j.getNumeroCamisa() + "|" +
                        j.getGols() + "|" +
                        j.getEstrelas());
                escritor.newLine();
            }

            for (Partida p : gerenciador.listarPartidas()) {
                escritor.write("P|" +
                        p.getId() + "|" +
                        codificar(p.getData()) + "|" +
                        codificar(p.getTimeA()) + "|" +
                        codificar(p.getTimeB()) + "|" +
                        p.getGolsTimeA() + "|" +
                        p.getGolsTimeB());
                escritor.newLine();
            }

            for (Movimentacao m : gerenciador.listarMovimentacoes()) {
                escritor.write("M|" +
                        codificar(m.getDescricao()) + "|" +
                        m.getValor() + "|" +
                        codificar(m.getTipo()) + "|" +
                        codificar(m.getData()));
                escritor.newLine();
            }

            for (Presenca p : gerenciador.listarPresencas()) {
                escritor.write("A|" +
                        codificar(p.getNomeJogador()) + "|" +
                        codificar(p.getData()));
                escritor.newLine();
            }
        }
    }

    public void carregar(GerenciadorPelada gerenciador)
            throws IOException {

        try (BufferedReader leitor =
                     new BufferedReader(new FileReader(arquivo))) {

            String linha;

            while ((linha = leitor.readLine()) != null) {

                String[] dados = linha.split("\\|", -1);

                try {
                    if (dados[0].equals("J")) {

                        Jogador jogador = new Jogador(
                                decodificar(dados[2]),
                                decodificar(dados[3]),
                                decodificar(dados[4]),
                                Integer.parseInt(dados[5]),
                                Integer.parseInt(dados[1])
                        );

                        jogador.setGols(Integer.parseInt(dados[6]));
                        jogador.setEstrelas(Integer.parseInt(dados[7]));

                        try {
                            gerenciador.cadastrarJogador(jogador);
                        } catch (CamisaIndisponivelException e) {
                            System.out.println(e.getMessage());
                        }

                    } else if (dados[0].equals("P")) {

                        Partida partida = new Partida(
                                Integer.parseInt(dados[1]),
                                decodificar(dados[2]),
                                decodificar(dados[3]),
                                decodificar(dados[4]),
                                Integer.parseInt(dados[5]),
                                Integer.parseInt(dados[6])
                        );

                        gerenciador.cadastrarPartida(partida);

                    } else if (dados[0].equals("M")) {

                        Movimentacao movimentacao = new Movimentacao(
                                decodificar(dados[1]),
                                Double.parseDouble(dados[2]),
                                decodificar(dados[3]),
                                decodificar(dados[4])
                        );

                        gerenciador.cadastrarMovimentacao(movimentacao);

                    } else if (dados[0].equals("A")) {

                        Presenca presenca = new Presenca(
                                decodificar(dados[1]),
                                decodificar(dados[2])
                        );

                        gerenciador.cadastrarPresenca(presenca);
                    }

                } catch (RuntimeException e) {
                    System.out.println(
                            "Registro inválido no arquivo: " + linha
                    );
                }
            }
        }
    }
}
