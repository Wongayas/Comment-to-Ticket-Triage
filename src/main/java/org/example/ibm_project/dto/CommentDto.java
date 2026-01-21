package org.example.ibm_project.dto;

import lombok.Builder;

@Builder
public record CommentDto(String title,String comment) {
}
