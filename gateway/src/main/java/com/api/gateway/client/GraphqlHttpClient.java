package com.api.gateway.client;

import com.api.gateway.exception.GatewayException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class GraphqlHttpClient {

    private final RestClient restClient;
    private final ObjectMapper objectMapper;

    public GraphqlHttpClient(RestClient.Builder restClientBuilder, ObjectMapper objectMapper) {
        this.restClient = restClientBuilder.build();
        this.objectMapper = objectMapper;
    }

    public JsonNode execute(String url, String query) {
        JsonNode response = restClient.post()
                .uri(url)
                .body(Map.of("query", query))
                .retrieve()
                .body(JsonNode.class);

        if (response == null) {
            throw new GatewayException("El servicio remoto no devolvio respuesta");
        }

        JsonNode errors = response.get("errors");
        if (errors != null && errors.isArray() && !errors.isEmpty()) {
            String message = errors.get(0).path("message").asText("Error consultando servicio remoto");
            throw new GatewayException(message);
        }

        return response.path("data");
    }

    public <T> T convert(JsonNode node, Class<T> type) {
        return objectMapper.convertValue(node, type);
    }
}
