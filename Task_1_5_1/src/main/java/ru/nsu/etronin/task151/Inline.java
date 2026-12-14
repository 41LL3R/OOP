package ru.nsu.etronin.task151;

import java.util.Objects;

/**
 * Однострочный код.
 */
public class Inline extends Element {
    private final Element content;

    public Inline(String content) {
        this(new Text(content));
    }

    /**
     * Проверка переноса строки.
     *
     * @param content передаваемая строка
     */
    public Inline(Element content) {
        this.content = content;
        String serialized = content.serialize();
        if (serialized.contains("\n") || serialized.contains("\r")) {
            throw new IllegalArgumentException(
                    "Однострочный код (Inline) не может"
                            + " содержать переносы строк. Используйте CodeBlock."
            );
        }
    }

    @Override
    public String serialize() {
        return "`" + content.serialize() + "`";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Inline inline = (Inline) o;
        return Objects.equals(content, inline.content);
    }

    @Override
    public int hashCode() {
        return Objects.hash(content);
    }
}