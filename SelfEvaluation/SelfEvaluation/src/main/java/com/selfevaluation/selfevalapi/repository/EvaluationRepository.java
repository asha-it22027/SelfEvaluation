package com.selfevaluation.selfevalapi.repository;
import com.selfevaluation.selfevalapi.model.Evaluation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EvaluationRepository extends JpaRepository<Evaluation, Long> {
    Optional<Evaluation> findTopByUserOrderByDateDesc(String user);
}
