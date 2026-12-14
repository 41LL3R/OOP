package ru.nsu.etronin.task151;

import java.util.Objects;

/**
 * Курсив.
 */
public class Cursive extends Element {
    private final Element content;

    public Cursive(String content) {
        this.content = new Text(content);
    }

    public Cursive(Element content) {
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