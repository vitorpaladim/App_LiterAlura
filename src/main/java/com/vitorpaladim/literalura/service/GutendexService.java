package com.vitorpaladim.literalura.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.vitorpaladim.literalura.dto.GutendexResponse;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

@Service
public class GutendexService {
    
    private static final String BASE_URL = "https://gutendex.com/books/";
    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;
    
    public GutendexService() {
        this.httpClient = HttpClient.newHttpClient();
        this.objectMapper = new ObjectMapper();
    }
    
    public GutendexResponse buscarLivroPorTitulo(String titulo) {
        try {
            String tituloEncoded = URLEncoder.encode(titulo, StandardCharsets.UTF_8);
            String url = BASE_URL + "?search=" + tituloEncoded;
            
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();
            
            HttpResponse<String> response = httpClient.send(request, 
                    HttpResponse.BodyHandlers.ofString());
            
            if (response.statusCode() == 200) {
                return objectMapper.readValue(response.body(), GutendexResponse.class);
            } else {
                System.err.println("Erro na requisição: " + response.statusCode());
                return null;
            }
            
        } catch (Exception e) {
            System.err.println("Erro ao buscar livro: " + e.getMessage());
            return null;
        }
    }
}
