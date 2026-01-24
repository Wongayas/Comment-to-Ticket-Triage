package org.example.ibm_project.service;

import lombok.RequiredArgsConstructor;
import org.example.ibm_project.database.entity.CommentEntity;
import org.example.ibm_project.database.entity.TicketEntity;
import org.example.ibm_project.database.repository.CommentRepository;
import org.example.ibm_project.database.repository.TicketRepository;
import org.example.ibm_project.dto.InputCommentDto;
import org.example.ibm_project.dto.OutputCommentDto;
import org.example.ibm_project.dto.TicketDto;
import org.example.ibm_project.error.exception.ListIsEmptyException;
import org.example.ibm_project.error.exception.TicketDoesntExistException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {
    private final CommentRepository commentsRepository;
    private final TicketRepository ticketRepository;

    public List<OutputCommentDto> getAllComments() {
        List<OutputCommentDto> commentsDtos = commentsRepository.findAll()
                .stream()
                .map(CommentEntity -> OutputCommentDto.builder()
                        .id(CommentEntity.getCommentId())
                        .title(CommentEntity.getTitle())
                        .comment(CommentEntity.getComment())
                        .build())
                .toList();
        if (commentsDtos.isEmpty()) {
            throw new ListIsEmptyException();
        }
        return commentsDtos;
    }

    @Transactional
    public CommentEntity saveComment(InputCommentDto inputCommentDto) {
        return commentsRepository.save(new CommentEntity(inputCommentDto.title(), inputCommentDto.comment()));
    }

    @Transactional
    public TicketEntity saveTicket(TicketDto ticketDto) {
        return ticketRepository.save(new TicketEntity(ticketDto.title(), ticketDto.category(), ticketDto.priority(), ticketDto.summary()));
    }

    public List<TicketDto> getAllTickets() {
        List<TicketDto> ticketDtos = ticketRepository.findAll()
                .stream()
                .map(TicketEntity -> TicketDto.builder()
                        .id(TicketEntity.getTicketId())
                        .title(TicketEntity.getTitle())
                        .summary(TicketEntity.getSummary())
                        .priority(TicketEntity.getPriority())
                        .category(TicketEntity.getCategory())
                        .build()
                ).toList();
        if (ticketDtos.isEmpty()) {
            throw new ListIsEmptyException();
        }
        return ticketDtos;
    }

    public TicketDto getTicketById(int ticketId) {
        TicketEntity ticket = ticketRepository.findById(ticketId).orElseThrow(TicketDoesntExistException::new);
        return TicketDto.builder()
                .id(ticket.getTicketId())
                .category(ticket.getCategory())
                .title(ticket.getTitle())
                .priority(ticket.getPriority())
                .summary(ticket.getSummary())
                .build();
    }
}

