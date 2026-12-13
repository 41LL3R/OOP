package ru.nsu.etronin.task151;

import java.util.Objects;

public class Heading extends Element {
    private final int level;
    private final String text;

    public Heading(int level, String text) {
        if (level < 1 || level > 6) {
            throw new IllegalArgumentException("Уровень заголовка должен быть от 1 до 6");
        }
        this.level = level;
        this.text = text;
    }

    @Override
    public String serialize() {
        return "#".repeat(level) + " " + text;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Heading heading = (Heading) o;
        return level == heading.level && Objects.equals(text, heading.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(level, text);
    }
}
