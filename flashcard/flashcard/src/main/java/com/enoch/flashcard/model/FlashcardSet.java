package com.enoch.flashcard.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "flashcard_set")
public class FlashcardSet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FlashcardSetType type; // DEFAULT / ADMIN / USER

    @Column(nullable = false)
    private String subject; // course / subject name

}
