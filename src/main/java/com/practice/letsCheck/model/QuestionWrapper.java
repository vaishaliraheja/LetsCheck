package com.practice.letsCheck.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class QuestionWrapper {

    private Long id;
    private String question_statement;
    private String option1;
    private String option2;
    private String option3;
    private String option4;
    @Enumerated(EnumType.STRING)
    private Level level;
}