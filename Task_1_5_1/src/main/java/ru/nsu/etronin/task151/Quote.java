package ru.nsu.etronin.task151;

import java.util.Objects;


/**
 * Цитата.
 */
public class Quote extends Element {
    private final Element content;

    /**
     * Проверка на null.
     *
     * @param content элемент
     */
    public Quote(Element content) {
        if (content == null) {
            throw new IllegalArgumentException("Элемент внутри Quote не может быть null");
        }
        this.content = content;
    }

    @Override
    public String serialize() {
        String serializedContent = content.serialize();
        String[] lines = serializedContent.split("\n");
        StringBuilder sb = new StringBuilder();
        for (String line : lines) {
            sb.append("> ").append(line).append("\n");
        }
        return sb.toString().trim();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Quote quote = (Quote) o;
        return Objects.equals(content, quote.content);
    }

    @Override
    public int hashCode() {
        return Objects.hash(content);
    }
}