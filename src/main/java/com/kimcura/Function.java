package com.kimcura;

import com.kimcura.iagenerador.entity.EjercicioEntity;
import com.kimcura.iagenerador.service.ChatGPTService;
import com.kimcura.iagenerador.service.EjercicioService;
import com.microsoft.azure.functions.ExecutionContext;
import com.microsoft.azure.functions.HttpMethod;
import com.microsoft.azure.functions.HttpRequestMessage;
import com.microsoft.azure.functions.HttpResponseMessage;
import com.microsoft.azure.functions.HttpStatus;
import com.microsoft.azure.functions.annotation.AuthorizationLevel;
import com.microsoft.azure.functions.annotation.FunctionName;
import com.microsoft.azure.functions.annotation.HttpTrigger;
import com.microsoft.azure.functions.annotation.TimerTrigger;

import java.util.Optional;
import java.util.UUID;

public class Function {

   private final EjercicioService ejecricioService;

    public Function() {
        this.ejecricioService = new EjercicioService();
    }

    @FunctionName("generateMathExercises")
    public HttpResponseMessage run(
            @HttpTrigger(
                    name = "req",
                    methods = {HttpMethod.GET, HttpMethod.POST},
                    authLevel = AuthorizationLevel.FUNCTION
            )
            HttpRequestMessage<Optional<String>> request,
            final ExecutionContext context
    ) {

        context.getLogger().info("Invocando Azure Function: Generate Math Exercises");

        try {
            // Parámetros esperados
            String level = request.getQueryParameters().get("nivel");
            String quantityStr = request.getQueryParameters().get("cantidad");

            if (level == null || quantityStr == null) {
                return request.createResponseBuilder(HttpStatus.BAD_REQUEST)
                        .body("Debes enviar los parámetros 'nivel' y 'cantidad'")
                        .build();
            }

            int quantity = Integer.parseInt(quantityStr);

            // Creamos la request para la IA
            EjercicioEntity ejercicioEntity = new EjercicioEntity();
            ejercicioEntity.setId(UUID.randomUUID());
            ejercicioEntity.setLevel(level);

            // Genera + guarda automáticamente
            int recordsCreated = ejecricioService.generateAndSave(ejercicioEntity);

            return request.createResponseBuilder(HttpStatus.OK)
                    .body("✅ Ejercicios generados y almacenados: " + recordsCreated)
                    .header("Content-Type", "text/plain")
                    .build();

        } catch (Exception e) {
            context.getLogger().severe("❌ Error: " + e.getMessage());

            return request.createResponseBuilder(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al generar ejercicios: " + e.getMessage())
                    .build();
        }
    }

}
