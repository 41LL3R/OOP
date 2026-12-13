package ru.nsu.etronin.task151;

/**
 * Перечеркнутый текст.
 */
public class Crossed extends Text {

    public Crossed(String content) {
        super(content);
    }

    @Override
    public String serialize() {
        return "~~" + content + "~~";
    }
}
