package com.enoch.flashcard.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "wrong_questions",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"userId", "questionId"})
        }
)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class WrongQuestion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private Long questionId;

    @Column(length = 2000)
    private String chosenAnswer;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FlashcardStatus status;


    private String courseCode;
    private String sylCode;
    private String subCode;
    private String unitCode;
    private String moduleCode;
    private String topicCode;

    @Column(nullable = false)
    private LocalDateTime createdAt;
}
