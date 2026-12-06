package br.edu.poo.m0022.config;

import io.github.cdimascio.dotenv.Dotenv;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Conexao com o MySQL. Na primeira execucao cria o banco e as tabelas
 * automaticamente (o arquivo database/schema.sql e apenas um backup do script).
 * Se o .env nao existir, usa valores padrao (localhost, root, sem senha).
 */
public final class ConexaoDB {
    private static final Dotenv DOTENV = Dotenv.configure().ignoreIfMissing().load();
    private static final String PARAMS = "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Sao_Paulo";
    private static boolean inicializado = false;

    private ConexaoDB() {}

    public static Connection getConnection() throws SQLException {
        inicializar();
        return DriverManager.getConnection(url(true), env("DB_USER", "root"), env("DB_PASSWORD", ""));
    }

    /** Cria o banco, as tabelas e as categorias iniciais, se ainda nao existirem. */
    public static synchronized void inicializar() throws SQLException {
        if (inicializado) return;
        String db = env("DB_NAME", "deyvid_bike_store");
        if (!db.matches("[A-Za-z0-9_]+"))
            throw new SQLException("DB_NAME invalido: use apenas letras, numeros e underscore.");
        try (Connection con = DriverManager.getConnection(url(false), env("DB_USER", "root"), env("DB_PASSWORD", ""));
             Statement st = con.createStatement()) {
            st.execute("CREATE DATABASE IF NOT EXISTS `" + db + "` CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci");
            st.execute("USE `" + db + "`");
            st.execute("CREATE TABLE IF NOT EXISTS categorias ("
                + "id BIGINT AUTO_INCREMENT PRIMARY KEY,"
                + "nome VARCHAR(80) NOT NULL UNIQUE,"
                + "descricao VARCHAR(255))");
            st.execute("CREATE TABLE IF NOT EXISTS produtos ("
                + "id BIGINT AUTO_INCREMENT PRIMARY KEY,"
                + "nome VARCHAR(120) NOT NULL,"
                + "descricao VARCHAR(255),"
                + "preco DECIMAL(10,2) NOT NULL,"
                + "quantidade INT NOT NULL DEFAULT 0,"
                + "categoria_id BIGINT NOT NULL,"
                + "CONSTRAINT fk_produto_categoria FOREIGN KEY (categoria_id) REFERENCES categorias(id)"
                + " ON UPDATE CASCADE ON DELETE RESTRICT,"
                + "CONSTRAINT chk_produto_preco CHECK (preco >= 0),"
                + "CONSTRAINT chk_produto_quantidade CHECK (quantidade >= 0))");
            st.execute("INSERT IGNORE INTO categorias (nome, descricao) VALUES "
                + "('Bicicletas','Bicicletas completas para diferentes modalidades'),"
                + "('Componentes','Pecas e componentes para bicicletas'),"
                + "('Acessorios','Acessorios para ciclistas')");
        }
        inicializado = true;
    }

    private static String url(boolean comBanco) {
        return "jdbc:mysql://" + env("DB_HOST", "localhost") + ":" + env("DB_PORT", "3306") + "/"
            + (comBanco ? env("DB_NAME", "deyvid_bike_store") : "") + PARAMS;
    }

    private static String env(String key, String fallback) {
        String value = DOTENV.get(key);
        if (value == null || value.isBlank()) value = System.getenv(key);
        return value == null || value.isBlank() ? fallback : value;
    }
}
