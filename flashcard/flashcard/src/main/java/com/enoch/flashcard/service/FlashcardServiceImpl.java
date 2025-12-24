package com.enoch.flashcard.service;

import com.enoch.flashcard.model.*;
import com.enoch.flashcard.repo.FlashcardRepository;
import com.enoch.flashcard.repo.FlashcardSetRepository;
import com.enoch.flashcard.repo.QuestionRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
@RequiredArgsConstructor
@Transactional
public class FlashcardServiceImpl implements Flashcardservice {

    private final QuestionRepository questionRepository;
    private final FlashcardSetRepository flashcardSetRepository;
    private final FlashcardRepository flashcardRepository;

    @Override
    public void createFlashcardSet(Long userId) {

        List<Long> wrongQuestionIds =
                questionRepository.findQuestionIdsByUserIdAndStatus(
                        userId, FlashcardStatus.NEW_FLASHCARD
                );

        if (wrongQuestionIds.isEmpty()) {
            return;
        }

        FlashcardSet defaultSet = flashcardSetRepository
                .findByTypeAndSubject(FlashcardSetType.DEFAULT, "DEFAULT")
                .orElseGet(() -> {
                    FlashcardSet set = new FlashcardSet();
                    set.setType(FlashcardSetType.DEFAULT);
                    set.setSubject("DEFAULT");
                    return flashcardSetRepository.save(set);
                });

        for (Long questionId : wrongQuestionIds) {

            if (flashcardRepository
                    .existsByFlashcardSet_IdAndQuestionId(
                            defaultSet.getId(), questionId)) {
                continue;
            }

            Flashcard flashcard = new Flashcard();
            flashcard.setQuestionId(questionId);
            flashcard.setStatus(FlashcardStatus.NEW_FLASHCARD);
            flashcard.setCreatedAt(LocalDateTime.now());
            flashcard.setFlashcardSet(defaultSet);

            flashcardRepository.save(flashcard);
        }
    }
    @Override
    public List<Flashcard> getPracticeFlashcards(Long userId) {

        FlashcardSet flashcardSet = flashcardSetRepository
                .findByTypeAndSubject(FlashcardSetType.DEFAULT, "DEFAULT")
                .orElseGet(() -> {
                    FlashcardSet set = new FlashcardSet();
                    set.setType(FlashcardSetType.DEFAULT);
                    set.setSubject("DEFAULT");
                    return flashcardSetRepository.save(set);
                });

        createFlashcardSet(userId);

        return flashcardRepository.findPracticeFlashcards(
                flashcardSet.getId(),
                FlashcardStatus.MASTERED
        );
    }


}

