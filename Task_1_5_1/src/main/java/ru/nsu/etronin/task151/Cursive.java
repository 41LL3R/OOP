package ru.nsu.etronin.task151;

import java.util.Objects;

/**
 * Курсив.
 */
public class Cursive extends Element {
    private final Element content;

    /**
     * Проверка на null.
     *
     * @param content текст
     */
    public Cursive(String content) {
        if (content == null) {
            throw new IllegalArgumentException("Текст курсива не может быть null");
        }
        this.content = new Text(content);
    }

    /**
     * Проверка на null.
     *
     * @param content элемент
     */
    public Cursive(Element content) {
        if (content == null) {
            throw new IllegalArgumentException("Элемент внутри Cursive не может быть null");
        }
        this.content = content;
    }

    @Override
    public String serialize() {
        return "*" + content.serialize() + "*";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Cursive cursive = (Cursive) o;
        return Objects.equals(content, cursive.content);
    }

    @Override
    public int hashCode() {
        return Objects.hash(content);
    }
}