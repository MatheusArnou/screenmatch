package br.com.alura.screenmatch.models;

public class Titulo implements Comparable<Titulo>{
    private String nome;
    private int anoLancamento;
    private boolean incluidoPlano;
    private int totalAvaliacoes;
    private int duracaoMinutos;
    private double somaAvaliacoes;

    public Titulo(String nome, int anoLancamento) {
        this.nome = nome;
        this.anoLancamento = anoLancamento;
    }

    public void exibirFicha() {
        System.out.println(nome);
        System.out.println(anoLancamento);
    }
    //atalho Shift + F6
    public void avalia(double nota){
        somaAvaliacoes += nota;
        totalAvaliacoes++;

    }

    public void calcularTempo() {
        int total = duracaoMinutos / 60;
        System.out.println("Tempo de exibição ");
        if (total > 1) {
            System.out.printf("%d Hrs", total);
        } else {
            System.out.printf("%d Hr", total);
        }

    }

    public double pegaMedia(){
        double media = 0;
        return media = somaAvaliacoes / totalAvaliacoes;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getAnoLancamento() {
        return anoLancamento;
    }

    public void setAnoLancamento(int anoLancamento) {
        this.anoLancamento = anoLancamento;
    }

    public boolean isIncluidoPlano() {
        return incluidoPlano;
    }

    public void setIncluidoPlano(boolean incluidoPlano) {
        this.incluidoPlano = incluidoPlano;
    }

    public int getTotalAvaliacoes() {
        return totalAvaliacoes;
    }

    public void setTotalAvaliacoes(int totalAvaliacoes) {
        this.totalAvaliacoes = totalAvaliacoes;
    }

    public int getDuracaoMinutos() {
        return duracaoMinutos;
    }

    public void setDuracaoMinutos(int duracaoMinutos) {
        this.duracaoMinutos = duracaoMinutos;
    }

    public double getSomaAvaliacoes() {
        return somaAvaliacoes;
    }

    public void setSomaAvaliacoes(double somaAvaliacoes) {
        this.somaAvaliacoes = somaAvaliacoes;
    }


    @Override
    public int compareTo(Titulo o) {
        return this.getNome().compareTo(o.getNome());
    }
}
