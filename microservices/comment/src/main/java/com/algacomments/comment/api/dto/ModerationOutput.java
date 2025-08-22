package com.algacomments.comment.api.dto;

import lombok.Data;

@Data
public class ModerationOutput {
    private boolean approved;
    private String reason;
}
