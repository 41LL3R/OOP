package ru.nsu.etronin.task151;

/**
 * Однострочный код.
 */
public class Inline extends Text {

    public Inline(String content) {
        super(content);
    }

    @Override
    public String serialize() {
        return "`" + content + "`";
    }
}
