package org.example.ibm_project.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.ibm_project.database.entity.CommentEntity;
import org.example.ibm_project.database.entity.TicketEntity;
import org.example.ibm_project.dto.CommentDto;
import org.example.ibm_project.dto.TicketDto;
import org.example.ibm_project.error.exception.FieldIsEmptyException;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class DecisionMaker {
    private final CommentService commentService;
    private final HuggingFaceService huggingFaceService;
    public static final ObjectMapper objectMapper = new ObjectMapper();

    public Object decisionMakerHelper(CommentDto message) {
        try {
            if (message.comment().isEmpty() || message.title().isEmpty()) {
                throw new FieldIsEmptyException();
            }
            String response = huggingFaceService.analyzeComments(message);
            System.out.println(response);
            JsonNode jsonNode = objectMapper.readTree(response);
            String function = jsonNode.get("function").asText();
            System.out.println(function);
            JsonNode objectString = jsonNode.get("args");

            if (function.equals("saveComment")) {
                CommentDto commentDto = objectMapper.treeToValue(objectString, CommentDto.class);
                CommentEntity commentEntity = commentService.saveComment(commentDto);
                log.info("Saved comment successfully. Function saveComment");
                return CommentDto.builder()
                        .id(commentEntity.getCommentId())
                        .title(commentEntity.getTitle())
                        .comment(commentEntity.getComment())
                        .build();
            } else {
                TicketDto ticketDto = objectMapper.treeToValue(objectString, TicketDto.class);
                TicketEntity ticketEntity = commentService.saveTicket(ticketDto);
                log.info("Saved ticket successfully. Function saveTicket");
                return TicketDto.builder()
                        .id(ticketEntity.getTicketId())
                        .title(ticketEntity.getTitle())
                        .summary(ticketEntity.getSummary())
                        .category(ticketEntity.getCategory())
                        .priority(ticketEntity.getPriority())
                        .build();
            }
        } catch (Exception e) {
            throw new FieldIsEmptyException();
        }
    }
}
