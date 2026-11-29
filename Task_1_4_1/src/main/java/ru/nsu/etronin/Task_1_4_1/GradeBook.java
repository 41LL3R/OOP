package ru.nsu.etronin.Task_1_4_1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GradeBook {
    private final Student student;
    private final List<Assessment> assessments;

    public GradeBook(Student student) {
        this.student = student;
        this.assessments = new ArrayList<>();
    }

    public void addAssessment(Assessment assessment) {
        assessments.add(assessment);
    }

    public Student getStudent() { return student; }

    public List<Assessment> getAssessments() {
        return Collections.unmodifiableList(assessments);
    }

    public int getCurrentSemester() {
        return assessments.stream()
                .mapToInt(Assessment::getSemester)
                .max()
                .orElse(1);
    }

    public void printAllAssessments() {
        System.out.println("--- Зачетная книжка: " + student.getFullName() + " ---");
        assessments.forEach(System.out::println);
        System.out.println("--------------------------------------");
    }
}
