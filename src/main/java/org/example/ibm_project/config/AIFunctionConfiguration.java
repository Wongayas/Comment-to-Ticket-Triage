package org.example.ibm_project.config;

import lombok.RequiredArgsConstructor;
import org.example.ibm_project.dto.CommentDto;
import org.example.ibm_project.dto.TicketDto;
import org.example.ibm_project.service.CommentService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;

import java.util.function.Function;

//@Configuration
//@RequiredArgsConstructor
//public class AIFunctionConfiguration {
//    private final CommentService commentService;
//
//    @Bean
//    @Description("Save the incoming message as a comment")
//    public Function<CommentDto, CommentDto> saveComment() {
//        return (commentService::saveComment);
//    }
//
//    @Bean
//    @Description("Save the incoming message as a ticket")
//    public Function<TicketDto, TicketDto> saveTicket() {
//        return (commentService::saveTicket);
//    }
//}
