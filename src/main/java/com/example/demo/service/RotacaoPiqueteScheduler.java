package com.example.demo.service;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.example.demo.controller.PiqueteSseController;

@Component
public class RotacaoPiqueteScheduler {

    private final PiqueteSseController sseController;
    private final PiqueteService piqueteService;
    private int index = 0;

    public RotacaoPiqueteScheduler(PiqueteSseController sseController, PiqueteService piqueteService) {
        this.sseController = sseController;
        this.piqueteService = piqueteService;
    }

    @Scheduled(fixedRate = 20000)
    public void rotacionar() {
        Map<String, Object> evento = new HashMap<>();
        evento.put("mensagem", "Rotação de piquete executada");
        evento.put("timestamp", Instant.now().toString());
        evento.put("piquete_atual", piqueteService.getPiquete(index++));

        if (index >= piqueteService.getPiquetes().size()) index = 0;

        if (!piqueteService.getPiquetes().isEmpty()) sseController.enviarEvento(evento);
    }
}

