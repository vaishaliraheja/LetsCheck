package com.practice.letsCheck.repo;

import com.practice.letsCheck.model.Level;
import com.practice.letsCheck.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionsRepo extends JpaRepository<Question, Long> {

    List<Question> findByLevel(Level level);

    @Query(value = "select id from question Order by random() limit :numOfQues", nativeQuery = true)
    List<Integer> getIdOfQuestions(Integer numOfQues);

}
