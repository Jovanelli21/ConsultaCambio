package br.com.cambio.consultor;

import br.com.cambio.model.Cotacao;
import br.com.cambio.service.CambioService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //Instanciação dos Objetos
        Scanner entrada = new Scanner(System.in);
        CambioService service = new CambioService();
        int opcao = -1;
    
        while(opcao != 0){
            System.out.println("\n=== CONSULTOR DE CAMBIO ===");
            System.out.println("1 - Dolar (USD -> BRL)");
            System.out.println("2 - Euro (EUR -> BRL)");
            System.out.println("3 - Libra Esterlina (GBP -> BRL)");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opcao: ");
            
            //Entrada de opções.
            opcao = entrada.nextInt();
            
            if(opcao == 0){
                System.out.println("Encerrando...");
            }
            
            //Mapeamento dos pares de moedas da API
            String parMoedas = switch(opcao){
                case 1 -> "USD-BRL";
                case 2 -> "EUR-BRL";
                case 3 -> "GBP-BRL";
                default -> null;
            };
            
            if(parMoedas == null){
                System.out.println("Opcao inválida");
                continue;
            }
            
            //Busca da Cotação
            Cotacao cotacao = service.obterCotacao(parMoedas);
            double taxa = Double.parseDouble(cotacao.bid());
            
            //Entrada dis valores
            System.out.printf("Cotacao atual (%s): R$ %.2f%n", cotacao.name(), taxa);
            System.out.print("Digite o valor em Reais (R$) que deseja converter: ");
            double valorReais = entrada.nextDouble();
            
            //Cálculo e exibição de resultado
            double valorConvertido = valorReais / taxa;
            System.out.printf("R$ %.2f equivalem a %.2f %s%n", valorReais, valorConvertido, cotacao.code());
        }
    }        
}
