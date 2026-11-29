package ru.nsu.etronin.Task_1_4_1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class AssessmentTest {

    @Test
    void shouldCreateAssessmentSuccessfully() {
        Assessment assessment = new Assessment("Математика", ControlType.EXAM, 1, 5);

        assertEquals("Математика", assessment.getSubjectName());
        assertEquals(ControlType.EXAM, assessment.getType());
        assertEquals(1, assessment.getSemester());
        assertEquals(5, assessment.getGrade());
    }

    @Test
    void shouldThrowExceptionWhenGradeIsTooLow() {
        assertThrows(IllegalArgumentException.class, () ->
                new Assessment("Математика", ControlType.EXAM, 1, 1)
        );
    }

    @Test
    void shouldThrowExceptionWhenGradeIsTooHigh() {
        assertThrows(IllegalArgumentException.class, () ->
                new Assessment("Математика", ControlType.EXAM, 1, 6)
        );
    }

    @Test
    void shouldReturnCorrectToString() {
        Assessment assessment = new Assessment("Физика", ControlType.CREDIT, 2, 4);
        assertEquals("[Семестр 2] Физика (Зачет): 4", assessment.toString());
    }
}