package ru.nsu.etronin.Task_1_4_1;

public class TransferService {

    public boolean canTransferToBudget(GradeBook gradeBook) {
        if (!gradeBook.getStudent().isPaidEducation()) {
            return false;
        }

        int currentSemester = gradeBook.getCurrentSemester();
        if (currentSemester < 2) return false;

        int previousSemester = currentSemester - 1;

        return gradeBook.getAssessments().stream()
                .filter(a -> a.getSemester() == currentSemester || a.getSemester() == previousSemester)
                .noneMatch(a -> a.getGrade() == 3);
    }
}