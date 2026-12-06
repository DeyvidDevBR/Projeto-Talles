package br.edu.poo.m0022.service;

import br.edu.poo.m0022.util.Validador;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

/** Consome a API publica ViaCEP e le o JSON com Gson. */
public class ViaCepService {
    private final HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();

    public record Endereco(String cep, String logradouro, String bairro, String cidade, String uf) {
        @Override public String toString() {
            return logradouro + ", " + bairro + " - " + cidade + "/" + uf + " (CEP " + cep + ")";
        }
    }

    public Endereco consultar(String cep) throws IOException, InterruptedException {
        String limpo = Validador.cep(cep);
        HttpRequest req = HttpRequest.newBuilder().uri(URI.create("https://viacep.com.br/ws/" + limpo + "/json/"))
            .timeout(Duration.ofSeconds(15)).header("Accept", "application/json").GET().build();
        HttpResponse<String> res = client.send(req, HttpResponse.BodyHandlers.ofString());
        if (res.statusCode() != 200) throw new IOException("API ViaCEP respondeu status " + res.statusCode());
        JsonObject json = JsonParser.parseString(res.body()).getAsJsonObject();
        if (json.has("erro")) throw new IllegalArgumentException("CEP nao encontrado.");
        return new Endereco(campo(json, "cep"), campo(json, "logradouro"), campo(json, "bairro"),
                            campo(json, "localidade"), campo(json, "uf"));
    }

    private String campo(JsonObject json, String nome) {
        if (!json.has(nome) || json.get(nome).isJsonNull()) return "Nao informado";
        String v = json.get(nome).getAsString();
        return v.isBlank() ? "Nao informado" : v;
    }
}
