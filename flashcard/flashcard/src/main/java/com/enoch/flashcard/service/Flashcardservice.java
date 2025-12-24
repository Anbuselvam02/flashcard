package com.enoch.flashcard.service;

import com.enoch.flashcard.model.Flashcard;

import java.util.List;

public interface Flashcardservice {
    void createFlashcardSet(Long userId);

    List<Flashcard> getPracticeFlashcards(Long userId);
}
