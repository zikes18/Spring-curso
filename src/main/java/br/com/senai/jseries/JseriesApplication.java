package br.com.senai.jseries;

import br.com.senai.jseries.model.DadosSerie;
import br.com.senai.jseries.service.ConsumoAPI;
import br.com.senai.jseries.service.ConverteDados;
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

        //var json = consumoAPI.obterDados("https://www.omdbapi.com/?t=gilmore+girls&apikey=6585022c");
        var jsonson = consumoAPI.obterDados("https://www.omdbapi.com/?t=Django+Unchained&apikey=6585022c");
        //System.out.println(json);
        System.out.println(jsonson);
        //Dever de casa: Transformar esse JSON em objetos Java com Jackson.
        //Qual a diferença entre @JsonProperty e @JsonAlias?
        //Ajudam a mapear campos Java JSON
        //JsonAlias -> pode ser apelidado
        //JsonProperty -> não permite apelido
        //API criada em Spring = @JsonProperty
        //Buscar uma API Web Externa de Pokemon = @JsonAlias
        ConverteDados conversor = new ConverteDados();
        DadosSerie dados = conversor.obterdados(jsonson, DadosSerie.class);
        System.out.println(dados);

    }


}
