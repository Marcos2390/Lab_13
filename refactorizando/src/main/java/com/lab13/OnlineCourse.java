package com.lab13;

public class OnlineCourse extends Course {
    private String url;

    public OnlineCourse(String title, int duration, String professor, String url) {
        super(title, duration, professor);
        this.url = url;
    }

    public String getUrl() {
        return url;
    }

    @Override
    public String showInformation() {
        return "Curso Online: " + getTitle() + " - Duración: " + getDuration() + " horas - Profesor: "
                + getProfessor() + " - URL: " + url;
    }
}