package br.com.alura.screenmatch.service;

public class FiltroRecomendacao {

    public void filtro(Classificavel c){
        if(c.getClassificacao() >= 4){
            System.out.println("Está entre os preferidos da galera");
        } else if (c.getClassificacao() >= 2) {
            System.out.println("Bem avaliado pela rapaizada");
        } else {
            System.out.println("Coloque na lista para assistir");
        }
    }
}
