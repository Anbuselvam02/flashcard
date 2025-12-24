package com.enoch.flashcard.repo;

import com.enoch.flashcard.model.Flashcard;
import com.enoch.flashcard.model.FlashcardStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface FlashcardRepository extends JpaRepository<Flashcard, Long> {

    boolean existsByFlashcardSet_IdAndQuestionId(Long flashcardSetId, Long questionId);

    @Query("""
        select f
        from Flashcard f
        where f.flashcardSet.id = :setId
          and f.status <> :mastered
        order by f.createdAt asc
    """)
    List<Flashcard> findPracticeFlashcards(
            Long setId,
            FlashcardStatus mastered
    );
}

