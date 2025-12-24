package com.enoch.flashcard.controller;

import com.enoch.flashcard.dto.FlashcardDTO;
import com.enoch.flashcard.model.Flashcard;
import com.enoch.flashcard.model.FlashcardStatus;
import com.enoch.flashcard.model.Questions;
import com.enoch.flashcard.repo.QuestionRepository;
import com.enoch.flashcard.service.Flashcardservice;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/flashcard")
@RequiredArgsConstructor
public class FlashcardController {

    @Autowired
    QuestionRepository repo;
    @Autowired
    Flashcardservice flashcardservice;

    @PostMapping("/wrong-answers")
    @Transactional
    public void receiveWrongAnswers(@RequestBody List<FlashcardDTO> wrongAnswers) {

        for (FlashcardDTO wrongAnswer : wrongAnswers) {

            Questions entity = new Questions();
            entity.setUserId(wrongAnswer.getUserId());
            entity.setQuestionId(wrongAnswer.getQuestionId());
            entity.setChosenAnswer(wrongAnswer.getChosenAnswer());

            entity.setCourseCode(wrongAnswer.getCourseCode());
            entity.setSylCode(wrongAnswer.getSylCode());
            entity.setSubCode(wrongAnswer.getSubCode());
            entity.setUnitCode(wrongAnswer.getUnitCode());
            entity.setModuleCode(wrongAnswer.getModuleCode());
            entity.setTopicCode(wrongAnswer.getTopicCode());

            entity.setStatus(FlashcardStatus.NEW_FLASHCARD);
            entity.setCreatedAt(LocalDateTime.now());

            try {
                repo.save(entity);
            } catch (DataIntegrityViolationException ex) {
                // Duplicate (userId, questionId) → ignore
            }
        }
    }
    @GetMapping("/practice/{userId}")
    public List<Flashcard> practice(@PathVariable Long userId) {
        return flashcardservice.getPracticeFlashcards(userId);
    }

}
