package com.example.demomvc.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;

@RestController
public class HomeController {

    @GetMapping("/")
    public Map<String, Object> home() {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Bem-vindo à API REST de Gerenciamento de Tarefas!");
        response.put("status", "OK");
        response.put("timestamp", java.time.LocalDateTime.now());
        response.put("endpoints", getAvailableEndpoints());
        
        return response;
    }
    
    private Map<String, String> getAvailableEndpoints() {
        Map<String, String> endpoints = new HashMap<>();
        endpoints.put("GET /", "Página inicial da API");
        endpoints.put("GET /tarefas", "Listar todas as tarefas");
        endpoints.put("GET /tarefas/{id}", "Buscar tarefa por ID");
        endpoints.put("POST /tarefas", "Criar nova tarefa");
        endpoints.put("PUT /tarefas/{id}", "Atualizar tarefa");
        endpoints.put("DELETE /tarefas/{id}", "Excluir tarefa");
        
        return endpoints;
    }
}