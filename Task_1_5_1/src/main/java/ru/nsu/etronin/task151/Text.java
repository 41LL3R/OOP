package ru.nsu.etronin.task151;

import java.util.Objects;

/**
 * Простой текст.
 */
public class Text extends Element {
    protected final String content;

    /**
     * Проверка на null.
     *
     * @param content текст
     */
    public Text(String content) {
        if (content == null) {
            throw new IllegalArgumentException("Текст не может быть null");
        }
        this.content = content;
    }

    protected String shielding(String text) {
        if (text == null) {
            return "";
        }
        return text.replaceAll("([\\\\`*_{}\\[\\]()#+\\-.!~])", "\\\\$1");
    }

    @Override
    public String serialize() {
        return shielding(content);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Text text = (Text) o;
        return Objects.equals(content, text.content);
    }

    @Override
    public int hashCode() {
        return Objects.hash(content);
    }
}