package com.kimcura.iagenerador.service;

import com.kimcura.iagenerador.entity.EjercicioEntity;
import com.kimcura.iagenerador.repository.EjercicioRepository;

public class EjercicioService {

    private final EjercicioRepository repository;
    private final ChatGPTService chatGPTService;

    public EjercicioService() {
        this.repository = null;
        this.chatGPTService = new ChatGPTService();
    }

    public EjercicioService(EjercicioRepository repository,
                               ChatGPTService chatGPTService) {
        this.repository = repository;
        this.chatGPTService = chatGPTService;
    }

    public void generateAndSave(String level) throws Exception {

        String response = chatGPTService.generateExercise(level);

        String exercise = response;
        String solution = "Solución incluida en la respuesta de la IA";

        EjercicioEntity mathExercise = new EjercicioEntity(
                level,
                exercise,
                solution,
                "ChatGPT"
        );

        repository.save(mathExercise);
    }

}
