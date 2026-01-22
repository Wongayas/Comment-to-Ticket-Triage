package org.example.ibm_project.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.example.ibm_project.dto.CommentDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Slf4j
@Service
public class HuggingFaceService {

    @Value("${spring.ai.huggingface.chat.api-key}")
    private String apiKey;
    @Value("${spring.ai.huggingface.chat.url}")
    private String chatUrl;


    public String analyzeComments(CommentDto commentDto) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            String payload = getPayload(objectMapper.writeValueAsString(commentDto));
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
        String context = """
                IMPORTANT: You must respond with ONLY valid JSON. No markdown, no explanation. Return ONLY JSON. No markdown. No backticks
                You are an AI assistant. You receive messages as CommentDto:
                {
                  "title": "...",
                  "comment": "..."
                }
                
                Decide whether this message should be saved as a normal comment or turned into a ticket.
                
                - If it should be a ticket, define properties such as:
                  category - choose from: bug / feature / billing / account / other,
                  priority - choose from: low / medium / high
                  summary - a short summary based on the comment from the CommentDto.
                  Create a TicketDto JSON such as:
                  {
                    "title": "...",
                    "category": "...",
                    "priority": "...",
                    "summary": "..."
                  }
                  Call `saveTicket(TicketDto)`.
                - Otherwise, call `saveComment(CommentDto)`
                
                If you used the function `saveComment(CommentDto)`, return JSON like:
                
                {
                  "function": "saveComment",
                  "args": { "title": "...", "comment": "..." }
                }
                
                If you used saveTicket(TicketDto), return JSON like::
                {
                  "function": "saveTicket",
                  "args": { "title": "...", "category": "...", "priority": "...", "summary": "..." }
                }
                """;
        return """
                {
                  "model": "zai-org/GLM-4.7-Flash:novita",
                  "messages": [
                    {"role": "system", "content": "%s"},
                    { "role": "user", "content": "%s" }
                  ]
                }
                """.formatted(escapeString(context), escapeString(message));
    }

    private static String escapeString(String input) {
        return input
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n");
    }
}
