package com.enoch.flashcard.controller;

import com.enoch.flashcard.dto.WrongAnswerDTO;
import com.enoch.flashcard.model.FlashcardStatus;
import com.enoch.flashcard.model.WrongQuestion;
import com.enoch.flashcard.repo.WrongQuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/flashcard")
@RequiredArgsConstructor
public class FlashcardController {

    private final WrongQuestionRepository repo;

    @PostMapping("/wrong-answers")
    public void receiveWrongAnswer(@RequestBody WrongAnswerDTO wrongAnswer) {

        if (repo.existsByUserIdAndQuestionId(
                wrongAnswer.getUserId(),
                wrongAnswer.getQuestionId())) {
            return;
        }

        WrongQuestion entity = new WrongQuestion();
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

        repo.save(entity);

        System.out.println(
                "Flashcard created for userId=" + wrongAnswer.getUserId()
                        + ", questionId=" + wrongAnswer.getQuestionId()
        );
    }
}
