package com.algacomments.comment.api.client;

import com.algacomments.comment.api.dto.ModerationInput;
import com.algacomments.comment.api.dto.ModerationOutput;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
@RequiredArgsConstructor
public class ModerationClient {

    private final RestClient moderationRestClient;

    public ModerationOutput moderateComment(ModerationInput input) {
        return moderationRestClient.post()
                .uri("/api/moderate")
                .body(input)
                .retrieve()
                .body(ModerationOutput.class);
    }
}