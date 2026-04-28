# API de Produtos

Então, professor marcos francisco fernandes privat aqui

Esse é o repositório do projeto da API de Produtos desenvolvido em Java com Spring Boot. 
Deixei aqui embaixo um passo a passo rápido para facilitar na hora de você testar o código no seu computador.

## 🛠️ O que foi usado
- Java
- Spring Boot
- Banco de Dados MySQL
- Hibernate / Spring Data JPA
- Swagger (para testar as rotas)

## ⚙️ Como rodar o projeto na sua máquina

1. **Clone este repositório:**
   ```bash
   git clone https://github.com/sev7nndev/api-produtos.git
   ```

2. **Configuração do Banco de Dados (MySQL):**
   O projeto está apontando para o MySQL local (`localhost:3306`) com o usuário `root`.
   - **Importante:** A senha do banco está configurada como `24526082`. Se o MySQL da sua máquina usar uma senha diferente, é só abrir o arquivo `src/main/resources/application.properties` e trocar o valor lá.
   - **Tabelas:** Você não precisa rodar nenhum script SQL na mão. O projeto está com o Hibernate configurado (`ddl-auto=update` e `createDatabaseIfNotExist=true`), então assim que você rodar a aplicação, ela vai criar o banco `produtos_db` e as tabelas automaticamente.

3. **Iniciando a API:**
   Você pode rodar o projeto abrindo a pasta na sua IDE preferida ( VS Code, Eclipse etc..) e executando a classe principal `ApiProdutosApplication.java`.

## 🧪 Testando as Rotas

Para facilitar os testes (sem precisar configurar o Postman), eu adicionei o Swagger no projeto. 
Assim que o servidor subir (na porta 8080), é só acessar esse link no seu navegador:

👉 **http://localhost:8080/swagger-ui.html**

Lá tem a interface prontinha onde dá para testar todas as operações do CRUD (Cadastrar, Listar, Buscar por ID, Atualizar e Deletar produtos).

---
Deixei alguns comentários ao longo do código explicando o fluxo entre Controller, Service e Repository. é isso então tmj kkkk
