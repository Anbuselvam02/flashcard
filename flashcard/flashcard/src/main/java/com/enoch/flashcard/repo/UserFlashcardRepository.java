package com.enoch.flashcard.repo;


import com.enoch.flashcard.model.UserFlashcard;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserFlashcardRepository extends JpaRepository<UserFlashcard, Long> {

    boolean existsByUserIdAndFlashcard_Id(Long userId, Long flashcardId);
}

