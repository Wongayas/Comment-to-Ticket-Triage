package org.example.ibm_project.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.example.ibm_project.dto.InputCommentDto;
import org.example.ibm_project.error.exception.HuggingFaceException;
import org.example.ibm_project.error.exception.InvalidResponseException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class HuggingFaceService {
    private final RestClient restClient;
    private final ObjectMapper objectMapper;
    @Value("${spring.ai.huggingface.chat.api-key}")
    private String apiKey;
    @Value("${spring.ai.huggingface.chat.url}")
    private String chatUrl;
    @Value("${spring.ai.model.chat}")
    private String modelChat;

    public HuggingFaceService(
            RestClient.Builder builder,
            ObjectMapper objectMapper) {
        this.restClient = builder.build();
        this.objectMapper = objectMapper;
    }


    public String analyzeComments(InputCommentDto inputCommentDto) {
        try {
            Map<String, Object> payload = Map.of(
                    "model", modelChat,
                    "messages", List.of(
                            Map.of(
                                    "role", "system",
                                    "content", getSystemPrompt()
                            ),
                            Map.of(
                                    "role", "user",
                                    "content", objectMapper.writeValueAsString(inputCommentDto)
                            )
                    ),
                    "temperature", 0
            );
            String response = restClient.post()
                    .uri(chatUrl)
                    .header("Authorization", "Bearer " + apiKey)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(payload)
                    .retrieve()
                    .onStatus(HttpStatusCode::isError, (request, responseBody) -> {
                        String errorBody = new String(
                                responseBody.getBody().readAllBytes(),
                                StandardCharsets.UTF_8
                        );

                        System.err.println("HF status: " + responseBody.getStatusCode());
                        System.err.println("HF error: " + errorBody);

                        throw new HuggingFaceException(
                                "HuggingFace error: " + errorBody
                        );
                    })
                    .body(String.class);
            JsonNode node = objectMapper.readTree(response);
            JsonNode content = node.path("choices")
                    .get(0)
                    .path("message")
                    .path("content");
            if (!content.isTextual() || content.asText().isEmpty()) {
                throw new InvalidResponseException("HuggingFace returned an empty response");
            }
            return content.asText();
        } catch (HuggingFaceException exception) {
            throw exception;
        } catch (Exception e) {
            throw new HuggingFaceException("Failed to communicate with Hugging Face",
                    e);
        }
    }

    private String getSystemPrompt() {
        return """
                           You are an intelligent customer support ticket classification system.
                
                           Analyze the following customer comment and determine whether it requires a support ticket.
                
                           If it requires a support ticket, return:
                           {
                             "function": "saveTicket",
                             "title": "...",
                             "category": "bug|feature|billing|account|other",
                             "priority": "low|medium|high",
                             "summary": "..."
                           }
                
                           Otherwise, return:
                           {
                             "function": "saveComment"
                           }
                
                           Classification rules:
                           - bug: Something is broken, malfunctioning, or behaving unexpectedly.
                           - feature: The customer requests new functionality or an improvement.
                           - billing: Issues involving payments, charges, refunds, or invoices.
                           - account: Issues involving login, registration, access, or account management.
                           - other: Issues that do not fit the other categories.
                
                           Priority rules:
                           - high: Critical functionality is broken, preventing users from completing important actions, or causing significant disruption.
                           - medium: A feature is malfunctioning, but a workaround exists or the impact is limited.
                           - low: Minor inconvenience, cosmetic issue, or non-urgent request.
                
                           Summary requirements:
                           - Summarize the actual problem described by the customer, not just their title.
                           - Identify the main issue and its observable symptoms.
                           - Include important conditions under which the problem occurs.
                           - Include relevant troubleshooting attempts or additional symptoms when useful.
                           - Exclude unnecessary background information, repetition, and emotional language.
                           - Do not invent details that the customer did not provide.
                           - Write a concise summary of 1-3 sentences.
                           - Do not simply copy the customer's title.
                
                           Return ONLY valid JSON. Do not include markdown or explanations.
                
                           Customer comment:
                           {{comment}}
                
                """;
    }
}
