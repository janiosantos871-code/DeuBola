
package model;

public class Partida {

    private int id;
    private String data;
    private String timeA;
    private String timeB;
    private int golsTimeA;
    private int golsTimeB;

    public Partida(int id, String data, String timeA,
                   String timeB, int golsTimeA, int golsTimeB) {
        this.id = id;
        this.data = data;
        this.timeA = timeA;
        this.timeB = timeB;
        this.golsTimeA = golsTimeA;
        this.golsTimeB = golsTimeB;
    }

    public int getId() {
        return id;
    }

    public String getData() {
        return data;
    }

    public String getTimeA() {
        return timeA;
    }

    public String getTimeB() {
        return timeB;
    }

    public int getGolsTimeA() {
        return golsTimeA;
    }

    public int getGolsTimeB() {
        return golsTimeB;
    }

    public String getResultado() {
        return golsTimeA + " x " + golsTimeB;
    }
}
