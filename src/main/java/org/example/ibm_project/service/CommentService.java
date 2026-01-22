package org.example.ibm_project.service;

import lombok.RequiredArgsConstructor;
import org.example.ibm_project.database.entity.CommentEntity;
import org.example.ibm_project.database.entity.TicketEntity;
import org.example.ibm_project.database.repository.CommentRepository;
import org.example.ibm_project.database.repository.TicketRepository;
import org.example.ibm_project.dto.CommentDto;
import org.example.ibm_project.dto.TicketDto;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {
    private final CommentRepository commentsRepository;
    private final TicketRepository ticketRepository;

    public List<CommentDto> getAllComments() {
        return commentsRepository.findAll()
                .stream()
                .map(CommentEntity -> CommentDto.builder()
                        .id(CommentEntity.getCommentId())
                        .title(CommentEntity.getTitle())
                        .comment(CommentEntity.getComment())
                        .build())
                .toList();
    }

    @Transactional
    public CommentEntity saveComment(CommentDto commentDto) {
        return commentsRepository.save(new CommentEntity(commentDto.title(), commentDto.comment()));
    }

    @Transactional
    public TicketEntity saveTicket(TicketDto ticketDto) {
        return ticketRepository.save(new TicketEntity(ticketDto.title(), ticketDto.category(), ticketDto.priority(), ticketDto.summary()));
    }

    public List<TicketDto> getAllTickets() {
        return ticketRepository.findAll()
                .stream()
                .map(TicketEntity -> TicketDto.builder()
                .id(TicketEntity.getTicketId())
                .title(TicketEntity.getTitle())
                .summary(TicketEntity.getSummary())
                .priority(TicketEntity.getPriority())
                .category(TicketEntity.getCategory())
                .build()
        ).toList();
    }

    public TicketDto getTicketById(int ticketId) {
        TicketEntity ticket = ticketRepository.findById(ticketId).orElseThrow(() -> new RuntimeException("ticket id not found"));
        return TicketDto.builder()
                .id(ticket.getTicketId())
                .category(ticket.getCategory())
                .title(ticket.getTitle())
                .priority(ticket.getPriority())
                .summary(ticket.getSummary())
                .build();
    }
}

