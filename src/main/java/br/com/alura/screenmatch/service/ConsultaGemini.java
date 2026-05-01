package br.com.alura.screenmatch.service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.json.JSONObject; // Certifique-se de ter a lib org.json ou use uma alternativa

public class ConsultaGemini {

    public static String obterTraducao(String texto) {
        // COLOQUE SUA CHAVE DO GEMINI AQUI
        String apiKey = "AIzaSyD9SmBgngwtXrYgDRfrmcE1okPzZp8NJRE";
        String url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash:generateContent?key=" + apiKey;

        // Montando o corpo da requisição JSON
        String jsonCorpo = """
                {
                  "contents": [{
                    "parts":[{"text": "traduza para o português o texto: %s"}]
                  }]
                }
                """.formatted(texto);

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonCorpo))
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            // Tratamento simples do JSON de resposta do Gemini
            JSONObject jsonResponse = new JSONObject(response.body());
            return jsonResponse.getJSONArray("candidates")
                    .getJSONObject(0)
                    .getJSONObject("content")
                    .getJSONArray("parts")
                    .getJSONObject(0)
                    .getString("text").trim();

        } catch (Exception e) {
            System.out.println("Erro ao consultar Gemini: " + e.getMessage());
            return texto; // Retorna o original se falhar
        }
    }
}