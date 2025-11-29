package com.lab13;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class OnlineCourseTest {

    private OnlineCourse onlineCourse;

    @BeforeAll
    void initAll() {
        System.out.println("[OnlineCourseTest] Iniciando todos los tests...");
    }

    @AfterAll
    void finishAll() {
        System.out.println("[OnlineCourseTest] Finalizando todos los tests...");
    }

    @BeforeEach
    void init() {
        onlineCourse = new OnlineCourse("Java Online", 50, "Ana Pérez", "https://example.com");
        System.out.println("[OnlineCourseTest] Preparando test...");
    }

    @AfterEach
    void cleanup() {
        onlineCourse = null;
        System.out.println("[OnlineCourseTest] Limpiando después del test...");
    }

    @DisplayName("Validar URL en cursos online")
    @ParameterizedTest
    @CsvSource({
            "https://test1.com, https://test1.com",
            "https://test2.com, https://test2.com"
    })
    void testUrlParameterized(String url, String expected) {
        OnlineCourse oc = new OnlineCourse("Python Online", 30, "Mario", url);
        assertEquals(expected, oc.getUrl());
    }

    @Test
    @DisplayName("Validar showInformation() de OnlineCourse")
    void testShowInformation() {
        String expected = "Curso Online: Java Online - Duración: 50 horas - Profesor: Ana Pérez - URL: https://example.com";
        assertEquals(expected, onlineCourse.showInformation());
    }
}
