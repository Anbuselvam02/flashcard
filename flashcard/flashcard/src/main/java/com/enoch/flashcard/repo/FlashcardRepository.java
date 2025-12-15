package com.enoch.flashcard.repo;

import com.enoch.flashcard.model.Flashcard;
import com.enoch.flashcard.model.FlashcardStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FlashcardRepository extends JpaRepository<Flashcard, Long> {

    boolean existsByUserIdAndQuestionId(Long userId, Long questionId);

    List<Flashcard> findByUserId(Long userId);

    List<Flashcard> findByUserIdAndStatus(Long userId, FlashcardStatus status);
}
