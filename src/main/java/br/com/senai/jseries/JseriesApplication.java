package br.com.senai.jseries;

import br.com.senai.jseries.service.ConsumoAPI;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@SpringBootApplication
public class JseriesApplication implements CommandLineRunner {

	public static void main(String[] args) {SpringApplication.run(JseriesApplication.class, args);}

    @Override
    public void run(String... args){
        System.out.println("Salve para o console.");
        var consumoAPI = new ConsumoAPI();

        var json = consumoAPI.obterDados("https://www.omdbapi.com/?t=gilmore+girls&apikey=6585022c");
        var json2 = consumoAPI.obterDados("http://www.omdbapi.com/?i=tt0903747");
        System.out.println(json);
        System.out.println(json2);
        //Dever de casa: Transformar esse JSON em objetos Java com Jackson.

    }


}
