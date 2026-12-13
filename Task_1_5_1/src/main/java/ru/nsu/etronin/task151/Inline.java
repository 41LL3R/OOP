package ru.nsu.etronin.task151;

public class Inline extends Text {

    public Inline(String content) {
        super(content);
    }

    @Override
    public String serialize() {
        return "`" + content + "`";
    }
}
