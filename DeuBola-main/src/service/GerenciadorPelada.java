
package service;

import model.Jogador;
import model.Partida;
import model.Movimentacao;
import model.Presenca;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorPelada implements SistemasPelada {

    private List<Jogador> jogadores = new ArrayList<>();
    private List<Partida> partidas = new ArrayList<>();
    private List<Movimentacao> movimentacoes = new ArrayList<>();
    private List<Presenca> presencas = new ArrayList<>();

    @Override
    public void cadastrarJogador(Jogador jogador)
            throws CamisaIndisponivelException {
        if (numeroCamisaEmUso(jogador.getNumeroCamisa())) {
            throw new CamisaIndisponivelException(
                    "Essa camisa já está sendo utilizada por outro jogador!"
            );
        }
        jogadores.add(jogador);
    }

    @Override
    public List<Jogador> listarJogadores() {
        return jogadores;
    }

    @Override
    public Jogador pesquisarJogador(int id) {
        for (Jogador jogador : jogadores) {
            if (jogador.getId() == id) return jogador;
        }
        return null;
    }

    @Override
    public boolean removerJogador(int id) {
        Jogador jogador = pesquisarJogador(id);
        if (jogador != null) {
            jogadores.remove(jogador);
            return true;
        }
        return false;
    }

    @Override
    public boolean alterarPosicao(int id, String novaPosicao,
                                  int novoNumeroCamisa) {
        Jogador jogador = pesquisarJogador(id);
        if (jogador == null) return false;

        for (Jogador outroJogador : jogadores) {
            if (outroJogador.getNumeroCamisa() == novoNumeroCamisa
                    && outroJogador.getId() != id) {
                return false;
            }
        }

        jogador.setPosicao(novaPosicao);
        jogador.setNumeroCamisa(novoNumeroCamisa);
        return true;
    }

    public boolean numeroCamisaEmUso(int numero) {
        for (Jogador jogador : jogadores) {
            if (jogador.getNumeroCamisa() == numero) return true;
        }
        return false;
    }

    @Override
    public void cadastrarPartida(Partida partida) {
        partidas.add(partida);
    }

    @Override
    public List<Partida> listarPartidas() {
        return partidas;
    }

    @Override
    public void cadastrarMovimentacao(Movimentacao movimentacao) {
        movimentacoes.add(movimentacao);
    }

    @Override
    public List<Movimentacao> listarMovimentacoes() {
        return movimentacoes;
    }

    @Override
    public void cadastrarPresenca(Presenca presenca) {
        presencas.add(presenca);
    }

    @Override
    public List<Presenca> listarPresencas() {
        return presencas;
    }
}
