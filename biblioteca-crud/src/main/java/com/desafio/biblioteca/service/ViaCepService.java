package com.desafio.biblioteca.service;

import com.desafio.biblioteca.model.Endereco;
import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;

public class ViaCepService {
    private final HttpClient client = HttpClient.newHttpClient();
    private final Gson gson = new Gson();

    public Endereco buscarEndereco(String cep) throws IOException, InterruptedException {
        String cepLimpo = cep.replaceAll("[^0-9]", "");

        if (cepLimpo.length() != 8) {
            throw new IllegalArgumentException("CEP inválido. Digite 8 números.");
        }

        String url = "https://viacep.com.br/ws/" + cepLimpo + "/json/";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        Map<?, ?> resposta = gson.fromJson(response.body(), Map.class);
        if (resposta.containsKey("erro")) {
            throw new IllegalArgumentException("CEP não encontrado.");
        }

        return gson.fromJson(response.body(), Endereco.class);
    }
}
