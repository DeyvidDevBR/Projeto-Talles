# Deyvid Bike Store

Sistema de gerenciamento de loja de bicicletas desenvolvido por **Deyvid Francisco Ferreira Da Silva**, matricula **2026130022**. Pacote raiz Java: `br.edu.poo.m0022`.

## Recursos
- CRUD completo de Categorias e Produtos.
- Relacionamento 1:N: uma categoria possui varios produtos; cada produto pertence a uma categoria.
- MySQL com JDBC e consultas `PreparedStatement`.
- Validacao de campos obrigatorios, preco nao negativo, estoque nao negativo e IDs existentes.
- Menu interativo no terminal.
- Consumo da API externa ViaCEP para consultar endereco por CEP.
- Configuracoes externas em `.env`.
- Maven para dependencias e execucao.

## Requisitos
- JDK 17 ou superior.
- Maven 3.8 ou superior.
- MySQL Server 8.0 ou superior.
- Internet para consultar a API ViaCEP.

Dependencias Maven: MySQL Connector/J 9.5.0 e dotenv-java 3.0.0. O Java 17 ja inclui `HttpClient`, utilizado na integracao ViaCEP.

## Instalar e executar
1. Instale e inicie o MySQL.
2. Abra o MySQL Workbench ou terminal e execute o arquivo `database/schema.sql` completo. Ele cria o banco `deyvid_bike_store`, as tabelas e tres categorias iniciais.
3. Na raiz do projeto, abra `.env` e ajuste `DB_USER` e `DB_PASSWORD` para as credenciais do seu MySQL:
   ```env
   DB_HOST=localhost
   DB_PORT=3306
   DB_NAME=deyvid_bike_store
   DB_USER=root
   DB_PASSWORD=123456
   ```
4. Abra o terminal na pasta do projeto e rode:
   ```bash
   mvn clean compile
   mvn exec:java
   ```
5. Use o menu para cadastrar categorias, produtos, consultar registros e consultar CEP.

O arquivo `.env` fornecido usa `root` e senha local de exemplo `123456`. Troque pela senha real da sua instalacao. O `.env` esta no `.gitignore` e nao deve ser publicado. O `.env.example` pode ser enviado ao GitHub.

## Estrutura
```text
DeyvidBikeStore/
├── database/schema.sql
├── src/main/java/br/edu/poo/m0022/
│   ├── Main.java
│   ├── dao/ (CategoriaDAO, ProdutoDAO)
│   ├── database/ (ConnectionFactory)
│   ├── model/ (Categoria, Produto)
│   ├── service/ (ViaCepService)
│   └── util/ (Validacao)
├── .env
├── .env.example
├── .gitignore
├── pom.xml
└── README.md
```

## Publicar no GitHub
Crie um repositorio **publico** chamado `DeyvidBikeStore`. Na pasta do projeto:
```bash
git init
git add .
git commit -m "feat: estrutura inicial do Deyvid Bike Store"
git branch -M main
git remote add origin https://github.com/SEU-USUARIO/DeyvidBikeStore.git
git push -u origin main
```
Substitua `SEU-USUARIO` pelo seu usuario do GitHub. Para registrar o desenvolvimento, faca commits reais a cada etapa concluida; nao crie commits retroativos simulando datas ou trabalho que nao ocorreu.

## Relacionamento e regras
- `produtos.categoria_id` referencia `categorias.id`.
- O banco bloqueia a exclusao de uma categoria que ainda tenha produtos.
- O preco e a quantidade nao podem ser negativos.
- A consulta ViaCEP exige internet; os recursos de CRUD funcionam localmente com MySQL.
- Projeto sem Docker.
