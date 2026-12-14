package ru.nsu.etronin.task151;

import java.util.Objects;

/**
 * Перечеркнутый текст.
 */
public class Crossed extends Element {
    private final Element content;

    /**
     * Проверка на null.
     *
     * @param content текст
     */
    public Crossed(String content) {
        if (content == null) {
            throw new IllegalArgumentException("Текст зачеркнутого элемента не может быть null");
        }
        this.content = new Text(content);
    }

    /**
     * Проверка на null.
     *
     * @param content элемент
     */
    public Crossed(Element content) {
        if (content == null) {
            throw new IllegalArgumentException("Элемент внутри Crossed не может быть null");
        }
        this.content = content;
    }

    @Override
    public String serialize() {
        return "~~" + content.serialize() + "~~";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Crossed crossed = (Crossed) o;
        return Objects.equals(content, crossed.content);
    }

    @Override
    public int hashCode() {
        return Objects.hash(content);
    }
}
