package org.example.ibm_project.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.net.http.HttpClient;

@Slf4j
@Service
public class HuggingFaceService {
    @Value("${huggingface.chat.api-key}")
    private String apiKey;
    @Value("${huggingface.chat.url}")
    private String chatUrl;


    public String analyzeComments(String message) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            String payload = getPayload(message);
            ResponseEntity<String> response = RestClient.create().post()
                    .uri(chatUrl)
                    .header("Authorization", "Bearer " + apiKey)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(payload)
                    .retrieve()
                    .toEntity(String.class);
            if (response.getStatusCode().value() == 200) {
                JsonNode node = objectMapper.readTree(response.getBody());
                return node.path("choices")
                        .get(0)
                        .path("message")
                        .path("content")
                        .asText();
            } else if (response.getStatusCode().value() == 503) {
                log.warn("Model is loading, please retry");
                return "Model loading - please retry in 20 seconds";
            } else {
                log.error("Error from HuggingFace: {}", response.getBody());
                return "Error analyzing comment";
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "Error from HuggingFace";
        }
    }

    private static String getPayload(String message) {
        String prompt = message.replace("\\", "\\\\").replace("\"", "\\\"");
        return """
                {
                  "model": "deepseek-ai/DeepSeek-R1:fastest",
                  "messages": [
                    { "role": "user", "content": "%s" }
                  ]
                }
                """.formatted(prompt);
    }
}
