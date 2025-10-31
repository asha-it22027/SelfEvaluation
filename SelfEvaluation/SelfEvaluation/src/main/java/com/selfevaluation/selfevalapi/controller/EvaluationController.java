package com.selfevaluation.selfevalapi.controller;

import com.selfevaluation.selfevalapi.model.Evaluation;
import com.selfevaluation.selfevalapi.repository.EvaluationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/evaluations")
@CrossOrigin(origins = "*") // frontend থেকে call করার জন্য
public class EvaluationController {

    @Autowired
    private EvaluationRepository repository;

    @GetMapping
    public List<Evaluation> getAllEvaluations() {
        return repository.findAll();
    }

    @PostMapping
    public Evaluation createEvaluation(@RequestBody Evaluation evaluation) {
        return repository.save(evaluation);
    }

    @PutMapping("/{id}")
    public Evaluation updateEvaluation(@PathVariable Long id, @RequestBody Evaluation updatedEval) {
        Evaluation eval = repository.findById(id).orElse(null);
        if (eval != null) {
            eval.setUser(updatedEval.getUser());
            eval.setDate(updatedEval.getDate());
            eval.setConfidence(updatedEval.getConfidence());
            eval.setFocus(updatedEval.getFocus());
            eval.setDiscipline(updatedEval.getDiscipline());
            eval.setCuriosity(updatedEval.getCuriosity());
            eval.setGratitude(updatedEval.getGratitude());
            return repository.save(eval);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void deleteEvaluation(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
