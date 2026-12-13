package ru.nsu.etronin.task151;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BoldTest {

    private Bold bold;

    @BeforeEach
    void setUp() {
        bold = new Bold("Важно");
    }

    @Test
    void shouldSerializeWithDoubleAsterisks() {
        assertEquals("**Важно**", bold.serialize());
    }

    @Test
    void shouldBeEqualWhenContentIsSame() {
        assertEquals(bold, new Bold("Важно"));
    }

    @Test
    void shouldNotBeEqualWhenContentIsDifferent() {
        assertNotEquals(bold, new Bold("Другое"));
    }

    @Test
    void shouldNotBeEqualToTextWithSameContent() {
        // Благодаря getClass() в equals, Bold не равен Text
        assertNotEquals(bold, new Text("Важно"));
    }
}