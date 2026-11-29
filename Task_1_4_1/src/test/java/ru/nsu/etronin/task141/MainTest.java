package ru.nsu.etronin.task141;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

class MainTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setUp() {
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void shouldRunMainWithoutExceptions() {
        // Проверяем, что main не выбрасывает исключений
        assertDoesNotThrow(() -> Main.main(new String[]{}));

        // Проверяем, что в консоль что-то вывелось (программа отработала)
        String output = outContent.toString();
        assertTrue(output.contains("Зачетная книжка"));
    }

    @Test
    void shouldCalculateAverageInMainUtility() {
        // Если метод calculateAverage в Main публичный, можно протестировать и его
        GradeBook gb = new GradeBook(new Student("Тест", false));
        gb.addAssessment(new Assessment("A", ControlType.EXAM, 1, 5));
        gb.addAssessment(new Assessment("B", ControlType.EXAM, 1, 3));

        double average = Main.calculateAverage(gb);
        assertEquals(4.0, average, 0.001);

        // Проверка на пустой зачетке
        GradeBook emptyGb = new GradeBook(new Student("Тест", false));
        assertEquals(0.0, Main.calculateAverage(emptyGb));
    }
}