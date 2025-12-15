package com.enoch.flashcard.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class WrongAnswerDTO {

    private Long userId;
    private Long questionId;
    private String chosenAnswer;
    private String courseCode;
    private String sylCode;
    private String subCode;
    private String unitCode;
    private String moduleCode;
    private String topicCode;
    private LocalDateTime templateCreatedTime;
}
