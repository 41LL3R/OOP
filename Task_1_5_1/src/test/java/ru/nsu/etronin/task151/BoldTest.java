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
        Bold expected = new Bold("Важно");
        assertEquals(expected, bold);
    }

    @Test
    void shouldNotBeEqualWhenContentIsDifferent() {
        Bold expected = new Bold("Другое");
        assertNotEquals(expected, bold);
    }

    @Test
    void shouldNotBeEqualToTextWithSameContent() {
        Text expected = new Text("Важно");
        assertNotEquals(expected, bold);
    }
    @Test
    void shouldWrapElement() {
        Bold bold = new Bold(new Cursive("текст"));
        assertEquals("***текст***", bold.serialize());
    }
}