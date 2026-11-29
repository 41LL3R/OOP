package ru.nsu.etronin.task141;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StudentTest {

    @Test
    void shouldReturnStudentDetails() {
        Student student = new Student("Петров Петр", true);

        // Покрывает оба геттера
        assertEquals("Петров Петр", student.getFullName());
        assertTrue(student.isPaidEducation());

        Student budgetStudent = new Student("Сидоров Сидор", false);
        assertFalse(budgetStudent.isPaidEducation());
    }
}