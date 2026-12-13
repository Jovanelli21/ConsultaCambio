package br.com.cambio.service;

import br.com.cambio.client.CambioClient;
import br.com.cambio.model.RegistroCache;
import br.com.cambio.model.Cotacao;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class CambioService {
    //Criação de objeto
    private final CambioClient client = new CambioClient();
    private final Map<String, RegistroCache> cache = new HashMap<>();
    private static final long tempoExpiracaoSegundos = 15;
    
    //Método de cotação
    public Cotacao obterCotacao(String parMoedas){
        //Verificação de existência
        if (cache.containsKey(parMoedas)){
            RegistroCache registro = cache.get(parMoedas);
            
            //Calculo dos segundos passados
            long segundosPassados = Duration.between(registro.horaConsulta(), LocalDateTime.now()).toSeconds();
            
            //Retorno do Cache
            if(segundosPassados < tempoExpiracaoSegundos){
                System.out.println("[Cache]... " + registro.cotacao());
            }
        }
        
        //Busca na API
        System.out.println("[API] Buscando cotacao atualizada...");
        Cotacao novaCotacao = client.buscarCotacao(parMoedas);
        cache.put(parMoedas, new RegistroCache(novaCotacao, LocalDateTime.now()));
        
        return novaCotacao;
    }
}
