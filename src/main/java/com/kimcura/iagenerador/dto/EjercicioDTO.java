package com.kimcura.iagenerador.dto;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class EjercicioDTO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="level", nullable=false)
    private String level;

    @Column(columnDefinition = "TEXT")
    private String exercise;

    @Column(columnDefinition = "TEXT")
    private String solution;

    @Column(name="source")
    private String source;

    public EjercicioDTO() {}

    public EjercicioDTO(String level, String exercise, String solution, String source) {
        this.level = level;
        this.exercise = exercise;
        this.solution = solution;
        this.source = source;
    }

    public Long getId() {
        return id;
    }

    public String getLevel() {
        return level;
    }

    public String getExercise() {
        return exercise;
    }

    public String getSolution() {
        return solution;
    }

    public String getSource() {
        return source;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public void setExercise(String exercise) {
        this.exercise = exercise;
    }

    public void setSolution(String solution) {
        this.solution = solution;
    }

    public void setSource(String source) {
        this.source = source;
    }
    
}
