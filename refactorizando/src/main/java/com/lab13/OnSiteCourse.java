package com.lab13;

public class OnSiteCourse extends Course {
    private String location;

    public OnSiteCourse(String title, int duration, String professor, String location) {
        super(title, duration, professor);
        this.location = location;
    }

    public String getLocation() {
        return location;
    }

    @Override
    public String showInformation() {
        return "Curso Presencial: " + getTitle() + " - Duración: " + getDuration()
                + " horas - Profesor: " + getProfessor() + " - Lugar: " + location;
    }
}
