package com.enoch.flashcard.repo;

import com.enoch.flashcard.model.WrongQuestion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WrongQuestionRepository extends JpaRepository<WrongQuestion, Long> {
    boolean existsByUserIdAndQuestionId(Long userId, Long questionId);
}
