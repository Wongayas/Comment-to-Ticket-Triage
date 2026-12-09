package org.example.ibm_project.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.ibm_project.contants.TicketCategory;
import org.example.ibm_project.contants.TicketPriority;
import org.example.ibm_project.database.entity.CommentEntity;
import org.example.ibm_project.database.entity.TicketEntity;
import org.example.ibm_project.dto.InputCommentDto;
import org.example.ibm_project.dto.OutputCommentDto;
import org.example.ibm_project.dto.TicketDto;
import org.example.ibm_project.error.exception.FieldIsEmptyException;
import org.example.ibm_project.error.exception.InvalidResponseException;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class DecisionMaker {
    private final CommentService commentService;
    private final HuggingFaceService huggingFaceService;
    public final static ObjectMapper objectMapper = new ObjectMapper();

    public Object decisionMakerHelper(InputCommentDto message) {

        validateInput(message);
        String response = huggingFaceService.analyzeComments(message);

        System.out.println(response);
        JsonNode jsonNode = parseResponse(response);
        System.out.println(jsonNode.asText());
        String function = requireField(jsonNode, "function");

        return switch (function) {
            case "saveComment" -> saveComment(message);
            case "saveTicket" -> saveTicket(jsonNode, message);
            default -> throw new InvalidResponseException("Invalid function");
        };
    }

    private void validateInput(InputCommentDto message) {

        if (message == null ||
                message.title() == null ||
                message.title().isBlank() ||
                message.comment() == null ||
                message.comment().isBlank()) {

            throw new FieldIsEmptyException();
        }
    }

    private JsonNode parseResponse(String response) {
        try {
            return objectMapper.readTree(response);
        } catch (Exception e) {
            throw new InvalidResponseException("AI returned an invalid response");
        }
    }

    private String requireField(JsonNode node, String field) {
        JsonNode required = node.findValue(field);
        if (required == null || !required.isTextual() || required.asText().isEmpty()) {
            throw new InvalidResponseException("Missing or invalid field: " + field);
        }
        return required.asText().trim();
    }

    private OutputCommentDto saveComment(InputCommentDto message) {
        CommentEntity commentEntity = commentService.saveComment(message);
        log.info("Saved comment with ID {}", commentEntity.getCommentId());
        return OutputCommentDto.builder()
                .id(commentEntity.getCommentId())
                .title(commentEntity.getTitle())
                .comment(commentEntity.getComment())
                .build();
    }

    private TicketDto saveTicket(JsonNode args, InputCommentDto message) {
        String title = requireField(args, "title");
        String category = requireField(args, "category");
        String priority = requireField(args, "priority");
        String summary = requireField(args, "summary");

        TicketCategory ticketCategory;
        TicketPriority ticketPriority;
        try {
            ticketCategory = TicketCategory.valueOf(category.toUpperCase());
            ticketPriority = TicketPriority.valueOf(priority.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new InvalidResponseException("Invalid ticket category or priority");
        }
        TicketDto ticketDto = TicketDto.builder()
                .title(title)
                .summary(summary)
                .category(ticketCategory.name().toLowerCase())
                .priority(ticketPriority.name().toLowerCase())
                .build();
        TicketEntity ticketEntity = commentService.saveTicket(ticketDto, message);
        log.info("Created ticket with ID {}", ticketEntity.getTicketId());
        return TicketDto.builder()
                .id(ticketEntity.getTicketId())
                .title(ticketEntity.getTitle())
                .summary(ticketEntity.getSummary())
                .category(ticketEntity.getCategory())
                .priority(ticketEntity.getPriority())
                .build();
    }
}
