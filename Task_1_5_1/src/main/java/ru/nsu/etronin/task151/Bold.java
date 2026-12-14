package ru.nsu.etronin.task151;

import java.util.Objects;

/**
 * Жирный текст.
 */
public class Bold extends Element {
    private final Element content;

    /**
     * Проверка на null.
     *
     * @param content текст
     */
    public Bold(String content) {
        if (content == null) {
            throw new IllegalArgumentException("Текст жирного элемента не может быть null");
        }
        this.content = new Text(content);
    }

    /**
     * Проверка на null.
     *
     * @param content элемент
     */
    public Bold(Element content) {
        if (content == null) {
            throw new IllegalArgumentException("Элемент внутри Bold не может быть null");
        }
        this.content = content;
    }

    @Override
    public String serialize() {
        return "**" + content.serialize() + "**";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Bold bold = (Bold) o;
        return Objects.equals(content, bold.content);
    }

    @Override
    public int hashCode() {
        return Objects.hash(content);
    }
}