package com.algacomments.comment.api.dto;

import lombok.Data;

@Data
public class CommentInput {
    private String text;
    private String author;
}
