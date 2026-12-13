package ru.nsu.etronin.task151;

public class Cursive extends Text {

    public Cursive(String content) {
        super(content);
    }

    @Override
    public String serialize() {
        return "*" + content + "*";
    }
}