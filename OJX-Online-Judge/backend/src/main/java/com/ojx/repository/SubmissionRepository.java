package com.ojx.repository;

import com.ojx.model.Submission;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface SubmissionRepository extends MongoRepository<Submission, String> {
    List<Submission> findByUserIdOrderBySubmittedAtDesc(String userId);
    List<Submission> findByProblemId(String problemId);
}
