package ru.nsu.etronin.task151;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TextTest {

    private Text text;

    @BeforeEach
    void setUp() {
        text = new Text("Привет");
    }

    @Test
    void shouldSerializeTextCorrectly() {
        assertEquals("Привет", text.serialize());
    }

    @Test
    void shouldBeEqualWhenContentIsSame() {
        Text other = new Text("Привет");
        assertEquals(text, other);
    }

    @Test
    void shouldNotBeEqualWhenContentIsDifferent() {
        Text other = new Text("Пока");
        assertNotEquals(text, other);
    }

    @Test
    void shouldNotBeEqualToNull() {
        assertNotEquals(null, text);
    }
}