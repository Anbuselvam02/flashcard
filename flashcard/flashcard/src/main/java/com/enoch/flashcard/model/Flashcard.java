package com.enoch.flashcard.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "flashcards",
        uniqueConstraints = @UniqueConstraint(
                columnNames = {"userId", "questionId"}
        )
)
@Data
public class Flashcard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long questionId;

    private String chosenAnswer;
    private String correctAnswer;

    @Enumerated(EnumType.STRING)
    private FlashcardStatus status;

    private LocalDateTime createdAt;
    private LocalDateTime lastReviewedAt;
}
