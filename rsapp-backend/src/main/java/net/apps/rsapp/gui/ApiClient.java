package net.apps.rsapp.gui;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import net.apps.rsapp.dto.ReservaSalaDTO;
import net.apps.rsapp.dto.SalaDTO;
import net.apps.rsapp.dto.UsuarioDTO;

/**
 * Cliente para comunicação com a API REST do sistema de reservas
 */
public class ApiClient {
    
    private static final String BASE_URL = "http://localhost:8080";
    private static final HttpClient httpClient = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();
    
    private static final ObjectMapper objectMapper = new ObjectMapper()
            .registerModule(new JavaTimeModule());
    
    // ========== USUÁRIOS ==========
    
    /**
     * Busca todos os usuários
     */
    public static List<UsuarioDTO> buscarUsuarios() throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/usuarios"))
                .GET()
                .header("Content-Type", "application/json")
                .build();
        
        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        
        if (response.statusCode() == 200) {
            UsuarioDTO[] usuarios = objectMapper.readValue(response.body(), UsuarioDTO[].class);
            return Arrays.asList(usuarios);
        } else {
            throw new RuntimeException("Erro ao buscar usuários: " + response.statusCode());
        }
    }
    
    /**
     * Cria um novo usuário
     */
    public static UsuarioDTO criarUsuario(UsuarioDTO usuario) throws IOException, InterruptedException {
        String json = objectMapper.writeValueAsString(usuario);
        
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/usuarios"))
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .header("Content-Type", "application/json")
                .build();
        
        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        
        if (response.statusCode() == 201) {
            return objectMapper.readValue(response.body(), UsuarioDTO.class);
        } else {
            throw new RuntimeException("Erro ao criar usuário: " + response.statusCode() + " - " + response.body());
        }
    }

    /*
     * Deleta usuario
     */

    public static String deletarUsuario(String usuarioId) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(BASE_URL + "/usuarios/" + usuarioId))
            .DELETE()
            .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
    
        if (response.statusCode() == 200) {
            return response.body();
        } else {
            throw new RuntimeException("Erro ao deletar usuário! Verifique se o usuário não tem nenhuma reserva ativa!");
        }
}
    
    // ========== SALAS ==========
    
    /**
     * Busca todas as salas
     */
    public static List<SalaDTO> buscarSalas() throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/sala"))
                .GET()
                .header("Content-Type", "application/json")
                .build();
        
        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        
        if (response.statusCode() == 200) {
            SalaDTO[] salas = objectMapper.readValue(response.body(), SalaDTO[].class);
            return Arrays.asList(salas);
        } else {
            throw new RuntimeException("Erro ao buscar salas: " + response.statusCode());
        }
    }
    
    /**
     * Cria uma nova sala
     */
    public static SalaDTO criarSala(SalaDTO sala) throws IOException, InterruptedException {
        String json = objectMapper.writeValueAsString(sala);
        
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/sala"))
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .header("Content-Type", "application/json")
                .build();
        
        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        
        if (response.statusCode() == 201) {
            return objectMapper.readValue(response.body(), SalaDTO.class);
        } else {
            throw new RuntimeException("Erro ao criar sala: " + response.statusCode() + " - " + response.body());
        }
    }

    public static String deletarSala(String siglaCampi, String idBloco, Integer nmrSala) 
    throws IOException, InterruptedException {

        String siglaCampiCodificado = URLEncoder.encode(siglaCampi, StandardCharsets.UTF_8);
        String idBlocoCodificado = URLEncoder.encode(idBloco, StandardCharsets.UTF_8);
    
        String url = BASE_URL + "/sala/" + siglaCampiCodificado + "/" + idBlocoCodificado + "/" + nmrSala;

        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(url))
            .DELETE()
        .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() == 200) {
            return response.body();
        } else {
            throw new RuntimeException("Erro ao deletar sala: " + response.statusCode());
        }
    }
    
    
    // ========== RESERVAS ==========
    
    /**
     * Busca todas as reservas
     */
    public static List<ReservaSalaDTO> buscarReservas() throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/reserva-sala"))
                .GET()
                .header("Content-Type", "application/json")
                .build();
        
        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        
        if (response.statusCode() == 200) {
            ReservaSalaDTO[] reservas = objectMapper.readValue(response.body(), ReservaSalaDTO[].class);
            return Arrays.asList(reservas);
        } else {
            throw new RuntimeException("Erro ao buscar reservas: " + response.statusCode());
        }
    }
    
    /**
     * Cria uma nova reserva
     */
    public static ReservaSalaDTO criarReserva(ReservaSalaDTO reserva) throws IOException, InterruptedException {
        String json = objectMapper.writeValueAsString(reserva);
        
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/reserva-sala"))
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .header("Content-Type", "application/json")
                .build();
        
        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        
        if (response.statusCode() == 200) {
            return objectMapper.readValue(response.body(), ReservaSalaDTO.class);
        } else {
            throw new RuntimeException("Erro ao criar reserva: " + response.statusCode() + " - " + response.body());
        }
    }

    public static String deletarReserva(String emailUsuario, String siglaCampi, String idBloco, int nmrSala) 
    throws IOException, InterruptedException {

        String emailCodificado = URLEncoder.encode(emailUsuario, StandardCharsets.UTF_8);
        String siglaCampiCodificado = URLEncoder.encode(siglaCampi, StandardCharsets.UTF_8);
        String idBlocoCodificado = URLEncoder.encode(idBloco, StandardCharsets.UTF_8);
    
        String url = BASE_URL + "/reserva-sala/" + emailCodificado + "/" + 
        siglaCampiCodificado + "/" + idBlocoCodificado + "/" + nmrSala;


        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(url))
            .DELETE()
        .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() == 200) {
            return response.body();
        } else {
            throw new RuntimeException("Erro ao deletar reserva: " + response.statusCode());
        }
    }

    // ========== MÉTODOS AUXILIARES ==========
    
    /**
     * Testa a conexão com a API
     */
    public static boolean testarConexao() {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/usuarios"))
                    .GET()
                    .timeout(Duration.ofSeconds(5))
                    .build();
            
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            return response.statusCode() == 200;
        } catch (Exception e) {
            return false;
        }
    }
}
