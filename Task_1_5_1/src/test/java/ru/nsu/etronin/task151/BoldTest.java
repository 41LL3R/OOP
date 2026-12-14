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
    void shouldWrapElement() {
        Bold boldCursive = new Bold(new Cursive("текст"));
        assertEquals("***текст***", boldCursive.serialize());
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
    void shouldNotBeEqualToNull() {
        assertNotEquals(null, bold);
    }

    @Test
    void shouldNotBeEqualToDifferentClass() {
        assertNotEquals(new Text("Важно"), bold);
    }

    @Test
    void shouldBeEqualToElementConstructorVersion() {
        Bold fromString = new Bold("Важно");
        Bold fromElement = new Bold(new Text("Важно"));
        assertEquals(fromString, fromElement);
    }

    @Test
    void hashCodeShouldBeConsistentWithEquals() {
        Bold expected = new Bold("Важно");
        assertEquals(expected.hashCode(), bold.hashCode());
    }
}