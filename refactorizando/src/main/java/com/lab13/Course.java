package com.lab13;

public class Course {
    private String title;
    private int duration;
    private String professor;

    // Constructor completo
    public Course(String title, int duration, String professor) {
        this.title = title;
        this.duration = duration;
        this.professor = (professor.isBlank()) ? "unassigned" : professor;
    }

    // Constructor sobrecargado (sin profesor)
    public Course(String title, int duration) {
        this(title, duration, "unassigned");
    }

    // Getters y Setters
    public String getTitle() {
        return title;
    }

    public int getDuration() {
        return duration;
    }

    public String getProfessor() {
        return professor;
    }

    public void setProfessor(String professor) {
        this.professor = professor;
    }

    // Método que se sobrescribirá
    public String showInformation() {
        return "Curso: " + title + " - Duración: " + duration + " horas - Profesor: " + professor;
    }
}
