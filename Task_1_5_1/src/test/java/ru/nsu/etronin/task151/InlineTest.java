package ru.nsu.etronin.task151;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class InlineTest {

    private Inline inlineCode;

    @BeforeEach
    void setUp() {
        inlineCode = new Inline("int x = 5;");
    }

    @Test
    void shouldSerializeWithBackticks() {
        assertEquals("`int x = 5;`", inlineCode.serialize());
    }
}