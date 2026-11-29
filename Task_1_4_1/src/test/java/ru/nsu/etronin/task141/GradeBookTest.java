package ru.nsu.etronin.task141;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GradeBookTest {

    private GradeBook gradeBook;
    private Student student;

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setUp() {
        student = new Student("Иванов Иван", false);
        gradeBook = new GradeBook(student);
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void shouldAddAssessment() {
        Assessment a = new Assessment("История", ControlType.CREDIT, 1, 5);
        gradeBook.addAssessment(a);

        assertEquals(1, gradeBook.getAssessments().size());
        assertEquals(a, gradeBook.getAssessments().get(0));
    }

    @Test
    void shouldReturnCurrentSemesterAsMaxSemester() {
        gradeBook.addAssessment(new Assessment("Математика", ControlType.EXAM, 1, 5));
        gradeBook.addAssessment(new Assessment("Физика", ControlType.EXAM, 3, 4));
        gradeBook.addAssessment(new Assessment("Химия", ControlType.EXAM, 2, 3));

        assertEquals(3, gradeBook.getCurrentSemester());
    }

    @Test
    void shouldReturnFirstSemesterWhenEmpty() {
        assertEquals(1, gradeBook.getCurrentSemester());
    }

    @Test
    void shouldReturnUnmodifiableList() {
        gradeBook.addAssessment(new Assessment("Математика", ControlType.EXAM, 1, 5));

        assertThrows(UnsupportedOperationException.class, () ->
                gradeBook.getAssessments().clear()
        );
    }

    @Test
    void shouldReturnStudent() {
        assertEquals(student, gradeBook.getStudent());
    }

    @Test
    void shouldPrintAllAssessmentsCorrectly() {
        gradeBook.addAssessment(new Assessment("Математика", ControlType.EXAM, 1, 5));
        gradeBook.addAssessment(new Assessment("Физика", ControlType.EXAM, 2, 4));

        gradeBook.printAllAssessments();

        String lineSeparator = System.lineSeparator();
        String expectedOutput = "--- Зачетная книжка: Иванов Иван ---" + lineSeparator +
                "[Семестр 1] Математика (Экзамен): 5" + lineSeparator +
                "[Семестр 2] Физика (Экзамен): 4" + lineSeparator +
                "--------------------------------------" + lineSeparator;

        assertEquals(expectedOutput, outContent.toString());
    }

    @Test
    void shouldPrintEmptyGradeBook() {
        gradeBook.printAllAssessments();

        String lineSeparator = System.lineSeparator();
        String expectedOutput = "--- Зачетная книжка: Иванов Иван ---" + lineSeparator +
                "--------------------------------------" + lineSeparator;

        assertEquals(expectedOutput, outContent.toString());
    }
}