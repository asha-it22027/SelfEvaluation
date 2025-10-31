package com.selfevaluation.selfevalapi.service;

import com.selfevaluation.selfevalapi.model.Evaluation;
import org.springframework.stereotype.Service;

@Service
public class EvaluationService {

    private final int TOTAL_TOPICS = 5;
    private final int MAX_SCORE = 10;

    public double calculateProgress(Evaluation evaluation) {
        int totalScore = evaluation.getConfidence() +
                evaluation.getFocus() +
                evaluation.getDiscipline() +
                evaluation.getConsistency() +
                evaluation.getTimeManagement();

        int maxPossible = TOTAL_TOPICS * MAX_SCORE;

        return (totalScore * 100.0) / maxPossible;
    }
}
