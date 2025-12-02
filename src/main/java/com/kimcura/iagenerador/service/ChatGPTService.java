package com.kimcura.iagenerador.service;

import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URI;

public class ChatGPTService {

    private static final String API_KEY = System.getenv("OPENAI_API_KEY");

    public String generateExercise(String level) throws Exception {

        String prompt = "Genera un ejercicio de matemáticas para " + level +
                        " según currículo MINEDUC Chile, incluyendo su solución.";

        String body = String.format("""
        {
          "model": "gpt-4.1-mini",
          "messages": [
            { "role": "user", "content": "%s" }
          ]
        }
        """, prompt);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.openai.com/v1/chat/completions"))
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + API_KEY)
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();

        HttpClient client = HttpClient.newHttpClient();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        return response.body();
    }
    
}
