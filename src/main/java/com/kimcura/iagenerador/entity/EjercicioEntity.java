package com.kimcura.iagenerador.entity;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "math_exercises")
public class EjercicioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;
    @Column(name="level", nullable=false)
    private String level;
    @Column(columnDefinition = "TEXT")
    private String exercise;
    @Column(columnDefinition = "TEXT")
    private String solution;
    @Column(name="source")
    private String source;

    public EjercicioEntity() {}

    public EjercicioEntity(String level, String exercise, String solution, String source) {
        this.level = level;
        this.exercise = exercise;
        this.solution = solution;
        this.source = source;
    }

    public UUID getId() {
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

    public void setId(UUID id) {
        this.id = id;
    }

}
