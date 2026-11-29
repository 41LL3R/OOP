package ru.nsu.etronin.Task_1_4_1;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DiplomaServiceTest {

    private DiplomaService service;
    private GradeBook gradeBook;

    @BeforeEach
    void setUp() {
        service = new DiplomaService();
        gradeBook = new GradeBook(new Student("Отличник", false));
    }

    private void addExcellent(GradeBook gb, int count) {
        for (int i = 0; i < count; i++) {
            gb.addAssessment(new Assessment("Предмет" + i, ControlType.EXAM, 1, 5));
        }
    }

    @Test
    void shouldReturnTrueForIdealStudent() {
        addExcellent(gradeBook, 4);
        gradeBook.addAssessment(new Assessment("ВКР", ControlType.VKR, 8, 5));

        assertTrue(service.canGetRedDiploma(gradeBook));
    }

    @Test
    void shouldReturnFalseWhenVkrIsNotExcellent() {
        addExcellent(gradeBook, 4);
        gradeBook.addAssessment(new Assessment("ВКР", ControlType.VKR, 8, 4));

        assertFalse(service.canGetRedDiploma(gradeBook));
    }

    @Test
    void shouldReturnFalseWhenVkrIsMissing() {
        addExcellent(gradeBook, 4);

        assertFalse(service.canGetRedDiploma(gradeBook));
    }

    @Test
    void shouldReturnFalseWhenHasSatisfactory() {
        addExcellent(gradeBook, 8);
        gradeBook.addAssessment(new Assessment("История", ControlType.EXAM, 1, 3));
        gradeBook.addAssessment(new Assessment("ВКР", ControlType.VKR, 8, 5));

        assertFalse(service.canGetRedDiploma(gradeBook));
    }

    @Test
    void shouldReturnTrueWhenExactly75PercentExcellent() {
        addExcellent(gradeBook, 3);
        gradeBook.addAssessment(new Assessment("Математика", ControlType.EXAM, 1, 4));
        gradeBook.addAssessment(new Assessment("ВКР", ControlType.VKR, 8, 5));

        assertTrue(service.canGetRedDiploma(gradeBook));
    }

    @Test
    void shouldReturnFalseWhenLessThan75PercentExcellent() {
        addExcellent(gradeBook, 2);
        gradeBook.addAssessment(new Assessment("Математика", ControlType.EXAM, 1, 4));
        gradeBook.addAssessment(new Assessment("Физика", ControlType.EXAM, 1, 4));
        gradeBook.addAssessment(new Assessment("ВКР", ControlType.VKR, 8, 5));

        assertFalse(service.canGetRedDiploma(gradeBook));
    }

    @Test
    void shouldReturnFalseWhenEmpty() {
        assertFalse(service.canGetRedDiploma(gradeBook));
    }
}