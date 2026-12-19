package br.com.alura.screenmatch.principal;

import br.com.alura.screenmatch.models.Filme;
import br.com.alura.screenmatch.models.Serie;
import br.com.alura.screenmatch.models.Titulo;

import java.util.ArrayList;

public class PrincipalLista {
    public static void main(String[] args) {
        Filme meuFilme = new Filme("The Godfather",1970);
        meuFilme.avalia(7);
        Filme outroFilme = new Filme("Avatar",2023);
        outroFilme.avalia(5);
        Filme filmeMatheus = new Filme("O alto da compadecida",1999);
        filmeMatheus.avalia(10);
        Serie serie = new Serie("Lost",2000);
        Serie outraSerie = new Serie("Arcanjo Renegado", 2021);

        ArrayList<Titulo> list = new ArrayList<>();
        list.add(meuFilme);
        list.add(outroFilme);
        list.add(filmeMatheus);
        list.add(serie);
        list.add(outraSerie);

        //for each
        for(Titulo item: list){
            System.out.println(item.toString());
            if(item instanceof Filme f){
                System.out.println("Classificação: " + f.getClassificacao());
            }
        }

        //nomes.forEach(nome -> System.out.println(nome));
        //nomes.forEach(System.out::println);


    }
}
