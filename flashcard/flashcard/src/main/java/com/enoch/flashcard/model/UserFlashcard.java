package com.enoch.flashcard.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "user_flashcard",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"user_id", "flashcard_id"})
        }
)
@Data
public class UserFlashcard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long userId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "flashcard_id", nullable = false)
    private Flashcard flashcard;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FlashcardStatus status;

    private LocalDateTime lastViewedAt;
}





