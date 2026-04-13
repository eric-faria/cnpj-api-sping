# 🍃 API Spring Boot (Kotlin) - Consumidor KMP (Backend)

Esta API Spring Boot foi desenvolvida como a etapa final da Prova de Conceito (POC) do **Kotlin Multiplatform (KMP)**. O seu propósito é representar o nosso Backend corporativo convencional (JVM) a consumir as regras de negócio partilhadas e centralizadas.

## 🎯 Objetivo da POC

Demonstrar que o mesmo código Kotlin, utilizado pela API Node.js (Frontend/BFF), é nativamente consumido pelo Backend sem qualquer atrito.

    Nota Arquitetural: Esta API é extremamente "magra". Ela não possui regras de cálculo de dígitos de CNPJ ou parsing de strings do Pix. Toda a responsabilidade de Core Business Logic está isolada e importada da biblioteca KMP (`@eric-faria/cnpj-validator-lib`).

## 🛠️ Stack Tecnológica

* **Runtime:** Java 17 (JVM)
* **Framework:** Spring Boot 3.4.0
* **Linguagem:** Kotlin
* **Build System:** Gradle Kotlin DSL
* **Gestão de Variáveis:** `dotenv-gradle` (Para leitura segura do Token de acesso ao Package Registry).

## 🔐 Configuração e Dependências

A biblioteca core encontra-se num Maven Registry privado hospedado no GitHub Packages. O Gradle requer autenticação para conseguir descarregar o ficheiro `.jar`.

1. Clone o repositório.
2. Crie um ficheiro `.env` na raiz do projeto com as suas credenciais do GitHub (Personal Access Token):
   ```env
   GITHUB_ACTOR=<seu_username>
   GITHUB_TOKEN=<seu_token_aqui>

## 📦 Executar Localmente

Para iniciar a aplicação, basta executar o wrapper do Gradle:
Bash

    ./gradlew bootRun

## 📡 Endpoints Disponíveis
### POST /api/validate

Valida um documento corporativo perante as regras centrais da biblioteca.

Payload de Exemplo:
```JSON

{
"type": "CNPJ",
"document": "12ABC34501DE35"
}
```
Resposta de Sucesso:
```JSON

{
"document": "12ABC34501DE35",
"type": "CNPJ",
"isValid": true,
"message": "CNPJ Alfanumérico validado com sucesso!"
}
```
---