package ru.nsu.etronin.task151;

import java.util.Objects;

/**
 * Класс заголовка.
 */
public class Heading extends Element {
    private final int level;
    private final String text;

    /**
     * Заголовок.
     *
     * @param level Уровень заголовка
     * @param text Текст переданый в заголовок
     */
    public Heading(int level, String text) {
        if (level < 1 || level > 6) {
            throw new IllegalArgumentException("Уровень"
                    + " заголовка должен быть от 1 до 6, получено: " + level);
        }
        if (text == null) {
            throw new IllegalArgumentException("Текст заголовка не может быть null");
        }
        if (text.isBlank()) {
            throw new IllegalArgumentException("Текст заголовка"
                    + " не может быть пустым или состоять из пробелов");
        }
        if (text.contains("\n") || text.contains("\r")) {
            throw new IllegalArgumentException("Заголовок не может содержать переносы строк");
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
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Heading heading = (Heading) o;
        return level == heading.level && Objects.equals(text, heading.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(level, text);
    }
}
