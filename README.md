# API-Eleitor

Uma API RESTful desenvolvida em Java utilizando o framework Spring Boot para o gerenciamento de registros de eleitores[cite: 1, 2]. Este projeto implementa as operações fundamentais de CRUD (Create, Read, Update, Delete) e adota uma arquitetura em camadas bem definida[cite: 1].

Para garantir a confiabilidade e qualidade do código, o projeto conta com uma suíte de testes abrangente, contemplando tanto testes unitários quanto testes de integração.

## 🛠️ Tecnologias Utilizadas

*   **Linguagem:** Java[cite: 1, 2, 3, 4, 5, 6]
*   **Framework Principal:** Spring Boot[cite: 1, 6]
*   **Persistência de Dados:** Spring Data JPA / Hibernate[cite: 2, 3]
*   **Gerenciador de Dependências:** Maven
*   **Testes:** JUnit 5, Mockito, Spring Boot Test[cite: 5, 6]

## 🗂️ Estrutura do Projeto

O projeto segue uma arquitetura baseada no padrão MVC e responsabilidades divididas por pacotes:

*   `com.eleicao.controllers`: Contém o `EleitorController`, responsável por mapear os endpoints da API e lidar com as requisições HTTP[cite: 1].
*   `com.eleicao.models`: Define a entidade `Eleitor`, mapeada para a tabela `eleitores` no banco de dados[cite: 2].
*   `com.eleicao.repositories`: Contém o `EleitorRepository`, interface que estende `JpaRepository` para abstração do acesso a dados[cite: 3].
*   `com.eleicao.services`: Contém o `EleitorService`, onde se concentra a regra de negócio da aplicação[cite: 4].
*   **Pacote de Testes (`src/test/java`)**:
    *   `controllers`: Testes unitários utilizando MockMvc e Mockito (`EleitorControllerTeste`)[cite: 5].
    *   `integracao`: Testes de integração avaliando o ciclo completo da requisição utilizando RestTemplate (`EleitorIntegracaoTeste`)[cite: 6].

## 🚀 Endpoints da API

A API base está configurada no caminho `/api/eleitores`[cite: 1].

*   **`POST /novo`**
    *   Cadastra um novo eleitor[cite: 1].
    *   Corpo da requisição: Objeto JSON representando o Eleitor[cite: 1, 2].
*   **`GET /`**
    *   Retorna a lista de todos os eleitores cadastrados[cite: 1].
*   **`GET /{codigo}`**
    *   Busca e retorna um eleitor específico baseado no seu código de identificação[cite: 1].
    *   Retorna status `400 Bad Request` se o código for negativo, ou `404 Not Found` se não existir[cite: 1, 5].
*   **`PUT /update/{codigo}`**
    *   Atualiza os dados de um eleitor existente identificado pelo código[cite: 1].
*   **`DELETE /delete/{codigo}`**
    *   Remove um eleitor do banco de dados utilizando o seu código[cite: 1].

## ⚙️ Como Executar o Projeto

1. Clone este repositório.
2. Navegue até a pasta raiz do projeto.
3. Para iniciar a aplicação, utilize o Maven Wrapper incluído no projeto:
   ```bash
   ./mvnw spring-boot:run
A API estará disponível em http://localhost:8080/api/eleitores (porta padrão do Spring Boot).

🧪 Como Executar os Testes
O projeto possui cobertura de testes para cenários de sucesso e falha nas requisições da API[cite: 5, 6]. Para rodar a suíte de testes, execute:

Bash
./mvnw test