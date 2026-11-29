package ru.nsu.etronin.Task_1_4_1;

public enum ControlType {
    EXAM("Экзамен"),
    DIFF_CREDIT("Дифференцированный зачет"),
    CREDIT("Зачет"),
    PRACTICE("Защита отчета по практике"),
    VKR("Защита ВКР"),
    TEST("Контрольная"),
    COLLOQUIUM("Коллоквиум"),
    TASK("Задание");

    private final String name;

    ControlType(String name) { this.name = name; }
    public String getName() { return name; }
}