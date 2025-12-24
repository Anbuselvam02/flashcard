package com.enoch.flashcard.repo;


import com.enoch.flashcard.model.FlashcardSet;
import com.enoch.flashcard.model.FlashcardSetType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FlashcardSetRepository extends JpaRepository<FlashcardSet, Long> {

    Optional<FlashcardSet> findByTypeAndSubject(
            FlashcardSetType type,
            String subject
    );
}

