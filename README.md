# 🏥 API de Controle de Produção Clínica

API REST desenvolvida em Java com Spring Boot para registrar e organizar os atendimentos realizados por profissionais de uma clínica.

O sistema permite manter informações de pacientes, profissionais e atendimentos, incluindo a classificação TEA/não TEA e as regras de duração das sessões.

## 🎯 Objetivo do projeto

O projeto busca substituir controles manuais em planilhas por uma aplicação estruturada, com persistência em banco de dados e acesso protegido por autenticação.

O sistema registra:
- Pacientes atendidos.
- Profissionais responsáveis.
- Data e dia da semana do atendimento.
- Classificação TEA/não TEA.
- Tempo de sessão conforme a classificação.

**Regras de duração:**
- Pacientes TEA: 60 minutos.
- Demais pacientes: 40 minutos.

O sistema tem como escopo o registro dos atendimentos. O cálculo de remuneração é de responsabilidade do setor financeiro.

## 🚀 Tecnologias utilizadas

- Java 21
- Spring Boot 4.0.1
- Spring Data JPA
- Hibernate
- MySQL 8
- Maven
- Spring Security
- JWT (JSON Web Token)
- VS Code
- Postman

## 🧱 Arquitetura

A aplicação utiliza arquitetura em camadas:

- **Controller:** recebe e responde às requisições HTTP.
- **Service:** concentra as regras de negócio.
- **Repository:** realiza o acesso aos dados.
- **Model:** representa as entidades.
- **DTO:** organiza os dados de entrada e saída.
- **Config:** concentra as configurações de segurança.

## 🔐 Autenticação e segurança

A API utiliza autenticação baseada em JWT.

Fluxo de autenticação:
1. O usuário envia suas credenciais pelo endpoint de login.
2. A aplicação valida as credenciais.
3. Em caso de sucesso, retorna um token JWT.
4. O token deve ser enviado no cabeçalho `Authorization` das requisições protegidas.

Formato do cabeçalho:

`Authorization: Bearer SEU_TOKEN`

As senhas e a chave JWT são configuradas por variáveis de ambiente, não devendo ser publicadas no repositório.

## 📌 Funcionalidades

- Consulta de pacientes.
- Busca de pacientes por ID e nome.
- Filtro de pacientes por classificação TEA.
- Consulta de profissionais.
- Busca de profissionais por ID e nome.
- Filtro de profissionais por especialidade.
- Autenticação de usuários.
- Geração e validação de tokens JWT.
- Registro de atendimentos.

## 🛠️ Pré-requisitos

Antes de executar o projeto, instale:

- JDK 21.
- Maven.
- MySQL 8.
- Git.
- Postman (para testar a API).

## ⚙️ Configuração do banco de dados

Crie o banco de dados no MySQL:

```sql
CREATE DATABASE controle_producao;
```

A aplicação utiliza as seguintes configurações:

- Banco: `controle_producao`
- Host: `localhost`
- Porta: `3306`
- Usuário: `root`

## 🔑 Variáveis de ambiente

Configure no Windows as variáveis de ambiente de usuário:

- `DB_PASSWORD`: senha do MySQL.
- `JWT_SECRET`: chave utilizada para assinatura dos tokens JWT.

Não coloque valores reais dessas variáveis no `application.properties` nem no GitHub.

## ▶️ Como executar o projeto

Clone o repositório:

```bash
git clone https://github.com/KVIANA83/controle-producao.git
```

Entre na pasta do projeto:

```bash
cd controle-producao/controle-producao
```

No PowerShell, carregue as variáveis de ambiente e execute:

```powershell
$env:DB_PASSWORD = [Environment]::GetEnvironmentVariable('DB_PASSWORD','User')
$env:JWT_SECRET = [Environment]::GetEnvironmentVariable('JWT_SECRET','User')
mvn spring-boot:run
```

A API ficará disponível em:

`http://localhost:8080`

## 🧪 Testes da API

Os testes manuais foram realizados utilizando o Postman.

Foram testados:

- Login e geração do token JWT.
- Consulta de pacientes.
- Consulta de profissionais.
- Busca por ID.
- Busca por nome.
- Filtros por classificação TEA/não TEA.
- Filtros por especialidade.

As requisições testadas retornaram respostas HTTP 200.

Também foi executado o teste automatizado do projeto com:

```bash
mvn clean test
```

Resultado: BUILD SUCCESS.

## 📂 Estrutura do projeto

```text
controle-producao/
├── controle-producao/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   └── resources/
│   │   └── test/
│   ├── pom.xml
│   └── mvnw
├── .gitignore
└── README.md
```

## 📌 Observações

- O projeto utiliza dados fictícios para testes.
- A configuração do banco de dados deve ser realizada localmente.
- As variáveis de ambiente devem ser configuradas antes da execução.
- A pasta `target` contém arquivos gerados pelo Maven e não precisa ser versionada.

## 👩‍💻 Autoria

Desenvolvido como projeto de estudo e aplicação prática de conhecimentos em Ciência da Computação, desenvolvimento backend, Java, Spring Boot, banco de dados e segurança de APIs.