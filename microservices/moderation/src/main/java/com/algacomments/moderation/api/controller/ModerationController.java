package com.algacomments.moderation.api.controller;

import com.algacomments.moderation.api.dto.ModerationInput;
import com.algacomments.moderation.api.dto.ModerationOutput;
import com.algacomments.moderation.domain.service.ModerationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/moderate")
@RequiredArgsConstructor
public class ModerationController {

    private final ModerationService moderationService;

    @PostMapping
    public ResponseEntity<ModerationOutput> moderateComment(@RequestBody ModerationInput input) {
        ModerationOutput moderationOutput = moderationService.commentValid(input);
        return ResponseEntity.ok(moderationOutput);
    }
}
