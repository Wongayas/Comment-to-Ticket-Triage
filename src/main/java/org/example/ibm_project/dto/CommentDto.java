package org.example.ibm_project.dto;

import lombok.Builder;

@Builder
public record CommentDto(int id,String title,String comment) {
}
