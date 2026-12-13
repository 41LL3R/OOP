package ru.nsu.etronin.task151;

/**
 * Жирный текст.
 */
public class Bold extends Text {

    public Bold(String content) {
        super(content);
    }

    @Override
    public String serialize() {
        return "**" + content + "**";
    }
}
