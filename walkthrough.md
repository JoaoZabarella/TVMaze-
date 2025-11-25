# Guia Passo a Passo: TVMaze API

Este guia descreve como configurar, executar e testar a aplicação TVMaze API.

## 1. Pré-requisitos

Certifique-se de ter instalado em sua máquina:
-   **Java JDK 21**
-   **Git**
-   **Postman** (para testar as requisições)

## 2. Clonar o Repositório

Abra o terminal e execute o seguinte comando para clonar o repositório (caso ainda não tenha feito):

```bash
git clone <URL_DO_SEU_REPOSITORIO>
cd TVMaze
```

## 3. Compilar o Projeto

O projeto utiliza o Maven Wrapper, então não é necessário ter o Maven instalado globalmente. Execute o comando abaixo para limpar e instalar as dependências:

**Windows (PowerShell/CMD):**
```powershell
.\mvnw.cmd clean install
```

**Linux/Mac:**
```bash
./mvnw clean install
```

Se o build for bem-sucedido, você verá uma mensagem `BUILD SUCCESS`.

## 4. Executar a Aplicação

Para iniciar a aplicação, utilize o comando:

**Windows:**
```powershell
.\mvnw.cmd spring-boot:run
```

**Linux/Mac:**
```bash
./mvnw spring-boot:run
```

A aplicação iniciará na porta **8080** (padrão).

## 5. Testar com Postman

A API utiliza autenticação JWT. Siga a ordem abaixo para testar.

### A. Registrar um Usuário (Register)

Crie uma nova requisição no Postman:
-   **Método:** `POST`
-   **URL:** `http://localhost:8080/auth/register`
-   **Body:** Selecione `raw` e `JSON`.

```json
{
    "username": "usuario_teste",
    "password": "senha123"
}
```

**Resposta Esperada:** Status `200 OK` com os dados do usuário criado.

### B. Fazer Login (Login)

-   **Método:** `POST`
-   **URL:** `http://localhost:8080/auth/login`
-   **Body:** `raw` / `JSON`.

```json
{
    "username": "usuario_teste",
    "password": "senha123"
}
```

**Resposta Esperada:** Status `200 OK` contendo o `accessToken`.
**Copie este token.**

### C. Acessar Rota Protegida (Ex: Listar Catálogo)

Para acessar qualquer rota em `/api/catalog`, você precisa enviar o token.

-   **Método:** `GET`
-   **URL:** `http://localhost:8080/api/catalog`
-   **Authorization:**
    -   Selecione a aba **Auth** ou **Authorization**.
    -   Tipo: **Bearer Token**.
    -   Cole o token copiado no campo **Token**.

**Resposta Esperada:** Status `200 OK` com a lista de séries (pode estar vazia inicialmente).

### D. Importar Série (Exemplo)

-   **Método:** `POST`
-   **URL:** `http://localhost:8080/api/catalog/import/1` (Importa a série com ID 1 do TVMaze externo)
-   **Authorization:** Bearer Token (mesmo token do login).

**Resposta Esperada:** Status `200 OK` com os detalhes da série importada.

---

## Solução de Problemas Comuns

-   **Erro de Porta em Uso:** Se a porta 8080 estiver ocupada, feche o processo que a está utilizando ou altere a porta no `application.properties` (`server.port=8081`).
-   **Erro de Conexão com Banco de Dados:** Verifique se as configurações do MySQL no `application.properties` estão corretas e se o serviço do MySQL está rodando.
