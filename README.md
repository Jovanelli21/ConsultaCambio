💱 Consultor de Câmbio (Java SE)

Aplicação de linha de comando (CLI) desenvolvida em Java puro (Java SE) para consulta de cotações de moedas em tempo real e conversão de valores, aplicando conceitos fundamentais de Programação Orientada a Objetos, consumo de APIs REST, manipulação de JSON e cache em memória com controle de expiração (TTL).

🎯 Objetivo do Projeto

Consolidar a base do ecossistema Java sem o uso de frameworks externos (como Spring), implementando manualmente:

Requisições HTTP nativas;

Desserialização de estruturas JSON dinâmicas;

Arquitetura organizada em camadas;

Gerenciamento de cache em memória para otimização de requisições de rede.

🛠️ Tecnologias e Recursos Utilizados

Java 17+ (Uso de Records, Switch Expressions, var, etc.)

java.net.http: HttpClient, HttpRequest e HttpResponse para comunicação síncrona com a API.

Google Gson: Gson, JsonParser e JsonObject para navegação e mapeamento do JSON retornado.

java.time: LocalDateTime e Duration para cálculo de validade (TTL) dos registros em cache.

java.util: Map / HashMap para armazenamento em memória e Scanner para interação via console.

API Externa: AwesomeAPI - Economia

🏗️ Arquitetura do Projeto

O código está estruturado seguindo a separação de responsabilidades:

src/
└── br/com/cambio/
    ├── client/
    │   └── CambioClient.java      # Comunicação HTTP e parse do JSON da AwesomeAPI
    ├── consultor/
    │   └── Main.java              # Interface CLI (Scanner), menu e cálculo de conversão
    ├── model/
    │   ├── Cotacao.java           # Record imutável representando os dados da moeda
    │   └── RegistroCache.java     # Record que encapsula a Cotacao e o timestamp da consulta
    └── service/
        └── CambioService.java     # Regra de negócio e gerenciamento de cache com TTL


⚙️ Como Funciona o Cache (TTL)

Ao solicitar uma cotação (ex: USD-BRL), o CambioService verifica se o par de moedas já existe no HashMap.

Caso exista, calcula a diferença entre o horário atual (LocalDateTime.now()) e o momento em que o dado foi armazenado (Duration.between).

Cache Hit ([CACHE]): Se o tempo decorrido for menor que o limite configurado, o valor em memória é retornado instantaneamente sem acionar a API.

Cache Miss / Expirado ([API]): Caso não exista ou tenha expirado, o CambioClient busca a cotação atualizada na AwesomeAPI, atualiza o registro no mapa e retorna o novo valor.

🚀 Como Executar

Pré-requisitos

JDK 17 ou superior instalado.

Biblioteca Gson (gson-2.x.x.jar) adicionada ao Classpath / dependências do projeto.

Passo a passo

Clone este repositório:

git clone https://github.com/Jovanelli21/ConsultaCambio.git


Abra o projeto na sua IDE de preferência (NetBeans, IntelliJ IDEA ou Eclipse).

Certifique-se de que a dependência do Gson está vinculada ao projeto.

Execute a classe br.com.cambio.consultor.Main.

💻 Exemplo de Uso

=== CONSULTOR DE CÂMBIO ===
1 - Dólar (USD -> BRL)
2 - Euro (EUR -> BRL)
3 - Libra Esterlina (GBP -> BRL)
0 - Sair
Escolha uma opção: 1
[API] Buscando cotação atualizada...
Cotação atual (Dólar Americano/Real Brasileiro): R$ 5,74
Digite o valor em Reais (R$) que deseja converter: 10
R$ 10,00 equivalem a 1,74 USD


👨‍💻 Autor

Desenvolvido por Jovanelli — https://github.com/Jovanelli21/
