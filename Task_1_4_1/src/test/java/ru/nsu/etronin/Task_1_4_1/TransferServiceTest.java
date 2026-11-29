package ru.nsu.etronin.Task_1_4_1;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TransferServiceTest {

    private TransferService service;

    @BeforeEach
    void setUp() {
        service = new TransferService();
    }

    @Test
    void shouldReturnFalseForBudgetStudent() {
        GradeBook gradeBook = new GradeBook(new Student("Бюджетник", false));
        gradeBook.addAssessment(new Assessment("Математика", ControlType.EXAM, 1, 5));

        assertFalse(service.canTransferToBudget(gradeBook));
    }

    @Test
    void shouldReturnTrueWhenNoSatisfactoryInLastTwoSemesters() {
        GradeBook gradeBook = new GradeBook(new Student("Платник", true));

        gradeBook.addAssessment(new Assessment("История", ControlType.EXAM, 1, 3));
        gradeBook.addAssessment(new Assessment("Математика", ControlType.EXAM, 2, 4));
        gradeBook.addAssessment(new Assessment("Физика", ControlType.EXAM, 3, 5));

        assertTrue(service.canTransferToBudget(gradeBook));
    }

    @Test
    void shouldReturnFalseWhenSatisfactoryInLastSemester() {
        GradeBook gradeBook = new GradeBook(new Student("Платник", true));

        gradeBook.addAssessment(new Assessment("Математика", ControlType.EXAM, 1, 5));
        gradeBook.addAssessment(new Assessment("Физика", ControlType.EXAM, 2, 3));

        assertFalse(service.canTransferToBudget(gradeBook));
    }

    @Test
    void shouldReturnFalseWhenSatisfactoryInPreviousSemester() {
        GradeBook gradeBook = new GradeBook(new Student("Платник", true));

        gradeBook.addAssessment(new Assessment("История", ControlType.EXAM, 1, 3));
        gradeBook.addAssessment(new Assessment("Математика", ControlType.EXAM, 2, 5));

        assertFalse(service.canTransferToBudget(gradeBook));
    }

    @Test
    void shouldIgnoreSatisfactoryInOlderSemesters() {
        GradeBook gradeBook = new GradeBook(new Student("Платник", true));

        gradeBook.addAssessment(new Assessment("История", ControlType.EXAM, 1, 3));
        gradeBook.addAssessment(new Assessment("Математика", ControlType.EXAM, 2, 4));
        gradeBook.addAssessment(new Assessment("Физика", ControlType.EXAM, 3, 5));

        assertTrue(service.canTransferToBudget(gradeBook));
    }

    @Test
    void shouldReturnFalseWhenOnlyOneSemester() {
        GradeBook gradeBook = new GradeBook(new Student("Платник", true));
        gradeBook.addAssessment(new Assessment("Математика", ControlType.EXAM, 1, 5));

        assertFalse(service.canTransferToBudget(gradeBook));
    }
}