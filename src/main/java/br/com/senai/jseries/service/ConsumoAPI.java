package br.com.senai.jseries.service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsumoAPI {
    //separar responsabilidades
    public String obterDados(String endereco){
        HttpClient client = HttpClient.newHttpClient(); //cliente
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(endereco)).build(); //requisição
        HttpResponse<String> response = null; //resposta
        try{
            response = client.send(request, HttpResponse.BodyHandlers.ofString());
        }catch(IOException e){
            throw new RuntimeException();
        }catch(InterruptedException e){
            throw new RuntimeException();
        }
        String json = response.body();
        return json;
    }
}
