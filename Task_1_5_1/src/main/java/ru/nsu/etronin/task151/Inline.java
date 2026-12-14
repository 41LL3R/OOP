package ru.nsu.etronin.task151;

import java.util.Objects;

/**
 * Однострочный код.
 */
public class Inline extends Element {
    private final Element content;

    /**
     * Проверка на null.
     *
     * @param content строка
     */
    public Inline(String content) {
        if (content == null) {
            throw new IllegalArgumentException("Строка однострочного кода не может быть null");
        }
        this.content = new Text(content);
        checkSingleLine(this.content);
    }

    /**
     * Проверка на null.
     *
     * @param content элемент
     */
    public Inline(Element content) {
        if (content == null) {
            throw new IllegalArgumentException("Элемент внутри Inline не может быть null");
        }
        checkSingleLine(content);
        this.content = content;
    }

    private void checkSingleLine(Element element) {
        String serialized = element.serialize();
        if (serialized == null) {
            throw new IllegalArgumentException("Результат сериализации не может быть null");
        }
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