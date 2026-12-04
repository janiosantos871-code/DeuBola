package model;

import java.util.Objects;

public class Jogador {
    private String nome;
    private String apelido;
    private String posicao;
    private int numeroCamisa;
    private int gols;
    private int estrelas;
    private int id;

    public Jogador(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "===== JOGADOR =====\n" +
                "ID: " + id + "\n" +
                "Nome: " + nome + "\n" +
                "Apelido: " + apelido + "\n" +
                "Posição: " + posicao + "\n" +
                "Camisa: " + numeroCamisa + "\n" +
                "Gols: " + gols + "\n" +
                "Avaliação: " + estrelas + " estrelas\n" +
                "===================";
    }

    public Jogador(String nome, String apelido, String posicao, int numeroCamisa, int id) {
        this.nome = nome;
        this.apelido = apelido;
        this.posicao = posicao;
        this.numeroCamisa = numeroCamisa;
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Jogador jogador = (Jogador) o;
        return id == jogador.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    public String getNome() {
        return nome;
    }
    public int getId() {
        return id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getApelido() {
        return apelido;
    }

    public void setApelido(String apelido) {
        this.apelido = apelido;
    }

    public String getPosicao() {
        return posicao;
    }

    public void setPosicao(String posicao) {
        this.posicao = posicao;
    }

    public int getNumeroCamisa() {
        return numeroCamisa;
    }

    public void setNumeroCamisa(int numeroCamisa) {
        this.numeroCamisa = numeroCamisa;
    }

    public int getGols() {
        return gols;
    }

    public void setGols(int gols) {
        this.gols = gols;
    }

    public int getEstrelas() {
        return estrelas;
    }

    public void setEstrelas(int estrelas) {
        this.estrelas = estrelas;
    }
}
