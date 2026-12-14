package ru.nsu.etronin.task151;

import java.util.Objects;

/**
 * Блок кода.
 */
public class CodeBlock extends Element {
    private final String language;
    private final Element content;

    /**
     * Проверка на допустимость.
     *
     * @param language язык
     * @param content содержимое
     */
    public CodeBlock(String language, Element content) {
        if (language == null) {
            throw new IllegalArgumentException("Язык программирования не может быть null");
        }
        if (language.isBlank()) {
            throw new IllegalArgumentException("Язык программирования не может быть пустым");
        }
        if (language.contains("\n") || language.contains("\r") || language.contains(" ")) {
            throw new IllegalArgumentException("Язык программирования"
                    + " не может содержать пробелы или переносы строк");
        }
        if (content == null) {
            throw new IllegalArgumentException("Содержимое блока кода не может быть null");
        }
        this.language = language;
        this.content = content;
    }

    @Override
    public String serialize() {
        return "```" + language + "\n" + content.serialize() + "\n```";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CodeBlock codeBlock = (CodeBlock) o;
        return Objects.equals(language, codeBlock.language)
                && Objects.equals(content, codeBlock.content);
    }

    @Override
    public int hashCode() {
        return Objects.hash(language, content);
    }
}