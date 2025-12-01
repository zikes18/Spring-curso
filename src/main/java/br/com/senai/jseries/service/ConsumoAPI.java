package br.com.senai.jseries.service;

import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service
public class ConsumoAPI {
    //separar responsabilidades
    public String obterDados(String endereco){
        HttpClient client = HttpClient.newHttpClient(); //cliente
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(endereco)).build(); //requisição
        HttpResponse<String> response = null; //resposta
        try{
            response = client.send(request, HttpResponse.BodyHandlers.ofString());
        }catch(IOException | InterruptedException e){
            throw new RuntimeException("Erro ao consumir", e);
        }
        return response.body();
    }
}
