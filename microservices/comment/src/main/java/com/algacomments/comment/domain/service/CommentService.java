package com.algacomments.comment.domain.service;

import com.algacomments.comment.api.client.ModerationClient;
import com.algacomments.comment.api.dto.ModerationInput;
import com.algacomments.comment.api.dto.ModerationOutput;
import com.algacomments.comment.domain.model.Comment;
import com.algacomments.comment.domain.repository.CommentRepository;
import com.algacomments.comment.domain.service.exception.NegocioException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class CommentService {

    private final ModerationClient moderationClient;
    private final CommentRepository commentRepository;

    @Transactional
    public void validateComment(Comment comment) {
        var moderationInput = ModerationInput.builder()
                .text(comment.getText())
                .commentId(comment.getId())
                .build();
        ModerationOutput commentValid = moderationClient.moderateComment(moderationInput);
        if (!commentValid.isApproved()) {
            log.warn("Comentário ID: {} rejeitado pela moderação. Motivo: {}", comment.getId(), commentValid.getReason());
            throw new NegocioException(commentValid.getReason());
        }
        log.info("Salvando comentário de id: {}", comment.getId());
        commentRepository.save(comment);
    }
}