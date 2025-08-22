package com.algacomments.comment.api.dto;

import lombok.Data;

import java.time.OffsetDateTime;
import java.util.UUID;

@Data
public class CommentOutput {
    private UUID id;
    private String text;
    private String author;
    private OffsetDateTime createdAt;
}
