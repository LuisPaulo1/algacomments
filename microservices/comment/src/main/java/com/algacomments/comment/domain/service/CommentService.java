package com.algacomments.comment.domain.service;

import com.algacomments.comment.api.client.ModerationClient;
import com.algacomments.comment.api.dto.CommentOutput;
import com.algacomments.comment.api.dto.ModerationInput;
import com.algacomments.comment.api.dto.ModerationOutput;
import com.algacomments.comment.domain.model.Comment;
import com.algacomments.comment.domain.repository.CommentRepository;
import com.algacomments.comment.domain.service.exception.NegocioException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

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

    public Page<CommentOutput> getComments(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return commentRepository.findAll(pageable)
                .map(this::convertToOutput);
    }

    public CommentOutput getCommentById(java.util.UUID id) {
        var comment = commentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        org.springframework.http.HttpStatus.NOT_FOUND,
                        "Comentário não encontrado"));
        return convertToOutput(comment);
    }

    private CommentOutput convertToOutput(Comment comment) {
        var commentOutput = new CommentOutput();
        BeanUtils.copyProperties(comment, commentOutput);
        return commentOutput;
    }


}