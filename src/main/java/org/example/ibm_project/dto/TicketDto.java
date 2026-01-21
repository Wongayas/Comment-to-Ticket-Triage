package org.example.ibm_project.dto;

import lombok.Builder;

@Builder
public record TicketDto(String title,String category ,String priority,String summary) {
}

