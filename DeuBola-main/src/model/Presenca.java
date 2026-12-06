
package model;

public class Presenca {

    private String nomeJogador;
    private String data;

    public Presenca(String nomeJogador, String data) {
        this.nomeJogador = nomeJogador;
        this.data = data;
    }

    public String getNomeJogador() {
        return nomeJogador;
    }

    public String getData() {
        return data;
    }
}
