package com.lab13;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class OnSiteCourseTest {

    private OnSiteCourse onSiteCourse;

    @BeforeAll
    void initAll() {
        System.out.println("[OnSiteCourseTest] Iniciando todos los tests...");
    }

    @AfterAll
    void finishAll() {
        System.out.println("[OnSiteCourseTest] Finalizando todos los tests...");
    }

    @BeforeEach
    void init() {
        onSiteCourse = new OnSiteCourse("Java Presencial", 60, "Luis Gómez", "Montevideo");
        System.out.println("[OnSiteCourseTest] Preparando test...");
    }

    @AfterEach
    void cleanup() {
        onSiteCourse = null;
        System.out.println("[OnSiteCourseTest] Limpiando después del test...");
    }

    @DisplayName("Validar ciudades en cursos presenciales")
    @ParameterizedTest
    @CsvSource({
            "Montevideo, Montevideo",
            "Salto, Salto",
            "Paysandú, Paysandú"
    })
    void testLocationParameterized(String location, String expected) {
        OnSiteCourse oc = new OnSiteCourse("Python Presencial", 20, "Marcos", location);
        assertEquals(expected, oc.getLocation());
    }

    @Test
    @DisplayName("Validar showInformation() en OnSiteCourse")
    void testShowInformation() {
        String expected = "Curso Presencial: Java Presencial - Duración: 60 horas - Profesor: Luis Gómez - Lugar: Montevideo";
        assertEquals(expected, onSiteCourse.showInformation());
    }
}
