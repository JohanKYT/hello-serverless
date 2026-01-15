package com.example.helloserverless;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import java.util.HashMap;
import java.util.Map;

public class Handler implements RequestHandler<Map<String, Object>, Map<String, Object>> {

    @Override
    public Map<String, Object> handleRequest(Map<String, Object> input, Context context) {
        // 1. Obtener el nombre desde los parámetros (si existen)
        String name = "Mundo";
        try {
            Map<String, String> queryStringParameters = (Map<String, String>) input.get("queryStringParameters");
            if (queryStringParameters != null && queryStringParameters.containsKey("name")) {
                name = queryStringParameters.get("name");
            }
        } catch (Exception e) {
            context.getLogger().log("Error leyendo parametros: " + e.getMessage());
        }

        // 2. Crear el cuerpo de la respuesta (JSON)
        String bodyContent = "{ \"message\": \"Hola " + name + "\"desde Serverless Framework te saludo, me llamo Kevin\" }";

        // 3. Crear la respuesta completa (Status + Headers + Body)
        Map<String, Object> response = new HashMap<>();
        response.put("statusCode", 200);

        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");
        response.put("headers", headers);

        response.put("body", bodyContent);

        return response;
    }
}