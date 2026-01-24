package org.example.ibm_project.dto;

import lombok.Builder;

@Builder
public record InputCommentDto(String title,String comment) {
}
