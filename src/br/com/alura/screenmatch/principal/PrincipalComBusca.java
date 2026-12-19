
package br.com.alura.screenmatch.principal;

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

        // Como chamar a requisição
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://www.omdbapi.com/?t=" + busca + "&apikey=" + api))
                .build();

        System.out.println(request);

        // Como devolver a requisição
        client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenApply(HttpResponse::body)
                .thenAccept(System.out::println)
                .join();

        sc.close();
    }
}
