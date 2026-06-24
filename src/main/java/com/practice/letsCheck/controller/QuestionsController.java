package com.practice.letsCheck.controller;

import com.practice.letsCheck.model.Level;
import com.practice.letsCheck.model.Question;
import com.practice.letsCheck.model.QuestionWrapper;
import com.practice.letsCheck.model.Submission;
import com.practice.letsCheck.service.QuestionsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("questions")
@Slf4j
public class QuestionsController {

    @Autowired
    QuestionsService questionsService;
    @GetMapping("/all")
    public ResponseEntity<List<Question>> questions(){
        return questionsService.getAllQuestions();
    }

    @GetMapping("/byDifficulty/{level}")
    public ResponseEntity<List<Question>> questionsByDifficulty(@PathVariable String level){
        Level levelEnum = Level.valueOf(level);
        return questionsService.getQuestionsByDifficulty(levelEnum);
    }

    //create new Question
    @PostMapping("/create")
    public ResponseEntity<String> createQuestion(@RequestBody Question question){
        return questionsService.createQuestion(question);
    }

    //generate Quiz -> questionIDs only
    @GetMapping("/generateQuiz/{numOfQues}")
    public ResponseEntity<List<Integer>> getQuestionsIdsForQuiz(@PathVariable Integer numOfQues){
        return questionsService.getQuestionsIdsForQuiz(numOfQues);
    }

    // getQuestionsOfQuizFromQuesIds
    @PostMapping("getQuestionsForQuiz")
    public ResponseEntity<List<QuestionWrapper>> getQuestionsForQuiz(@RequestBody List<Long> quesIds) {
        return  questionsService.getQuestionsForQuiz(quesIds);
    }

    //getResult
    @PostMapping("getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Submission> submittedQuiz) {
        return questionsService.calculateScore(submittedQuiz);
    }
}
