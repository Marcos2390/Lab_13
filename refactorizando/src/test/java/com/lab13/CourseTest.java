package com.lab13;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class CourseTest {

    private Course course;

    @BeforeAll
    void initAll() {
        System.out.println(">>> INICIANDO TESTS DE COURSE <<<");
    }

    @AfterAll
    void finishAll() {
        System.out.println(">>> FINALIZANDO TESTS DE COURSE <<<");
    }

    @BeforeEach
    void init() {
        System.out.println("-- Preparando instancia Course --");
        course = null;
    }

    @AfterEach
    void cleanup() {
        System.out.println("-- Limpiando instancia Course --");
        course = null;
    }

    @ParameterizedTest
    @DisplayName("Test parametrizado del constructor de Course")
    @CsvSource({
            "Java, 40, Ana Pérez",
            "Python, 30, Juan Gómez",
            "C++, 50, Laura Díaz"
    })
    void testConstructorParametrizado(String title, int duration, String professor) {
        course = new Course(title, duration, professor);

        assertEquals(title, course.getTitle());
        assertEquals(duration, course.getDuration());
        assertEquals(professor, course.getProfessor());
    }

    @Test
    @DisplayName("Verifica showInformation() con profesor asignado")
    void testShowInformation() {
        course = new Course("Java", 40, "Ana Pérez");

        String expected = "Curso: Java - Duración: 40 horas - Profesor: Ana Pérez";
        assertEquals(expected, course.showInformation());
    }
}
