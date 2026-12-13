package ru.nsu.etronin.task151;

import java.util.Objects;

/**
 * Простой текст.
 */
public class Text extends Element {
    protected final String content;

    public Text(String content) {
        this.content = content;
    }

    @Override
    public String serialize() {
        return content;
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
