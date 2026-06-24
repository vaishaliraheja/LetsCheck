package com.practice.letsCheck.service;

import com.practice.letsCheck.model.Level;
import com.practice.letsCheck.model.Question;
import com.practice.letsCheck.model.QuestionWrapper;
import com.practice.letsCheck.model.Submission;
import com.practice.letsCheck.repo.QuestionsRepo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
public class QuestionsService {
    @Autowired
    QuestionsRepo questionsRepo;
    public ResponseEntity<List<Question>> getAllQuestions(){
        return new ResponseEntity<>(questionsRepo.findAll(), HttpStatus.OK);
    }

    public ResponseEntity<List<Question>> getQuestionsByDifficulty(Level level) {
        return new ResponseEntity<>(questionsRepo.findByLevel(level), HttpStatus.OK);
    }

    public ResponseEntity<String> createQuestion(Question question) {
        questionsRepo.save(question);
        return new ResponseEntity<>("New Question created !", HttpStatus.CREATED);
    }

    public ResponseEntity<List<Integer>> getQuestionsIdsForQuiz(Integer numOfQues) {
        List<Integer> questionIds = new ArrayList<>();
        questionIds = questionsRepo.getIdOfQuestions(numOfQues);
        return new ResponseEntity<>(questionIds, HttpStatus.OK);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuestionsForQuiz(List<Long> quesIds) {
        List<QuestionWrapper> questionsToReturn = new ArrayList<>();
        for (Long id : quesIds) {
            Question dbQuestion = questionsRepo.findById(id).get();
            QuestionWrapper que = new QuestionWrapper();
            que.setQuestion_statement(dbQuestion.getQuestion_statement());
            que.setId(dbQuestion.getId());
            que.setLevel(dbQuestion.getLevel());
            que.setOption1(dbQuestion.getOption1());
            que.setOption2(dbQuestion.getOption2());
            que.setOption2(dbQuestion.getOption2());
            que.setOption3(dbQuestion.getOption3());
            que.setOption4(dbQuestion.getOption4());
            questionsToReturn.add(que);
        }

        return new ResponseEntity<>(questionsToReturn, HttpStatus.OK);
    }

    public ResponseEntity<Integer> calculateScore(List<Submission> submittedQuiz) {
        int score = 0;
        for (Submission submitted : submittedQuiz) {
            Question resultFromDb = questionsRepo.findById(submitted.getId()).get();
            if(resultFromDb.getRightAnswer().equals(submitted.getSelectedOption())) {
                score++;
            }
        }
        return new ResponseEntity<>(score, HttpStatus.OK);
    }
}
