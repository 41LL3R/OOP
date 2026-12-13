package ru.nsu.etronin.task151;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CursiveTest {

    private Cursive cursive;

    @BeforeEach
    void setUp() {
        cursive = new Cursive("Курсив");
    }

    @Test
    void shouldSerializeWithSingleAsterisk() {
        assertEquals("*Курсив*", cursive.serialize());
    }
}