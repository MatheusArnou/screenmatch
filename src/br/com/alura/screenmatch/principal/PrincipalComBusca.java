package br.com.alura.screenmatch.principal;

import br.com.alura.screenmatch.excecao.ErroDeConversaoAnoExcepetion;
import br.com.alura.screenmatch.models.Titulo;
import br.com.alura.screenmatch.models.TituloOmDb;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class PrincipalComBusca {
    public static void main(String[] args) {

        String api = "90d873fe";

        Scanner sc = new Scanner(System.in);

        System.out.println("Buscar: ");
        String busca = sc.nextLine().replace(" ", "+");
        try {
            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://www.omdbapi.com/?t=" + busca + "&apikey=" + api))
                    .build();

            System.out.println(request);

            HttpResponse<String> response = client
                    .sendAsync(request, HttpResponse.BodyHandlers.ofString())
                    .join();

            String json = response.body();

            System.out.println(json);

            Gson gson = new GsonBuilder()
                    .setFieldNamingPolicy(FieldNamingPolicy.UPPER_CAMEL_CASE).create();

            //Titulo t = gson.fromJson(json, Titulo.class);
//        Titulo t = gson.fromJson(json, Titulo.class);
//        t.converterAno();
//        System.out.println(t);

            TituloOmDb tOmDb = gson.fromJson(json, TituloOmDb.class);
            System.out.println(tOmDb);

            //Com split
            //System.out.println(t);

            // tente criar um Titulo

            Titulo t = new Titulo(tOmDb);
            System.out.println("Titulo convertido");
            System.out.println(t);
        } // tem erro? Exibe qual erro
        catch (ErroDeConversaoAnoExcepetion e){
            System.out.println(e.getMessage());
        }
    }
}