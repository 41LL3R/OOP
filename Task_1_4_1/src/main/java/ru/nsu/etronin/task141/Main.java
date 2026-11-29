package ru.nsu.etronin.task141;

/**
 * Main.
 */

public class Main {
    /**
     * Пример.
     *
     * @param args аргументы
     */
    public static void main(String[] args) {
        Student student1 = new Student("Иванов Иван", true);
        GradeBook book1 = new GradeBook(student1);

        book1.addAssessment(new Assessment("Математика", ControlType.EXAM, 1, 4));
        book1.addAssessment(new Assessment("История", ControlType.CREDIT, 1, 3));
        book1.addAssessment(new Assessment("Физика", ControlType.EXAM, 2, 5));
        book1.addAssessment(new Assessment("Программирование", ControlType.DIFF_CREDIT, 2, 4));

        TransferService transferService = new TransferService();
        book1.printAllAssessments();
        System.out.println("Средний балл: " + calculateAverage(book1));
        System.out.println("Перевод на бюджет: " + transferService.canTransferToBudget(book1));
        ScholarshipService scholarshipService = new ScholarshipService();
        System.out.println("Повышенная стипендия: "
                + scholarshipService.canGetIncreasedScholarship(book1));

        System.out.println("\n--- Сценарий 2: Отличник ---");
        Student student2 = new Student("Новиков Егор", false);
        GradeBook book2 = new GradeBook(student2);

        book2.addAssessment(new Assessment("Математика", ControlType.EXAM, 1, 5));
        book2.addAssessment(new Assessment("Физика", ControlType.EXAM, 2, 5));
        book2.addAssessment(new Assessment("Программирование", ControlType.EXAM, 3, 5));
        book2.addAssessment(new Assessment("Базы данных", ControlType.DIFF_CREDIT, 4, 4));
        book2.addAssessment(new Assessment("ВКР", ControlType.VKR, 8, 5));

        DiplomaService diplomaService = new DiplomaService();
        book2.printAllAssessments();
        System.out.println("Красный диплом: " + diplomaService.canGetRedDiploma(book2));
    }

    /**
     * подсчет средней оценки.
     *
     * @param gradeBook текущие оценки
     *
     * @return среднее
     */
    public static double calculateAverage(GradeBook gradeBook) {
        return gradeBook.getAssessments().stream()
                .mapToInt(Assessment::getGrade)
                .average()
                .orElse(0.0);
    }
}