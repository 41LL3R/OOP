package ru.nsu.etronin.Task_1_4_1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GradeBookTest {

    private GradeBook gradeBook;
    private Student student;

    @BeforeEach
    void setUp() {
        student = new Student("Иванов Иван", false);
        gradeBook = new GradeBook(student);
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
}