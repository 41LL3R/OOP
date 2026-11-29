package ru.nsu.etronin.task141;

/**
 * Перевод на бюджет.
 */

public class TransferService {

    /**
     * Проверка перевода на бюджет.
     *
     * @param gradeBook текущие оценки
     *
     * @return да/нет
     */
    public boolean canTransferToBudget(GradeBook gradeBook) {
        if (!gradeBook.getStudent().isPaidEducation()) {
            return false;
        }

        int currentSemester = gradeBook.getCurrentSemester();
        if (currentSemester < 2) {
            return false;
        }

        int previousSemester = currentSemester - 1;

        return gradeBook.getAssessments().stream()
                .filter(a -> a.getSemester() == currentSemester ||
                        a.getSemester() == previousSemester)
                .noneMatch(a -> a.getGrade() == 3);
    }
}