package ru.nsu.etronin.Task_1_4_1;

public class Student {
    private final String fullName;
    private final boolean isPaidEducation;

    public Student(String fullName, boolean isPaidEducation) {
        this.fullName = fullName;
        this.isPaidEducation = isPaidEducation;
    }

    public String getFullName() { return fullName; }
    public boolean isPaidEducation() { return isPaidEducation; }
}
