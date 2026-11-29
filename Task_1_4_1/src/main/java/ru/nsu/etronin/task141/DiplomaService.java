package ru.nsu.etronin.task141;

/**
 * Красный диплом.
 */

public class DiplomaService {

    /**
     * Проверка получения красного диплома.
     *
     * @param gradeBook текущие оценки
     *
     * @return да/нет
     */
    public boolean canGetRedDiploma(GradeBook gradeBook) {
        var assessments = gradeBook.getAssessments();

        if (assessments.isEmpty()) {
            return false;
        }

        boolean hasExcellentVkr = assessments.stream()
                .anyMatch(a -> a.getType() == ControlType.VKR && a.getGrade() == 5);
        if (!hasExcellentVkr) {
            return false;
        }

        boolean hasSatisfactory = assessments.stream().anyMatch(a -> a.getGrade() == 3);
        if (hasSatisfactory) {
            return false;
        }

        long total = assessments.size();
        long excellentCount = assessments.stream().filter(a -> a.getGrade() == 5).count();
        double percentage = (double) excellentCount / total * 100;

        return percentage >= 75.0;
    }
}
