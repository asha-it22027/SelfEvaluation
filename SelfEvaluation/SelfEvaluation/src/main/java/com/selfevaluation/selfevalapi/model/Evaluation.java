package com.selfevaluation.selfevalapi.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Evaluation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String user;
    private LocalDate date;

    private int confidence;
    private int focus;
    private int discipline;
    private int consistency;
    private int timeManagement;
    private int curiosity;         // ✅ New Field
    private int gratitude;         // ✅ New Field

    private double progress;

    // Getters and Setters

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getUser() { return user; }

    public void setUser(String user) { this.user = user; }

    public LocalDate getDate() { return date; }

    public void setDate(LocalDate date) { this.date = date; }

    public int getConfidence() { return confidence; }

    public void setConfidence(int confidence) { this.confidence = confidence; }

    public int getFocus() { return focus; }

    public void setFocus(int focus) { this.focus = focus; }

    public int getDiscipline() { return discipline; }

    public void setDiscipline(int discipline) { this.discipline = discipline; }

    public int getConsistency() { return consistency; }

    public void setConsistency(int consistency) { this.consistency = consistency; }

    public int getTimeManagement() { return timeManagement; }

    public void setTimeManagement(int timeManagement) { this.timeManagement = timeManagement; }

    public int getCuriosity() { return curiosity; }        // ✅ Getter

    public void setCuriosity(int curiosity) { this.curiosity = curiosity; }  // ✅ Setter

    public int getGratitude() { return gratitude; }        // ✅ Getter

    public void setGratitude(int gratitude) { this.gratitude = gratitude; }  // ✅ Setter

    public double getProgress() { return progress; }

    public void setProgress(double progress) { this.progress = progress; }
}
