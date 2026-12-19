package br.com.alura.screenmatch.models;

public class Serie extends Titulo{
    private int temporadas;
    private int epTemporadas;
    private int minEp;
    private boolean ativa;

    public Serie(String nome, int anoLancamento) {
        super(nome, anoLancamento);
    }


    public int getTemporadas() {
        return temporadas;
    }

    public void setTemporadas(int temporadas) {
        this.temporadas = temporadas;
    }

    public int getEpTemporadas() {
        return epTemporadas;
    }

    public void setEpTemporadas(int epTemporadas) {
        this.epTemporadas = epTemporadas;
    }

    public int getMinEp() {
        return minEp;
    }

    public void setMinEp(int minEp) {
        this.minEp = minEp;
    }

    public boolean isAtiva() {
        return ativa;
    }

    public void setAtiva(boolean ativa) {
        this.ativa = ativa;
    }

    @Override
    public int getDuracaoMinutos() {
        return temporadas * epTemporadas * minEp;
    }

    @Override
    public String toString() {
        return "Serie: " + this.getNome() + " (" + this.getAnoLancamento() + ")";
    }
}
