
# Implementação de Servidor HTTP com Sockets em Java

Este projeto demonstra a implementação de um servidor HTTP básico utilizando Sockets em Java, além de diferentes abordagens para realizar requisições HTTP.

## Conceitos Fundamentais

### Sockets

Sockets são pontos de comunicação bidirecionais entre dois programas executando em uma rede. No Java, existem duas classes principais para trabalhar com Sockets:

- `ServerSocket`: Utilizada para criar um servidor que escuta por conexões em uma porta específica
- `Socket`: Utilizada para estabelecer conexões entre cliente e servidor

### Servidor HTTP (ServerMenuItemsSocket)

O servidor implementado possui as seguintes características:

1. **Pool de Threads**
    - Utiliza `ExecutorService` para gerenciar múltiplas conexões simultâneas
    - Configurado com um pool fixo de 50 threads

2. **Aceitação de Conexões**
    - O servidor escuta na porta 8000
    - Utiliza `server.accept()` para aceitar novas conexões de clientes

3. **Processamento de Requisições HTTP**
    - Parse do cabeçalho HTTP
    - Suporte aos métodos GET e POST
    - Manipulação de corpo da requisição para requisições POST
    - Retorno de diferentes códigos de status HTTP (200, 201, 400, 404)

4. **Endpoints Implementados**
    - GET /menuItems: Lista todos os itens do menu
    - GET /menuItems/total: Retorna o total de itens
    - POST /menuItems: Adiciona um novo item ao menu

## Implementações de Cliente

### 1. ClientMenuItemsSocket

Demonstra uma implementação básica de cliente usando Socket puro:
- Estabelece conexão TCP com o servidor
- Envia requisição HTTP formatada manualmente
- Lê a resposta do servidor usando `InputStream`

### 2. ClientMenuItems

Implementação moderna utilizando `HttpClient` do Java:
- Utiliza a API `java.net.http.HttpClient`
- Construção de requisições usando `HttpRequest.Builder`
- Processamento de respostas com `HttpResponse`

### 3. Exemplos de Consumo de API Externa

O projeto também inclui exemplos de consumo da API ViaCEP usando diferentes abordagens:

1. **ClientViaCepWithURL**:
    - Utiliza a classe tradicional `URL`
    - Leitura do stream de dados com `Scanner`

2. **ClientViaCepWithURI**:
    - Implementação moderna com `HttpClient`
    - Utiliza `URI` para definir o endpoint
    - Processamento da resposta com `BodyHandlers`

## Boas Práticas Implementadas

1. **Tratamento de Recursos**
    - Uso de try-with-resources para fechamento automático de conexões
    - Gerenciamento adequado de streams de entrada/saída

2. **Concorrência**
    - Utilização de thread pool para melhor gerenciamento de recursos
    - Processamento assíncrono de múltiplas conexões

3. **Separação de Responsabilidades**
    - Métodos específicos para diferentes endpoints
    - Classe separada para gerenciamento de dados (Database)

4. **Serialização JSON**
    - Utilização da biblioteca Gson para conversão entre objetos Java e JSON