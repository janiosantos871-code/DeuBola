package service;

import model.Jogador;
import java.util.ArrayList;
import java.util.List;

public class GerenciadorPelada {

    private List<Jogador> jogadores = new ArrayList<>();

    public void cadastrarJogador(Jogador jogador) throws CamisaIndisponivelException {

        if (numeroCamisaEmUso(jogador.getNumeroCamisa())) {
            throw new CamisaIndisponivelException(
                    "Essa camisa já está sendo utilizada por outro jogador!"
            );
        }

        jogadores.add(jogador);
    }
    public List<Jogador> listarJogadores() {
        return jogadores;
    }
    public Jogador pesquisarJogador(int id) {
        for (Jogador jogador : jogadores) {
            if (jogador.getId() == id) {
                return jogador;
            }
        }
        return null;
    }
    public boolean removerJogador(int id) {
        Jogador jogador = pesquisarJogador(id);

        if (jogador != null) {
            jogadores.remove(jogador);
            return true;
        }

        return false;
    }

    public boolean alterarPosicao(int id, String novaPosicao, int novoNumeroCamisa) {
        Jogador jogador = pesquisarJogador(id);

        if (jogador == null) {
            return false;
        }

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
            if (jogador.getNumeroCamisa() == numero) {
                return true;
            }
        }
        return false;
    }

}