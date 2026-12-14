package ru.nsu.etronin.task151;

import java.util.Objects;

/**
 * Простой текст.
 */
public class Text extends Element {
    protected final String content;

    public Text(String content) {
        this.content = content == null ? "" : content;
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