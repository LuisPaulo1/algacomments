package com.algacomments.comment.api.controller;

import com.algacomments.comment.api.dto.CommentInput;
import com.algacomments.comment.api.dto.CommentOutput;
import com.algacomments.comment.domain.model.Comment;
import com.algacomments.comment.domain.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/comments")
public class CommentController {

    private final CommentService commentService;

    @PostMapping
    public ResponseEntity<Void> createComment(@RequestBody CommentInput commentInput) {
        var comment = Comment.builder()
                .id(UUID.randomUUID())
                .text(commentInput.getText())
                .author(commentInput.getAuthor())
                .build();
        commentService.validateComment(comment);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CommentOutput> getCommentById(@PathVariable UUID id) {
        var commentOutput = commentService.getCommentById(id);
        return ResponseEntity.ok(commentOutput);
    }

    @GetMapping
    public ResponseEntity<Page<CommentOutput>> getComments(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        var commentsPage = commentService.getComments(page, size);
        return ResponseEntity.ok(commentsPage);
    }
}
