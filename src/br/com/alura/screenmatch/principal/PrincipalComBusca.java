package br.com.alura.screenmatch.principal;

import br.com.alura.screenmatch.models.Titulo;
import com.google.gson.Gson;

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

        Gson gson = new Gson();

        //Titulo t = gson.fromJson(json, Titulo.class);
        Titulo t = gson.fromJson(json, Titulo.class);
        t.converterAno();
        System.out.println(t);
    }
}