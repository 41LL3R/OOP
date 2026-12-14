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
        Text expected = new Text("Привет");
        assertEquals(expected, text);
    }

    @Test
    void shouldNotBeEqualWhenContentIsDifferent() {
        Text expected = new Text("Пока");
        assertNotEquals(expected, text);
    }

    @Test
    void shouldNotBeEqualToNull() {
        assertNotEquals(null, text);
    }

    @Test
    void shouldNotBeEqualToDifferentClass() {
        assertNotEquals(new Bold("Привет"), text);
    }

    @Test
    void hashCodeShouldBeConsistentWithEquals() {
        Text expected = new Text("Привет");
        assertEquals(expected.hashCode(), text.hashCode());
    }

    @Test
    void shouldShieldingSpecialCharacters() {
        Text text = new Text("Текст * со звездочкой");
        assertEquals("Текст \\* со звездочкой", text.serialize());
    }
}