package ru.nsu.etronin.Task_1_4_1;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ScholarshipServiceTest {

    private ScholarshipService service;
    private GradeBook gradeBook;

    @BeforeEach
    void setUp() {
        service = new ScholarshipService();
        gradeBook = new GradeBook(new Student("Петров Петр", false));
    }

    @Test
    void shouldReturnTrueWhenAllExcellent() {
        gradeBook.addAssessment(new Assessment("Математика", ControlType.EXAM, 1, 5));
        gradeBook.addAssessment(new Assessment("Физика", ControlType.EXAM, 1, 5));

        assertTrue(service.canGetIncreasedScholarship(gradeBook));
    }

    @Test
    void shouldReturnTrueWhenExcellentMoreThanGood() {
        gradeBook.addAssessment(new Assessment("Математика", ControlType.EXAM, 1, 5));
        gradeBook.addAssessment(new Assessment("Физика", ControlType.EXAM, 1, 4));

        assertTrue(service.canGetIncreasedScholarship(gradeBook));
    }

    @Test
    void shouldReturnFalseWhenGoodMoreThanExcellent() {
        gradeBook.addAssessment(new Assessment("Математика", ControlType.EXAM, 1, 4));
        gradeBook.addAssessment(new Assessment("Физика", ControlType.EXAM, 1, 4));
        gradeBook.addAssessment(new Assessment("Химия", ControlType.EXAM, 1, 5));

        assertFalse(service.canGetIncreasedScholarship(gradeBook));
    }

    @Test
    void shouldReturnFalseWhenHasSatisfactory() {
        gradeBook.addAssessment(new Assessment("Математика", ControlType.EXAM, 1, 5));
        gradeBook.addAssessment(new Assessment("Физика", ControlType.EXAM, 1, 3));

        assertFalse(service.canGetIncreasedScholarship(gradeBook));
    }

    @Test
    void shouldIgnorePreviousSemesters() {
        gradeBook.addAssessment(new Assessment("История", ControlType.EXAM, 1, 3));
        gradeBook.addAssessment(new Assessment("Математика", ControlType.EXAM, 2, 5));
        gradeBook.addAssessment(new Assessment("Физика", ControlType.EXAM, 2, 5));

        assertTrue(service.canGetIncreasedScholarship(gradeBook));
    }

    @Test
    void shouldReturnFalseWhenEmpty() {
        assertFalse(service.canGetIncreasedScholarship(gradeBook));
    }
}