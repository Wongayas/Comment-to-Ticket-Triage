package org.example.ibm_project.dto;

import lombok.Builder;

@Builder
public record TicketDto(int id,String title,String category ,String priority,String summary) {
}

