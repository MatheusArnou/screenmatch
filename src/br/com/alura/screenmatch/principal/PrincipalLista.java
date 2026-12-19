package br.com.alura.screenmatch.principal;

import br.com.alura.screenmatch.models.Filme;
import br.com.alura.screenmatch.models.Serie;
import br.com.alura.screenmatch.models.Titulo;

import java.util.ArrayList;
import java.util.Collections;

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

        ArrayList<String> buscaArtistas = new ArrayList<>();
        buscaArtistas.add("Will Smith");
        buscaArtistas.add("Scarlett Johansson");
        buscaArtistas.add("Leonardo DiCaprio");
        buscaArtistas.add("Margot Robbie");
        buscaArtistas.add("Dwayne Johnson");
        buscaArtistas.add("Tom Hanks");
        buscaArtistas.add("Zendaya");
        buscaArtistas.add("Keanu Reeves");
        buscaArtistas.add("Emma Stone");
        buscaArtistas.add("Brad Pitt");
        buscaArtistas.add("Anne Hathaway");
        buscaArtistas.add("Robert Downey Jr.");
        buscaArtistas.add("Viola Davis");
        buscaArtistas.add("Wagner Moura");
        buscaArtistas.add("Fernanda Montenegro");
        System.out.println(buscaArtistas);

        Collections.sort(buscaArtistas);
        System.out.println("Depois de organizado: ");
        System.out.println(buscaArtistas);

        System.out.println("Ordenação de objetos");
        Collections.sort(list);
        System.out.println(list);


    }
}
