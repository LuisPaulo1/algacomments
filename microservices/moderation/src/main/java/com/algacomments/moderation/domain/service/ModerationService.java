package com.algacomments.moderation.domain.service;

import com.algacomments.moderation.api.dto.ModerationInput;
import com.algacomments.moderation.api.dto.ModerationOutput;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class ModerationService {

    private final List<String> prohibitedWords = Arrays.asList("ódio", "xingamento");

    @Transactional
    public ModerationOutput commentValid(ModerationInput input) {
        log.debug("Iniciando moderação do comentário ID: {}", input.getCommentId());

        var text = input.getText().toLowerCase().trim();

        Optional<String> prohibitedWord = findProhibitedWord(text);
        if (prohibitedWord.isPresent()) {
            log.info("Comentário rejeitado por conter palavra proibida: {}", prohibitedWord.get());
            return createRejectedOutput("Comentário contém palavras proibidas: " + prohibitedWord.get());
        }

        log.info("Comentário aprovado com sucesso - ID: {}", input.getCommentId());
        return createApprovedOutput();
    }

    private Optional<String> findProhibitedWord(String text) {
        return prohibitedWords.stream()
                .filter(word -> text.contains(word.toLowerCase().trim()))
                .findFirst();
    }

    private ModerationOutput createApprovedOutput() {
        ModerationOutput output = new ModerationOutput();
        output.setApproved(true);
        output.setReason("Comentário aprovado");
        return output;
    }

    private ModerationOutput createRejectedOutput(String reason) {
        ModerationOutput output = new ModerationOutput();
        output.setApproved(false);
        output.setReason(reason);
        return output;
    }
}
