
package br.com.alura.screenmatch.principal;

import br.com.alura.screenmatch.excecao.ErroDeConversaoAnoExcepetion;
import br.com.alura.screenmatch.models.Titulo;
import br.com.alura.screenmatch.models.TituloOmDb;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PrincipalComBusca {
    public static void main(String[] args) {

        Gson gson = new GsonBuilder()
                .setFieldNamingPolicy(FieldNamingPolicy.UPPER_CAMEL_CASE)
                .setPrettyPrinting()
                .create();

        List<Titulo> titulos = new ArrayList<>();
        String api = "90d873fe";
        String busca = "";

        Scanner sc = new Scanner(System.in);

        while (!busca.equalsIgnoreCase("sair")) {

            System.out.println("Buscar: ");
            busca = sc.nextLine().replace(" ", "+");

            if (busca.equalsIgnoreCase("sair")) {
                break;
            }

            try {
                HttpClient client = HttpClient.newHttpClient();

                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create("https://www.omdbapi.com/?t=" + busca + "&apikey=" + api))
                        .build();

                HttpResponse<String> response = client
                        .sendAsync(request, HttpResponse.BodyHandlers.ofString())
                        .join();

                String json = response.body();

                TituloOmDb tOmDb = gson.fromJson(json, TituloOmDb.class);

                Titulo t = new Titulo(tOmDb);

                titulos.add(t);

                System.out.println("Título convertido:");
                System.out.println(t);

            } catch (ErroDeConversaoAnoExcepetion e) {
                System.out.println(e.getMessage());
            }
        }

        System.out.println("Filmes pesquisados:");
        System.out.println(titulos);

        try {
            FileWriter escrita = new FileWriter("filmes.json");
            escrita.write(gson.toJson(titulos));
            escrita.close();

            System.out.println("Arquivo gerado com sucesso!");

        } catch (IOException e) {
            System.out.println("Erro ao gerar o JSON: " + e.getMessage());
        }

        sc.close();
    }
}
