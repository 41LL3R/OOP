package ru.nsu.etronin.Task_1_4_1;

public class ScholarshipService {

    public boolean canGetIncreasedScholarship(GradeBook gradeBook) {
        int currentSemester = gradeBook.getCurrentSemester();

        var currentAssessments = gradeBook.getAssessments().stream()
                .filter(a -> a.getSemester() == currentSemester)
                .toList();

        if (currentAssessments.isEmpty()) return false;

        long excellentCount = currentAssessments.stream().filter(a -> a.getGrade() == 5).count();
        long goodCount = currentAssessments.stream().filter(a -> a.getGrade() == 4).count();
        boolean hasSatisfactory = currentAssessments.stream().anyMatch(a -> a.getGrade() == 3);

        return !hasSatisfactory && excellentCount >= goodCount;
    }
}
