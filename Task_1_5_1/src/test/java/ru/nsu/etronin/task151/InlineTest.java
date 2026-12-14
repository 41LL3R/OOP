package ru.nsu.etronin.task151;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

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

    @Test
    void shouldThrowExceptionWhenContentHasNewline() {
        assertThrows(IllegalArgumentException.class, () -> {
            Inline inline = new Inline("код\nв две строки");
            inline.serialize();
        });
    }
}