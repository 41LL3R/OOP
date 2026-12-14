package ru.nsu.etronin.task151;

import java.util.Objects;

/**
 * Перечеркнутый текст.
 */
public class Crossed extends Element {
    private final Element content;

    public Crossed(String content) {
        this.content = new Text(content);
    }

    public Crossed(Element content) {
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