package ru.nsu.etronin.task151;

import java.util.Objects;

/**
 * Жирный текст.
 */
public class Bold extends Element {
    private final Element content;

    public Bold(String content) {
        this.content = new Text(content);
    }

    public Bold(Element content) {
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
