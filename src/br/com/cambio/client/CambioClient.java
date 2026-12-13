package br.com.cambio.client;

//Apis de Conexão
import br.com.cambio.model.Cotacao;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URI;
import java.io.IOException;

//Api Gson
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class CambioClient {
    
    //Declaração de objetos
    private static final String urlBase = "https://economia.awesomeapi.com.br/json/last/";
    private HttpClient cliente;
    private Gson gson;
    
    //Metodo para cambio
    public CambioClient(){
        this.cliente = HttpClient.newHttpClient();
        this.gson = new Gson();
    }
    
    //Busca de cotação
    public Cotacao buscarCotacao(String parMoeda){
        //Montagem completa da URL
        URI endereco = URI.create(urlBase + parMoeda);
        
        //Criação do endereço
        HttpRequest requisicao = HttpRequest.newBuilder(endereco).GET().build();
        
        try{
            //Envio da requisição
            HttpResponse<String> resposta = cliente.send(requisicao, HttpResponse.BodyHandlers.ofString());
            
            //Teste de conexão.
            if(resposta.statusCode() !=  200){
                throw new IOException("Erro na API (" + endereco + ") " + ", codigo HTTP: " + resposta.statusCode());
            }
            
            //Extração do onjeto Json
            String chaveJson = parMoeda.replace("-", "");
            JsonObject jsonRaiz = JsonParser.parseString(resposta.body()).getAsJsonObject();
            JsonObject dadosMoeda = jsonRaiz.getAsJsonObject(chaveJson);
            
            return this.gson.fromJson(dadosMoeda, Cotacao.class);
        }catch(IOException | InterruptedException e){
            throw new RuntimeException("Erro ao consultar cotação na API: " + e.getMessage(), e);
        }
    }
}

