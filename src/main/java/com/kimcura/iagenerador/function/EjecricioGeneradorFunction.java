package com.kimcura.iagenerador.function;

import com.microsoft.azure.functions.*;
import com.microsoft.azure.functions.annotation.*;

import com.kimcura.iagenerador.service.ChatGPTService;
import com.kimcura.iagenerador.service.EjercicioService;
import com.kimcura.iagenerador.repository.EjercicioRepository;

import java.util.Optional;

public class EjecricioGeneradorFunction {

    @FunctionName("generateExercise")
    public HttpResponseMessage run(
            @HttpTrigger(
                    name = "req",
                    methods = { HttpMethod.GET, HttpMethod.POST },
                    authLevel = AuthorizationLevel.FUNCTION
            )
            HttpRequestMessage<Optional<String>> request,
            final ExecutionContext context
    ) {

        context.getLogger().info("Generando ejercicio matemático con ChatGPT...");

        try {
            String level = request.getQueryParameters()
                    .getOrDefault("level", "8° Básico");

            ChatGPTService chatService = new ChatGPTService();

            // Por ahora es null, luego lo conectamos a JPA
            EjercicioRepository repository = null;

            EjercicioService service =
                    new EjercicioService(repository, chatService);

            service.generateAndSave(level);

            return request.createResponseBuilder(HttpStatus.OK)
                    .body("Ejercicio generado y enviado a la base de datos para: " + level)
                    .build();

        } catch (Exception e) {
            return request.createResponseBuilder(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error: " + e.getMessage())
                    .build();
        }
    }

}