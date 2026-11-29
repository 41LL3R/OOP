package ru.nsu.etronin.task141;

/**
 * Сопоставление оценки.
 */
public class Assessment {
    private final String subjectName;
    private final ControlType type;
    private final int semester;
    private final int grade;

    /**
     * Оценка для каждого предмета, типа в семестре.
     *
     * @param subjectName предмет
     * @param type тип
     * @param semester номер семестра
     * @param grade оценка
     */
    public Assessment(String subjectName, ControlType type, int semester, int grade) {
        if (grade < 2 || grade > 5) {
            throw new IllegalArgumentException("Оценка должна быть от 2 до 5");
        }
        this.subjectName = subjectName;
        this.type = type;
        this.semester = semester;
        this.grade = grade;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public ControlType getType() {
        return type;
    }

    public int getSemester() {
        return semester;
    }

    public int getGrade() {
        return grade;
    }

    @Override
    public String toString() {
        return String.format("[Семестр %d] %s (%s): %d", semester,
                subjectName, type.getName(), grade);
    }
}