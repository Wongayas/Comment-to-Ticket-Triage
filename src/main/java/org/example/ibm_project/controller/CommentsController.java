package org.example.ibm_project.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.ibm_project.dto.InputCommentDto;
import org.example.ibm_project.dto.OutputCommentDto;
import org.example.ibm_project.dto.TicketDto;
import org.example.ibm_project.service.CommentService;
import org.example.ibm_project.service.DecisionMaker;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
public class CommentsController {

    private final CommentService commentService;
    private final DecisionMaker decisionMaker;

    @GetMapping("/comments")
    public List<OutputCommentDto> comments() {
        log.info("comments");
        return commentService.getAllComments();
    }

    @PostMapping("/comments")
    public Object comments(@RequestBody InputCommentDto comment) {
        return decisionMaker.decisionMakerHelper(comment);
    }

    @GetMapping("/tickets")
    public List<TicketDto> tickets() {
        log.info("tickets");
        return commentService.getAllTickets();
    }

    @GetMapping("/tickets/{ticketId}")
    public TicketDto tickets(@PathVariable int ticketId) {
        log.info("received a ticket {}", ticketId);
        return commentService.getTicketById(ticketId);
    }
}

