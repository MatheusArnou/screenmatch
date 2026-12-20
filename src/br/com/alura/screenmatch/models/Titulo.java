package br.com.alura.screenmatch.models;

import br.com.alura.screenmatch.excecao.ErroDeConversaoAnoExcepetion;
import com.google.gson.annotations.SerializedName;

public class Titulo implements Comparable<Titulo>{
    //@SerializedName("Title")
    private String nome;
    //@SerializedName("Year")
    private String anoRecebido;
    private int anoLancamento;
    private boolean incluidoPlano;
    private int totalAvaliacoes;
    private int duracaoMinutos;
    private double somaAvaliacoes;

    public Titulo(String nome, int anoLancamento) {
        this.nome = nome;
        this.anoLancamento = anoLancamento;
    }

    public Titulo(TituloOmDb tOmDb) {
        this.nome=tOmDb.title();
        if(tOmDb.year().length()>4){
            throw new ErroDeConversaoAnoExcepetion("impossível converter o ano, formado não suportado.");
        }
        this.anoLancamento= Integer.valueOf(tOmDb.year());
        this.duracaoMinutos = Integer.valueOf(tOmDb.runtime().substring(0,3));
        //this.duracaoMinutos= Integer.valueOf(tOmDb.runtime().split(" ")[0]);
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

    public void converterAno() {
        if (anoRecebido != null && anoRecebido.length() >= 4) {
            anoLancamento = Integer.parseInt(anoRecebido.substring(0, 3));
        }
    }


    @Override
    public int compareTo(Titulo o) {
        return this.getNome().compareTo(o.getNome());
    }

    @Override
    public String toString() {
        return "(nome = " + nome + '\'' + ", anoLancamento = " + anoLancamento + ", duração =  " + duracaoMinutos + ")";
    }
}
