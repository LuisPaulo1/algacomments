package com.algacomments.moderation.api.dto;

import lombok.Data;

@Data
public class ModerationOutput {
    private boolean approved;
    private String reason;
}
