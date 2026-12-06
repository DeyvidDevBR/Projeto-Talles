# Deyvid Bike Store

Aplicação Java de console com **CRUD completo** de duas entidades relacionadas (**Categoria** 1:N **Produto**),
integração com **MySQL via JDBC** e consumo da API pública **ViaCEP** para consultar endereço por CEP.

Desenvolvido por **Deyvid Francisco Ferreira Da Silva**, matrícula **2026130022**. Pacote raiz: `br.edu.poo.m0022`.

## Tecnologias
- Java 17
- Maven
- MySQL (JDBC - `mysql-connector-j`)
- `dotenv-java` (leitura do `.env`)
- `gson` (leitura do JSON do ViaCEP)
- API externa: [ViaCEP](https://viacep.com.br)

## Pré-requisitos
1. **JDK 17** ou superior (`java -version`)
2. **Maven 3.8+** (`mvn -version`)
3. **MySQL 8+** rodando em `localhost:3306` com o usuário `root` **sem senha**
   (padrão do XAMPP/MariaDB e do MySQL do Homebrew). Se o seu `root` tem senha, preencha `DB_PASSWORD` no `.env`.
4. Conexão com a internet (para baixar as dependências do Maven e para o ViaCEP)

> O banco `deyvid_bike_store` e as tabelas são **criados automaticamente** na primeira execução.
> O arquivo `database/schema.sql` é apenas um backup do script.

## Instalação das ferramentas

**Windows**
```powershell
winget install EclipseAdoptium.Temurin.17.JDK
winget install Oracle.MySQL
```
Maven: baixe o ZIP em <https://maven.apache.org/download.cgi>, extraia (ex.: `C:\tools\maven`) e adicione a pasta `bin` ao `PATH`.
(Alternativa: `choco install temurin17 maven mysql`.) Ou instale o XAMPP e inicie o MySQL pelo painel.

**Linux (Debian/Ubuntu)**
```bash
sudo apt update
sudo apt install -y git default-jdk maven mariadb-server
sudo systemctl enable --now mysql
```
Fedora: `sudo dnf install -y java-17-openjdk-devel maven mysql-server && sudo systemctl enable --now mysqld`

**macOS (Homebrew)**
```bash
brew install openjdk@17 maven mysql
brew services start mysql
sudo ln -sfn "$(brew --prefix openjdk@17)/libexec/openjdk.jdk" /Library/Java/JavaVirtualMachines/openjdk-17.jdk
```

## Configuração
Copie o arquivo de exemplo (já vem com valores reais):

```bash
# Linux / macOS
cp .env.example .env
# Windows (cmd)
copy .env.example .env
```

Conteúdo do `.env`:

```
DB_HOST=localhost
DB_PORT=3306
DB_NAME=deyvid_bike_store
DB_USER=root
DB_PASSWORD=
```

Se o `.env` não existir, o programa usa esses mesmos valores como padrão.

## Como executar

### MySQL
Verifique se o MySQL está rodando: Windows → serviço `MySQL80` (ou XAMPP); Linux → `sudo systemctl start mysql`; macOS → `brew services start mysql`.

**Somente Linux (Ubuntu/Debian):** o `root` usa autenticação por socket e não aceita login com senha via JDBC. Deixe-o com senha vazia e login por senha:
```bash
# MySQL
sudo mysql -e "ALTER USER 'root'@'localhost' IDENTIFIED WITH mysql_native_password BY '';"
# MariaDB
sudo mysql -e "ALTER USER 'root'@'localhost' IDENTIFIED VIA mysql_native_password USING PASSWORD('');"
sudo mysql -e "FLUSH PRIVILEGES;"
mysql -u root
```
> Se o MySQL recusar senha vazia (política de senha), defina uma senha e coloque-a em `DB_PASSWORD` no `.env`.

### Sistema
```bash
mvn clean compile exec:java
```

Atalhos que já fazem a verificação do Java/Maven e criam o `.env` se faltar:
```bash
./run.sh      # Linux / macOS (se der "Permission denied": chmod +x run.sh)
run.bat       # Windows
```

Ou abra o projeto em uma IDE (IntelliJ/Eclipse/VS Code) e execute a classe `br.edu.poo.m0022.Main`.

## Estrutura

```
src/main/java/br/edu/poo/m0022
├── Main.java                  # ponto de entrada
├── config/ConexaoDB.java      # conexão e criação do banco/tabelas
├── model/                     # Categoria, Produto
├── dao/                       # CategoriaDAO, ProdutoDAO (JDBC + PreparedStatement)
├── service/ViaCepService.java # consumo da API ViaCEP (Gson)
├── util/Validador.java        # campos obrigatórios, preço, estoque, ID, CEP
└── view/Menu.java             # menu interativo (Scanner)
```

Na raiz: `pom.xml`, `.env.example`, `run.sh`, `run.bat`, `database/schema.sql` (backup) e `.mvn/jvm.config` (força UTF-8).

## Tabelas

**categorias**: `id`, `nome` (único), `descricao`

**produtos**: `id`, `nome`, `descricao`, `preco`, `quantidade`,
`categoria_id` (FK → categorias.id)

Três categorias iniciais são criadas: Bicicletas, Componentes e Acessorios.

## Como usar
O menu principal tem três opções: **Categorias**, **Produtos** e **Consultar CEP (ViaCEP)**. Categorias e Produtos permitem
cadastrar, listar, buscar por ID, atualizar e excluir.

- Ao consultar um CEP (ex.: `01001000`), o sistema chama o **ViaCEP** e mostra logradouro, bairro, cidade e UF.
- Não é possível cadastrar produto em categoria inexistente.
- Não é possível excluir uma categoria que ainda tenha produtos.

## Validações
Campos obrigatórios, preço não negativo, estoque não negativo, IDs numéricos e existentes, CEP (8 dígitos),
categoria duplicada e tratamento de erros de banco e de internet.

## Solução de problemas
| Sintoma | Solução |
|---------|---------|
| `Falha na conexao: Access denied` | Usuário/senha do `.env` não conferem com o MySQL (no Linux, veja a seção MySQL). |
| `Communications link failure` | MySQL não está rodando. Inicie o serviço. |
| `mvn` / `java` não reconhecido | Ferramenta fora do `PATH`; instale e abra um novo terminal. |
| `release version 17 not supported` | JDK anterior ao 17. Confira `java -version` e `mvn -version`. |
| Acentos estranhos no Windows | Use `run.bat` (ativa UTF-8) ou rode `chcp 65001` antes. |
| `Erro ao acessar ViaCEP` | Sem internet; o CRUD continua funcionando. |

## Publicar no GitHub
```bash
git init
git add .
git commit -m "feat: estrutura inicial do Deyvid Bike Store"
git branch -M main
git remote add origin https://github.com/DeyvidDevBR/DeyvidBikeStore.git
git push -u origin main
```
O `.env` está no `.gitignore` e não deve ser publicado; o `.env.example` pode ser enviado.
