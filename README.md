# 🌦️ Atividade 01 — API REST de Clima com Spring Boot

## 📋 Descrição do Projeto
Esta é uma API REST desenvolvida em **Spring Boot** para consultar e disponibilizar informações meteorológicas da cidade de **Belo Horizonte - MG**. A aplicação consome dados de uma API meteorológica externa e os expõe através de um endpoint próprio.

## 👥 Integrantes da Dupla
* Marcelo Gomes de Oliveira Junior
* Victor Cândido Leite

## 🛠️ Tecnologias e Dependências Utilizadas
* **Java** (JDK 25)
* **Spring Boot**
* **Spring Web** (Para criação dos endpoints REST)
* **Maven** (Gerenciamento de dependências e build)
* *(Adicione aqui outras bibliotecas que utilizar, como Lombok, webclient, etc)*

## 🔑 Configuração da API Key
Para que a aplicação consiga consultar os dados meteorológicos, é necessário configurar a chave da API externa (API Key).

1. No seu projeto, localize ou crie o arquivo `src/main/resources/application.properties`.
2. Adicione a sua chave de API conforme o exemplo abaixo (ajuste o nome da propriedade conforme o que você definiu na sua classe `ClimaService`):

```properties
# Exemplo de configuração (Não faça commit da sua chave real no GitHub!)
api.clima.url=URL_BASE_DA_API_ESCOLHIDA
```

> **⚠️ Aviso:** Nunca exponha sua API Key publicamente. No ambiente de produção, é recomendado o uso de variáveis de ambiente.

## ▶️ Como executar o projeto localmente

### Pré-requisitos
* Java 25 ou superior instalado.
* Maven instalado (ou utilize o Maven Wrapper `mvnw` incluso no projeto).

### Passos para execução
1. Clone este repositório:
   ```bash
   git clone <link-do-seu-repositorio>
   ```
2. Acesse a pasta do projeto:
   ```bash
   cd <nome-da-pasta-do-projeto>
   ```
3. Compile e execute a aplicação usando o Maven Wrapper:
   ```bash
   ./mvnw spring-boot:run
   ```
   *(No Windows, utilize `mvnw.cmd spring-boot:run`)*

4. A aplicação estará rodando na porta padrão (geralmente `http://localhost:8080`).

## 🌐 Documentação dos Endpoints

### Consultar clima de Belo Horizonte
Retorna as condições meteorológicas atuais de Belo Horizonte.

* **URL:** `/clima` *(ou `/clima/belo-horizonte` — atualize com o caminho exato que você implementou no seu `Controller`)*
* **Método HTTP:** `GET`
* **Resposta de Sucesso (Exemplo):**
  * **Código:** `200 OK`
  * **Corpo (JSON):**
    ```json
    {
      "cidade": "Belo Horizonte",
      "localizacao": "-19.9208, -43.9378",
      "temperaturaAtual": 25.5,
      "temperaturaMaxima": 28.0,
      "temperaturaMinima": 18.0,
      "umidade": 60,
      "velocidadeVento": 15.2,
      "direcaoVento": "NE",
      "condicao": "Céu limpo",
      "descricao": "Dia ensolarado sem nuvens",
      "dataHoraConsulta": "2026-08-24T20:17:13"
    }
    ```

### ⚠️ Tratamento de Erros Implementado
A aplicação possui tratamento para lidar com indisponibilidade do serviço externo:
* **400 Bad Request:** Caso os parâmetros enviados sejam inválidos.
* **500 / 503 Internal Server Error / Service Unavailable:** Falha na comunicação com a API externa de clima.
