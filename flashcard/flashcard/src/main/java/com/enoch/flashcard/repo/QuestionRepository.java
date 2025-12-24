package com.enoch.flashcard.repo;

import com.enoch.flashcard.model.FlashcardStatus;
import com.enoch.flashcard.model.Questions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface QuestionRepository extends JpaRepository<Questions, Long> {

    @Query("""
        select q.questionId
        from Questions q
        where q.userId = :userId
          and q.status = :status
    """)
    List<Long> findQuestionIdsByUserIdAndStatus(
            Long userId,
            FlashcardStatus status
    );
}


