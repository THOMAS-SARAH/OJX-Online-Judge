package com.ojx.repository;

import com.ojx.model.Problem;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ProblemRepository extends MongoRepository<Problem, String> {
    List<Problem> findByDifficulty(Problem.Difficulty difficulty);
    List<Problem> findByTagsContaining(String tag);
    List<Problem> findByTitleContainingIgnoreCase(String title);
}
