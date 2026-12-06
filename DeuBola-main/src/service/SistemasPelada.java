
package service;

import model.Jogador;
import model.Partida;
import model.Movimentacao;
import model.Presenca;

import java.util.List;

public interface SistemasPelada {

    void cadastrarJogador(Jogador jogador)
            throws CamisaIndisponivelException;

    List<Jogador> listarJogadores();

    Jogador pesquisarJogador(int id);

    boolean removerJogador(int id);

    boolean alterarPosicao(int id, String novaPosicao,
                           int novoNumeroCamisa);

    void cadastrarPartida(Partida partida);

    List<Partida> listarPartidas();

    void cadastrarMovimentacao(Movimentacao movimentacao);

    List<Movimentacao> listarMovimentacoes();

    void cadastrarPresenca(Presenca presenca);

    List<Presenca> listarPresencas();
}
