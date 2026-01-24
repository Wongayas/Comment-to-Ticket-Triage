package org.example.ibm_project.dto;

import lombok.Builder;

@Builder
public record OutputCommentDto(int id, String title, String comment) {
}
